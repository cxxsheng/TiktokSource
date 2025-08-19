package com.ss.android.ugc.aweme.homepage.tab.ability;

import X.C2207911BMs;
import X.C788130Up6;
import X.InterfaceC2208901BQn;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabInnerServiceImpl implements IHomeTabInnerService {
    public static volatile HomeTabInnerServiceImpl LIZ;

    public static HomeTabInnerServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (HomeTabInnerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeTabInnerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.ability.IHomeTabInnerService
    public final C2207911BMs LIZ(LifecycleOwner lifecycleOwner, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (lifecycleOwner == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, lifecycleOwner);
        if (interfaceC2208901BQn == null) {
            return null;
        }
        return interfaceC2208901BQn.aQ0(tabId, false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.ability.IHomeTabInnerService
    public final C2207911BMs LIZIZ(LifecycleOwner lifecycleOwner, String tabId) {
        C2207911BMs c2207911BMsAQ0;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (lifecycleOwner == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, lifecycleOwner);
        if (interfaceC2208901BQn == null || (c2207911BMsAQ0 = interfaceC2208901BQn.aQ0(tabId, false)) == null) {
            return null;
        }
        return c2207911BMsAQ0.LIZIZ;
    }
}
