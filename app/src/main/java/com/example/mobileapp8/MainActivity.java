package com.example.mobileapp8;

import android.os.Bundle;
import android.view.Menu;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        Toolbar toolbar = findViewById(R.id.toolbar);
        NavigationView navigationView = findViewById(R.id.nav_view);

        setSupportActionBar(toolbar);

        // Кнопка "гамбургер" в левом верхнем углу
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.app_name, R.string.app_name
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Обработка нажатий на пункты меню
        navigationView.setNavigationItemSelectedListener(item -> {
            Fragment fragment = null;
            Class<?> fragmentClass = null;
            int id = item.getItemId();

            if (id == R.id.nav_new_group) {
                fragmentClass = NewGroupFragment.class;
            } else if (id == R.id.nav_new_chat) {
                fragmentClass = NewChatFragment.class;
            } else if (id == R.id.nav_create_channel) {
                fragmentClass = CreateChannelFragment.class;
            } else if (id == R.id.nav_contacts) {
                fragmentClass = ContactsFragment.class;
            } else if (id == R.id.nav_favorites) {
                fragmentClass = FavoritesFragment.class;
            } else if (id == R.id.nav_calls) {
                fragmentClass = CallsFragment.class;
            } else if (id == R.id.nav_invite_friends) {
                fragmentClass = InviteFriendsFragment.class;
            } else if (id == R.id.nav_settings) {
                fragmentClass = SettingsFragment.class;
            }

            try {
                if (fragmentClass != null) {
                    fragment = (Fragment) fragmentClass.newInstance();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (fragment != null) {
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container, fragment).commit();
            }

            item.setChecked(true);
            setTitle(item.getTitle());

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Открываем первый фрагмент по умолчанию при запуске
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, new NewGroupFragment())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_new_group);
            setTitle("Новая группа");
        }

        // Закрытие шторки по системной кнопке "Назад"
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
}
