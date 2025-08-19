package com.ss.android.ugc.aweme.ability;

import X.C03VI;
import X.C0UWP;
import X.C0XF5;
import X.C0XRW;
import X.C0XXT;
import X.C146F;
import X.C14E2;
import X.C19WV;
import X.C1BJL;
import X.C1BN0;
import X.C1BPT;
import X.C1BRK;
import X.C1BS2;
import X.C1BSL;
import X.C1BSW;
import X.C1BXY;
import X.C1D5G;
import X.C788130Up6;
import X.InterfaceC1005260c9p;
import X.InterfaceC1009050cFw;
import X.InterfaceC1016903rY;
import X.InterfaceC1146810fq8;
import X.InterfaceC1656190t5i;
import X.InterfaceC1671650tUe;
import X.InterfaceC1676770tcu;
import X.InterfaceC1676930tdA;
import X.InterfaceC21628319du;
import X.InterfaceC2206011BFk;
import X.InterfaceC2207751BMc;
import X.InterfaceC2209281BRz;
import X.InterfaceC2210011BUu;
import X.InterfaceC829820Wa9;
import X.InterfaceC852450XPk;
import X.InterfaceC853660XUb;
import X.InterfaceC853700XUf;
import X.InterfaceC918303be;
import X.InterfaceC972990bJm;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EzHomePage {
    public static final EzHomePage INSTANCE = new EzHomePage();
    public static LifecycleOwner homeSideBarEntranceLifecycleOwner;
    public static LifecycleOwner homeSideBarFragLifecycleOwner;
    public static LifecycleOwner mainActivityLifecycleOwner;
    public static LifecycleOwner mainFragmentLifecycleOwner;

    public final void monitorAbility(String abilityTag, IAbility iAbility) {
        Intrinsics.checkNotNullParameter(abilityTag, "abilityTag");
    }

    public final LifecycleOwner getMainActivityLifecycleOwner() {
        return mainActivityLifecycleOwner;
    }

    public final LifecycleOwner getMainFragmentLifecycleOwner() {
        return mainFragmentLifecycleOwner;
    }

    @JvmStatic
    public static final InterfaceC2210011BUu getAntiBurnAbility() {
        InterfaceC2210011BUu interfaceC2210011BUu;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC2210011BUu = (InterfaceC2210011BUu) C788130Up6.LJFF(InterfaceC2210011BUu.class, lifecycleOwner);
        } else {
            interfaceC2210011BUu = null;
        }
        INSTANCE.monitorAbility("IAntiBurnAbility", interfaceC2210011BUu);
        return interfaceC2210011BUu;
    }

    @JvmStatic
    public static final IHomeBottomTabAbility getBottomTabAbility() {
        IHomeBottomTabAbility iHomeBottomTabAbility;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            iHomeBottomTabAbility = (IHomeBottomTabAbility) C788130Up6.LJFF(IHomeBottomTabAbility.class, lifecycleOwner);
        } else {
            iHomeBottomTabAbility = null;
        }
        INSTANCE.monitorAbility("IHomeBottomTabAbility", iHomeBottomTabAbility);
        return iHomeBottomTabAbility;
    }

    @JvmStatic
    public static final C1BPT getEditTabAbility() {
        C1BPT c1bpt;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bpt = (C1BPT) C788130Up6.LJFF(C1BPT.class, lifecycleOwner);
        } else {
            c1bpt = null;
        }
        INSTANCE.monitorAbility("IEditPanelAbility", c1bpt);
        return c1bpt;
    }

    @JvmStatic
    public static final InterfaceC1656190t5i getHomepageStayTimeAbility() {
        InterfaceC1656190t5i interfaceC1656190t5i;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1656190t5i = (InterfaceC1656190t5i) C788130Up6.LJFF(InterfaceC1656190t5i.class, lifecycleOwner);
        } else {
            interfaceC1656190t5i = null;
        }
        INSTANCE.monitorAbility("IPinTopAbility", interfaceC1656190t5i);
        return interfaceC1656190t5i;
    }

    @JvmStatic
    public static final InterfaceC1016903rY getIBottomTabChangeInterceptAbility() {
        InterfaceC1016903rY interfaceC1016903rY;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1016903rY = (InterfaceC1016903rY) C788130Up6.LJFF(InterfaceC1016903rY.class, lifecycleOwner);
        } else {
            interfaceC1016903rY = null;
        }
        INSTANCE.monitorAbility("IBottomTabChangeInterceptAbility", interfaceC1016903rY);
        return interfaceC1016903rY;
    }

    @JvmStatic
    public static final C0XRW getIHomePageRecyclePitayaAbility() {
        C0XRW c0xrw;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c0xrw = (C0XRW) C788130Up6.LJFF(C0XRW.class, lifecycleOwner);
        } else {
            c0xrw = null;
        }
        INSTANCE.monitorAbility("IHomePageRecyclePitayaAbility", c0xrw);
        return c0xrw;
    }

    @JvmStatic
    public static final InterfaceC972990bJm getIHomeTabMemoryMonitorAbility() {
        InterfaceC972990bJm interfaceC972990bJm;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC972990bJm = (InterfaceC972990bJm) C788130Up6.LJFF(InterfaceC972990bJm.class, lifecycleOwner);
        } else {
            interfaceC972990bJm = null;
        }
        INSTANCE.monitorAbility("IHomeTabMemoryMonitorAbility", interfaceC972990bJm);
        return interfaceC972990bJm;
    }

    @JvmStatic
    public static final InterfaceC2206011BFk getIMFSwipeRefreshAbility() {
        InterfaceC2206011BFk interfaceC2206011BFk;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC2206011BFk = (InterfaceC2206011BFk) C788130Up6.LJFF(InterfaceC2206011BFk.class, lifecycleOwner);
        } else {
            interfaceC2206011BFk = null;
        }
        INSTANCE.monitorAbility("IMFSwipeRefreshAbility", interfaceC2206011BFk);
        return interfaceC2206011BFk;
    }

    @JvmStatic
    public static final C1BSL getIMPFPageAbility() {
        C1BSL c1bsl;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bsl = (C1BSL) C788130Up6.LJFF(C1BSL.class, lifecycleOwner);
        } else {
            c1bsl = null;
        }
        INSTANCE.monitorAbility("IMPFPageAbility", c1bsl);
        return c1bsl;
    }

    @JvmStatic
    public static final C1BJL getMPFBottom2TabReplaceAbility() {
        C1BJL c1bjl;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bjl = (C1BJL) C788130Up6.LJFF(C1BJL.class, lifecycleOwner);
        } else {
            c1bjl = null;
        }
        INSTANCE.monitorAbility("IBottom2TabReplaceAbility", c1bjl);
        return c1bjl;
    }

    @JvmStatic
    public static final InterfaceC853700XUf getMPFHomeCaptionAbility() {
        InterfaceC853700XUf interfaceC853700XUf;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC853700XUf = (InterfaceC853700XUf) C788130Up6.LJFF(InterfaceC853700XUf.class, lifecycleOwner);
        } else {
            interfaceC853700XUf = null;
        }
        INSTANCE.monitorAbility("IHomeCaptionAbility", interfaceC853700XUf);
        return interfaceC853700XUf;
    }

    @JvmStatic
    public static final C0XXT getMPFHomePageControllerAbility() {
        C0XXT c0xxt;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c0xxt = (C0XXT) C788130Up6.LJFF(C0XXT.class, lifecycleOwner);
        } else {
            c0xxt = null;
        }
        INSTANCE.monitorAbility("IHomePageControllerAbility", c0xxt);
        return c0xxt;
    }

    @JvmStatic
    public static final C1D5G getMPFHomeTabBubbleAbility() {
        C1D5G c1d5g;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1d5g = (C1D5G) C788130Up6.LJFF(C1D5G.class, lifecycleOwner);
        } else {
            c1d5g = null;
        }
        INSTANCE.monitorAbility("IHomeTabBubbleAbility", c1d5g);
        return c1d5g;
    }

    @JvmStatic
    public static final C14E2 getMPFTabLandBackAbility() {
        C14E2 c14e2;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c14e2 = (C14E2) C788130Up6.LJFF(C14E2.class, lifecycleOwner);
        } else {
            c14e2 = null;
        }
        INSTANCE.monitorAbility("ITabLandBackAbility", c14e2);
        return c14e2;
    }

    @JvmStatic
    public static final InterfaceC1005260c9p getMsgReachFrameworkAbility() {
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC1005260c9p) C788130Up6.LJFF(InterfaceC1005260c9p.class, lifecycleOwner);
        }
        return null;
    }

    @JvmStatic
    public static final InterfaceC1009050cFw getPinTopAbility() {
        InterfaceC1009050cFw interfaceC1009050cFw;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1009050cFw = (InterfaceC1009050cFw) C788130Up6.LJFF(InterfaceC1009050cFw.class, lifecycleOwner);
        } else {
            interfaceC1009050cFw = null;
        }
        INSTANCE.monitorAbility("IPinTopAbility", interfaceC1009050cFw);
        return interfaceC1009050cFw;
    }

    @JvmStatic
    public static final InterfaceC853660XUb getTopCornerAbility() {
        InterfaceC853660XUb interfaceC853660XUb;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC853660XUb = (InterfaceC853660XUb) C788130Up6.LJFF(InterfaceC853660XUb.class, lifecycleOwner);
        } else {
            interfaceC853660XUb = null;
        }
        INSTANCE.monitorAbility("ITopCornerAbility", interfaceC853660XUb);
        return interfaceC853660XUb;
    }

    @JvmStatic
    public static final ITopTabAbility getTopTabAbility() {
        ITopTabAbility iTopTabAbility;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            iTopTabAbility = (ITopTabAbility) C788130Up6.LJFF(ITopTabAbility.class, lifecycleOwner);
        } else {
            iTopTabAbility = null;
        }
        INSTANCE.monitorAbility("ITopTabAbility", iTopTabAbility);
        return iTopTabAbility;
    }

    public final C0UWP getBadgeStyleAbility() {
        C0UWP c0uwp;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c0uwp = (C0UWP) C788130Up6.LJFF(C0UWP.class, lifecycleOwner);
        } else {
            c0uwp = null;
        }
        monitorAbility("ITabBadgeStyleAbility", c0uwp);
        return c0uwp;
    }

    public final InterfaceC918303be getBottomTabCoverAbility() {
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC918303be) C788130Up6.LJFF(InterfaceC918303be.class, lifecycleOwner);
        }
        return null;
    }

    public final IHomePizzaAbility getHomePizzaAbility() {
        IHomePizzaAbility iHomePizzaAbility;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            iHomePizzaAbility = (IHomePizzaAbility) C788130Up6.LJFF(IHomePizzaAbility.class, lifecycleOwner);
        } else {
            iHomePizzaAbility = null;
        }
        monitorAbility("IHomePizzaAbility", iHomePizzaAbility);
        return iHomePizzaAbility;
    }

    public final InterfaceC1146810fq8 getHomeRouteAbility() {
        InterfaceC1146810fq8 interfaceC1146810fq8;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, lifecycleOwner);
        } else {
            interfaceC1146810fq8 = null;
        }
        monitorAbility("IHomePageRouteAbility", interfaceC1146810fq8);
        return interfaceC1146810fq8;
    }

    public final InterfaceC829820Wa9 getHomeSideBarAbility() {
        InterfaceC829820Wa9 interfaceC829820Wa9;
        LifecycleOwner lifecycleOwner = homeSideBarFragLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC829820Wa9 = (InterfaceC829820Wa9) C788130Up6.LJFF(InterfaceC829820Wa9.class, lifecycleOwner);
        } else {
            interfaceC829820Wa9 = null;
        }
        monitorAbility("ISideBarAbility", interfaceC829820Wa9);
        return interfaceC829820Wa9;
    }

    public final C0XF5 getHomeSideBarEntranceAbility() {
        C0XF5 c0xf5;
        LifecycleOwner lifecycleOwner = homeSideBarEntranceLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c0xf5 = (C0XF5) C788130Up6.LJFF(C0XF5.class, lifecycleOwner);
        } else {
            c0xf5 = null;
        }
        monitorAbility("ISideBarEntranceAbility", c0xf5);
        return c0xf5;
    }

    public final C03VI getHomeTabDotCheckAbility() {
        C03VI c03vi;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c03vi = (C03VI) C788130Up6.LJFF(C03VI.class, lifecycleOwner);
        } else {
            c03vi = null;
        }
        monitorAbility("ITabDotCheckAbility", c03vi);
        return c03vi;
    }

    public final C1BXY getHomeTabPzAbility() {
        C1BXY c1bxy;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bxy = (C1BXY) C788130Up6.LJFF(C1BXY.class, lifecycleOwner);
        } else {
            c1bxy = null;
        }
        monitorAbility("IHomeTabPzAbility", c1bxy);
        return c1bxy;
    }

    public final InterfaceC852450XPk getHomeTopLeftPzAbility() {
        InterfaceC852450XPk interfaceC852450XPk;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC852450XPk = (InterfaceC852450XPk) C788130Up6.LJFF(InterfaceC852450XPk.class, lifecycleOwner);
        } else {
            interfaceC852450XPk = null;
        }
        monitorAbility("IHomeTopLeftPzAbility", interfaceC852450XPk);
        return interfaceC852450XPk;
    }

    public final C1BRK getHomepageContainerAbility() {
        C1BRK c1brk;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1brk = (C1BRK) C788130Up6.LJFF(C1BRK.class, lifecycleOwner);
        } else {
            c1brk = null;
        }
        monitorAbility("IHomepageContainerAbility", c1brk);
        return c1brk;
    }

    public final IMFPageAbility getIMFPageAbility() {
        IMFPageAbility iMFPageAbility;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            iMFPageAbility = (IMFPageAbility) C788130Up6.LJFF(IMFPageAbility.class, lifecycleOwner);
        } else {
            iMFPageAbility = null;
        }
        monitorAbility("IMFPageAbility", iMFPageAbility);
        return iMFPageAbility;
    }

    public final C146F getIMFPageChangeStateAbility() {
        C146F c146f;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c146f = (C146F) C788130Up6.LJFF(C146F.class, lifecycleOwner);
        } else {
            c146f = null;
        }
        monitorAbility("IMFPageChangeStateAbility", c146f);
        return c146f;
    }

    public final C1BS2 getIMFViewPagerAbility() {
        C1BS2 c1bs2;
        LifecycleOwner lifecycleOwner = mainFragmentLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bs2 = (C1BS2) C788130Up6.LJFF(C1BS2.class, lifecycleOwner);
        } else {
            c1bs2 = null;
        }
        monitorAbility("IMFViewPagerAbility", c1bs2);
        return c1bs2;
    }

    public final C1BSW getIMainFragmentPageStateAbility() {
        C1BSW c1bsw;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bsw = (C1BSW) C788130Up6.LJFF(C1BSW.class, lifecycleOwner);
        } else {
            c1bsw = null;
        }
        monitorAbility("IMainFragmentPageStateAbility", c1bsw);
        return c1bsw;
    }

    public final InterfaceC2207751BMc getIMainPageFragmentPageStateAbility() {
        InterfaceC2207751BMc interfaceC2207751BMc;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC2207751BMc = (InterfaceC2207751BMc) C788130Up6.LJFF(InterfaceC2207751BMc.class, lifecycleOwner);
        } else {
            interfaceC2207751BMc = null;
        }
        monitorAbility("IMainPageFragmentPageStateAbility", interfaceC2207751BMc);
        return interfaceC2207751BMc;
    }

    public final InterfaceC2209281BRz getMFLandTabAbility() {
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC2209281BRz) C788130Up6.LJFF(InterfaceC2209281BRz.class, lifecycleOwner);
        }
        return null;
    }

    public final C19WV getMPFScrollMonitorAbility() {
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (C19WV) C788130Up6.LJFF(C19WV.class, lifecycleOwner);
        }
        return null;
    }

    public final InterfaceC1676770tcu getMainFragmentAbility() {
        InterfaceC1676770tcu interfaceC1676770tcu;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, lifecycleOwner);
        } else {
            interfaceC1676770tcu = null;
        }
        monitorAbility("IMainFragmentAbility", interfaceC1676770tcu);
        return interfaceC1676770tcu;
    }

    public final InterfaceC21628319du getMainPageAbility() {
        InterfaceC21628319du interfaceC21628319du;
        LifecycleOwner lifecycleOwner = mainActivityLifecycleOwner;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC21628319du = (InterfaceC21628319du) C788130Up6.LJFF(InterfaceC21628319du.class, lifecycleOwner);
        } else {
            interfaceC21628319du = null;
        }
        monitorAbility("IMainPageAbility", interfaceC21628319du);
        return interfaceC21628319du;
    }

    public final void setHomeSideBarLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        homeSideBarFragLifecycleOwner = lifecycleOwner;
    }

    public final void setMainActivityLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        mainActivityLifecycleOwner = lifecycleOwner;
    }

    public final void setMainFragmentLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        mainFragmentLifecycleOwner = lifecycleOwner;
    }

    public final void setSideBarEntranceLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        homeSideBarEntranceLifecycleOwner = lifecycleOwner;
    }

    public final void clearHomeSideBarLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(lifecycleOwner, homeSideBarFragLifecycleOwner)) {
            homeSideBarFragLifecycleOwner = null;
        }
    }

    public final void clearMainActivityLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(lifecycleOwner, mainActivityLifecycleOwner)) {
            mainActivityLifecycleOwner = null;
        }
    }

    public final void clearMainFragmentLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(lifecycleOwner, mainFragmentLifecycleOwner)) {
            mainFragmentLifecycleOwner = null;
        }
    }

    public final void clearSideBarEntranceLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(lifecycleOwner, homeSideBarEntranceLifecycleOwner)) {
            homeSideBarEntranceLifecycleOwner = null;
        }
    }

    @JvmStatic
    public static final C1BN0 getMPFTabChangeAbility(LifecycleOwner lifecycleOwner) {
        C1BN0 c1bn0;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, lifecycleOwner);
        } else {
            LifecycleOwner lifecycleOwner2 = mainActivityLifecycleOwner;
            if (lifecycleOwner2 != null) {
                C788130Up6.LIZ.getClass();
                c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, lifecycleOwner2);
            } else {
                c1bn0 = null;
            }
        }
        INSTANCE.monitorAbility("ITabChangeAbility", c1bn0);
        return c1bn0;
    }

    public final InterfaceC1676930tdA getMFBarContainerAbility(LifecycleOwner lifecycleOwner) {
        InterfaceC1676930tdA interfaceC1676930tdA;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, lifecycleOwner);
        } else {
            LifecycleOwner lifecycleOwner2 = mainActivityLifecycleOwner;
            if (lifecycleOwner2 != null) {
                C788130Up6.LIZ.getClass();
                interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, lifecycleOwner2);
            } else {
                interfaceC1676930tdA = null;
            }
        }
        monitorAbility("IMFBarContainerAbility", interfaceC1676930tdA);
        return interfaceC1676930tdA;
    }

    public final InterfaceC1671650tUe getMPFBottomBarAbility(LifecycleOwner lifecycleOwner) {
        InterfaceC1671650tUe interfaceC1671650tUe;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            interfaceC1671650tUe = (InterfaceC1671650tUe) C788130Up6.LJFF(InterfaceC1671650tUe.class, lifecycleOwner);
        } else {
            LifecycleOwner lifecycleOwner2 = mainActivityLifecycleOwner;
            if (lifecycleOwner2 != null) {
                C788130Up6.LIZ.getClass();
                interfaceC1671650tUe = (InterfaceC1671650tUe) C788130Up6.LJFF(InterfaceC1671650tUe.class, lifecycleOwner2);
            } else {
                interfaceC1671650tUe = null;
            }
        }
        monitorAbility("IMPFBarContainerAbility", interfaceC1671650tUe);
        return interfaceC1671650tUe;
    }
}
