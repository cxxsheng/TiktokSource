package com.google.android.material.bottomnavigation;

import X.C1CJJ;
import X.C1CJK;
import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* loaded from: classes43.dex */
public final class BottomNavigationMenu extends C1CJJ {
    public BottomNavigationMenu(Context context) {
        super(context);
    }

    @Override // X.C1CJJ, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }

    @Override // X.C1CJJ
    public MenuItem addInternal(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= 5) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i, i2, i3, charSequence);
            if (menuItemAddInternal instanceof C1CJK) {
                ((C1CJK) menuItemAddInternal).LJFF(true);
            }
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
    }
}
