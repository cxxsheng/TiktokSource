package com.google.android.material.internal;

import X.C1CJJ;
import X.C1CJK;
import android.content.Context;
import android.view.SubMenu;

/* loaded from: classes43.dex */
public class NavigationMenu extends C1CJJ {
    public NavigationMenu(Context context) {
        super(context);
    }

    @Override // X.C1CJJ, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C1CJK c1cjk = (C1CJK) addInternal(i, i2, i3, charSequence);
        NavigationSubMenu navigationSubMenu = new NavigationSubMenu(getContext(), this, c1cjk);
        c1cjk.LJIILJJIL = navigationSubMenu;
        navigationSubMenu.setHeaderTitle(c1cjk.LJ);
        return navigationSubMenu;
    }
}
