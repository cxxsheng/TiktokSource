package com.google.android.material.tabs;

import X.C559630LqQ;
import com.GlobalProxyLancet;
import com.google.android.material.tabs.TabLayout;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TabLayoutMediatorCompatKt {
    public static final void selectTabCompat(TabLayout tabLayout, TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        selectTabCompat(tabLayout, tab, true);
    }

    public static final void selectTabCompat(TabLayout tabLayout, TabLayout.Tab tab, boolean z) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        try {
            tabLayout.selectTab(tab, z);
        } catch (Throwable unused) {
            try {
                Method declaredMethod = TabLayout.class.getDeclaredMethod("selectTab", TabLayout.Tab.class, Boolean.TYPE);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, tabLayout, new Object[]{tab, Boolean.valueOf(z)});
            } catch (Throwable th) {
                C559630LqQ.LJI(th, false, false, 14);
            }
        }
    }

    public static final void setScrollPositionCompat(TabLayout tabLayout, int i, float f, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        try {
            tabLayout.setScrollPosition(i, f, z, z2);
        } catch (Throwable unused) {
            try {
                Method declaredMethod = TabLayout.class.getDeclaredMethod("setScrollPosition", Integer.TYPE, Float.TYPE, Boolean.TYPE, Boolean.TYPE);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, tabLayout, new Object[]{Integer.valueOf(i), Float.valueOf(f), Boolean.valueOf(z), Boolean.valueOf(z2)});
            } catch (Throwable th) {
                C559630LqQ.LJI(th, false, false, 14);
            }
        }
    }
}
