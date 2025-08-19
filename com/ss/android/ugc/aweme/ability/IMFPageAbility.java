package com.ss.android.ugc.aweme.ability;

import X.C1BS2;
import X.C2209211BRs;
import X.InterfaceC1109200erT;
import X.InterfaceC1109440err;
import X.InterfaceC2209201BRr;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.ability.service.IMFPageService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface IMFPageAbility extends IAbility {
    public static final Companion LLZ = Companion.LIZ;

    String D10();

    Fragment Dq0();

    int EM0(boolean z);

    boolean F80();

    boolean Fk1();

    boolean G01();

    boolean HE(boolean z);

    Fragment Ke1(int i);

    boolean Nx0();

    Fragment Pc1();

    int SJ();

    boolean Td1();

    void Vq0(String str, TabRouteConfig tabRouteConfig);

    boolean W70();

    void Wa0(String str, TabRouteConfig tabRouteConfig);

    int XP0();

    Fragment Xo0(boolean z);

    boolean Xx(TabRouteConfig tabRouteConfig, String str);

    int cI0(int i, int i2);

    Fragment cq0(int i);

    int d61();

    Fragment fA0();

    boolean gV();

    int gc1(int i, boolean z);

    Aweme getAweme();

    int iY(int i);

    boolean ju0();

    boolean mM();

    boolean onFeedPage();

    String rL0();

    Fragment v71(int i);

    int vU();

    boolean vu0();

    boolean wu0();

    boolean z70();

    boolean zS();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IMFPageService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(52));

        /* JADX WARN: Multi-variable type inference failed */
        public static Fragment LIZ(FragmentActivity fragmentActivity) {
            Fragment fragmentXo0;
            if (fragmentActivity != null) {
                try {
                    IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                    if (iMFPageAbility != null && (fragmentXo0 = iMFPageAbility.Xo0(true)) != null) {
                        return fragmentXo0;
                    }
                    Fragment fragmentLIZ = C2209211BRs.LIZ(fragmentActivity).d.LIZ("HOME");
                    if (fragmentLIZ instanceof InterfaceC1109200erT) {
                        return ((InterfaceC1109440err) fragmentLIZ).getCurrentFragment();
                    }
                    return fragmentLIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.abi.imf1", "gcufrinmaitab", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return null;
        }

        public static int LIZJ(int i) {
            InterfaceC2209201BRr interfaceC2209201BRrUE;
            try {
                C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
                    return interfaceC2209201BRrUE.getPageType(i);
                }
                return -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.abi.imf1", "gpagtyinmaitab", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }

        public static String LIZIZ(int i) {
            String strEd;
            ITopTabAbility topTabAbility;
            String enterFrom;
            C1BS2 iMFViewPagerAbility;
            InterfaceC2209201BRr interfaceC2209201BRrUE;
            int iLIZJ = LIZJ(i);
            if (iLIZJ != 0) {
                if (iLIZJ != 1) {
                    if (iLIZJ != 7 && iLIZJ != 11) {
                        if (iLIZJ != 22) {
                            if (iLIZJ != 31) {
                                if (iLIZJ != 34) {
                                    if (iLIZJ != 37) {
                                        if (iLIZJ != 39) {
                                            if (iLIZJ != 44) {
                                                if (iLIZJ != 49) {
                                                    if (iLIZJ != 54) {
                                                        try {
                                                            iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.abi.imf1", "gpagnainmaitab", "java/lang/Exception", ProfileManager.VERSION);
                                                        }
                                                        if (iMFViewPagerAbility == null || (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) == null) {
                                                            strEd = "";
                                                        } else {
                                                            strEd = interfaceC2209201BRrUE.Ed(i);
                                                            if (strEd == null) {
                                                                strEd = "";
                                                            }
                                                        }
                                                        if (Intrinsics.areEqual(strEd, "") || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (enterFrom = topTabAbility.getEnterFrom(strEd, true)) == null) {
                                                            return "";
                                                        }
                                                        return enterFrom;
                                                    }
                                                    return "homepage_trending";
                                                }
                                                return "homepage_tablive";
                                            }
                                            return "homepage_more";
                                        }
                                        IMFPageService value = LIZIZ.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        return value.LIZ();
                                    }
                                    return "homepage_ecom";
                                }
                                return "homepage_trending";
                            }
                            return "homepage_learn";
                        }
                        return "homepage_familiar";
                    }
                    return "homepage_fresh";
                }
                return "homepage_follow";
            }
            return "homepage_hot";
        }
    }
}
