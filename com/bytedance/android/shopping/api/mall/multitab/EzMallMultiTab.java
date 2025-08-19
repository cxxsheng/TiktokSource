package com.bytedance.android.shopping.api.mall.multitab;

import X.InterfaceC283550AxC;
import X.InterfaceC584600Mpb;
import X.InterfaceC592420N5h;
import X.InterfaceC593320N8t;
import X.InterfaceC594700NEb;
import X.InterfaceC594710NEc;
import X.InterfaceC594720NEd;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabPerfAbility;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class EzMallMultiTab {
    public static final EzMallMultiTab INSTANCE = new EzMallMultiTab();
    public static LifecycleOwner LIZ;

    public static InterfaceC594700NEb LIZIZ() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC594700NEb) ECMultiTabService.LIZ().get(InterfaceC594700NEb.class, lifecycleOwner);
        }
        return null;
    }

    public static InterfaceC594720NEd LIZJ() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC594720NEd) ECMultiTabService.LIZ().get(InterfaceC594720NEd.class, lifecycleOwner);
        }
        return null;
    }

    public static InterfaceC594710NEc LIZLLL() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC594710NEc) ECMultiTabService.LIZ().get(InterfaceC594710NEc.class, lifecycleOwner);
        }
        return null;
    }

    public static InterfaceC592420N5h LJ() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC592420N5h) ECMultiTabService.LIZ().get(InterfaceC592420N5h.class, lifecycleOwner);
        }
        return null;
    }

    public static IMultiTabRefreshAbility LJFF() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (IMultiTabRefreshAbility) ECMultiTabService.LIZ().get(IMultiTabRefreshAbility.class, lifecycleOwner);
        }
        return null;
    }

    public static InterfaceC593320N8t LJI() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC593320N8t) ECMultiTabService.LIZ().get(InterfaceC593320N8t.class, lifecycleOwner);
        }
        return null;
    }

    public static InterfaceC584600Mpb LJII() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (InterfaceC584600Mpb) ECMultiTabService.LIZ().get(InterfaceC584600Mpb.class, lifecycleOwner);
        }
        return null;
    }

    public final IECMultiTabPerfAbility tabTabPerfAbility() {
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            return (IECMultiTabPerfAbility) ECMultiTabService.LIZ().get(IECMultiTabPerfAbility.class, lifecycleOwner);
        }
        return null;
    }

    public static void LIZ(Class clazz, InterfaceC283550AxC ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        LifecycleOwner lifecycleOwner = LIZ;
        if (lifecycleOwner != null) {
            ECMultiTabService.LIZ().bind(clazz, ability, lifecycleOwner);
        }
    }
}
