package com.ss.android.ugc.aweme.commerce.sdk.service;

import X.C2200681Axr;
import X.InterfaceC2200701Axt;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.experiment.MallMessageSplitExperiment;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.profile.IOrderNoticeXTabService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class XTabMallDotService implements IOrderNoticeXTabService {
    public static volatile XTabMallDotService LIZ;

    public static XTabMallDotService LIZ() {
        if (LIZ == null) {
            synchronized (XTabMallDotService.class) {
                if (LIZ == null) {
                    LIZ = new XTabMallDotService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IOrderNoticeXTabService
    public final void LIZLLL() {
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LIZJ(new InterfaceC2200701Axt() { // from class: X.1AyH
            public static final Set<Long> b = Collections.synchronizedSet(new LinkedHashSet());

            @Override // X.InterfaceC2200701Axt
            public final void LJIILL(C2200711Axu message) {
                long jLIZLLL;
                InterfaceC2200951AyI interfaceC2200951AyI;
                InterfaceC2200951AyI interfaceC2200951AyI2;
                Intrinsics.checkNotNullParameter(message, "message");
                MallMessageSplitExperiment.LIZ.getClass();
                if (MallMessageSplitExperiment.LIZ()) {
                    return;
                }
                if (message.LIZLLL() == 0) {
                    jLIZLLL = System.currentTimeMillis();
                } else {
                    jLIZLLL = message.LIZLLL();
                }
                Set<Long> set = b;
                if (set.contains(Long.valueOf(jLIZLLL))) {
                    return;
                }
                if (message.LIZJ()) {
                    C2200661Axp.LIZ.getClass();
                    if (!C2200661Axp.LIZJ()) {
                        if (C0OEE.LIZ()) {
                            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
                            if (mainActivity instanceof LifecycleOwner) {
                                C788130Up6.LIZ.getClass();
                                InterfaceC2200951AyI interfaceC2200951AyI3 = (InterfaceC2200951AyI) C788130Up6.LJFF(InterfaceC2200951AyI.class, (LifecycleOwner) mainActivity);
                                if (interfaceC2200951AyI3 != null) {
                                    interfaceC2200951AyI3.Jr0();
                                }
                            }
                        } else {
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null && (interfaceC2200951AyI2 = (InterfaceC2200951AyI) topTabAbility.getTabAbility(InterfaceC2200951AyI.class)) != null) {
                                interfaceC2200951AyI2.Jr0();
                            }
                        }
                    }
                } else {
                    C2200661Axp.LIZ.getClass();
                    if (!C2200661Axp.LIZJ()) {
                        ComponentCallbacks2 mainActivity2 = ActivityStack.getMainActivity();
                        if (mainActivity2 instanceof LifecycleOwner) {
                            C788130Up6.LIZ.getClass();
                            InterfaceC2200951AyI interfaceC2200951AyI4 = (InterfaceC2200951AyI) C788130Up6.LJFF(InterfaceC2200951AyI.class, (LifecycleOwner) mainActivity2);
                            if (interfaceC2200951AyI4 != null) {
                                interfaceC2200951AyI4.si1();
                            }
                        }
                    } else {
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null && (interfaceC2200951AyI = (InterfaceC2200951AyI) topTabAbility2.getTabAbility(InterfaceC2200951AyI.class)) != null) {
                            interfaceC2200951AyI.si1();
                        }
                    }
                }
                set.add(Long.valueOf(jLIZLLL));
            }
        });
        C2200681Axr.LIZJ(new InterfaceC2200701Axt() { // from class: X.1AyG
            public static final Set<Long> b = Collections.synchronizedSet(new LinkedHashSet());

            @Override // X.InterfaceC2200701Axt
            public final void LJIILL(C2200711Axu message) {
                long jLIZLLL;
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.LIZLLL() == 0) {
                    jLIZLLL = System.currentTimeMillis();
                } else {
                    jLIZLLL = message.LIZLLL();
                }
                Set<Long> set = b;
                if (set.contains(Long.valueOf(jLIZLLL))) {
                    return;
                }
                IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                if (message.LIZJ()) {
                    C2200661Axp.LIZ.getClass();
                    if (!C2200661Axp.LIZJ() && iGrowthShoppingServiceLJIL != null) {
                        iGrowthShoppingServiceLJIL.LJIJJ();
                    }
                } else if (iGrowthShoppingServiceLJIL != null) {
                    iGrowthShoppingServiceLJIL.LJIJJ();
                }
                set.add(Long.valueOf(jLIZLLL));
            }
        });
    }
}
