package com.bytedance.android.shopping.store.tabkit;

import X.C601480Nbj;
import X.C601500Nbl;
import X.C603390Neo;
import android.content.Context;

/* loaded from: classes7.dex */
public interface ITabKitComponentFactory {
    C601480Nbj createBottomTabItemView(Context context);

    TabKitTabFragment createTab(C603390Neo c603390Neo, boolean z, TabKitAbilityConfig tabKitAbilityConfig);

    C601500Nbl createTopTabItemView(Context context);
}
