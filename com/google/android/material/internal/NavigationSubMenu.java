package com.google.android.material.internal;

import X.C1CJJ;
import X.C1CJK;
import X.C1CJL;
import android.content.Context;

/* loaded from: classes43.dex */
public class NavigationSubMenu extends C1CJL {
    @Override // X.C1CJJ
    public void onItemsChanged(boolean z) {
        super.onItemsChanged(z);
        ((C1CJJ) getParentMenu()).onItemsChanged(z);
    }

    public NavigationSubMenu(Context context, NavigationMenu navigationMenu, C1CJK c1cjk) {
        super(context, navigationMenu, c1cjk);
    }
}
