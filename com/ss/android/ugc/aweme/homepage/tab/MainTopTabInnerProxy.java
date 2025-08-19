package com.ss.android.ugc.aweme.homepage.tab;

import X.C1021840caZ;
import X.C1021870cac;
import X.C1021890cae;
import X.C1D5G;
import X.C20267814Cb;
import X.C2208461BOv;
import X.C2397141Ilx;
import X.InterfaceC1004530c8e;
import X.InterfaceC1004980c9N;
import X.InterfaceC1021830caY;
import X.InterfaceC1021850caa;
import X.InterfaceC1021860cab;
import X.InterfaceC1021880cad;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MainTopTabInnerProxy implements InterfaceC1021830caY {
    public static final MainTopTabInnerProxy LIZ = new MainTopTabInnerProxy();

    @Override // X.InterfaceC1021830caY
    public final C20267814Cb LLLILZJ() {
        InterfaceC1021860cab interfaceC1021860cab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (interfaceC1021860cab = (InterfaceC1021860cab) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
            return interfaceC1021860cab.LLLILZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1021830caY
    public final void rj() {
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null) {
                interfaceC1021850caaLJJI.A0(false);
                return;
            }
            return;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        C1021840caZ.LIZ.oj();
    }

    @Override // X.InterfaceC1021830caY
    public final boolean C7() {
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null && interfaceC1021850caaLJJI.C7()) {
                return true;
            }
            return false;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        return C1021840caZ.LJFF(FollowNoticeType.LIVE.getComponentId());
    }

    @Override // X.InterfaceC1021830caY
    public final boolean Fd() {
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null && interfaceC1021850caaLJJI.Fd()) {
                return true;
            }
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getBadgeStyle("homepage_follow") != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1021830caY
    public final void LLIIIJ() {
        InterfaceC1021880cad interfaceC1021880cad;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null) {
                interfaceC1021850caaLJJI.LLIIIJ();
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) == null) {
            return;
        }
        interfaceC1021880cad.LLIIIJ();
    }

    @Override // X.InterfaceC1021830caY
    public final void LLIIIL() {
        InterfaceC1021880cad interfaceC1021880cad;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null) {
                interfaceC1021850caaLJJI.N81();
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) == null) {
            return;
        }
        interfaceC1021880cad.LLIIIL();
    }

    @Override // X.InterfaceC1021830caY
    public final int LLIZLLLIL() {
        InterfaceC1021860cab interfaceC1021860cab;
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI == null) {
                return 0;
            }
            return interfaceC1021850caaLJJI.LLIZLLLIL();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (interfaceC1021860cab = (InterfaceC1021860cab) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) == null) {
            return 0;
        }
        return interfaceC1021860cab.LLIZLLLIL();
    }

    @Override // X.InterfaceC1021830caY
    public final boolean b9() {
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null && interfaceC1021850caaLJJI.b9()) {
                return true;
            }
            return false;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        return C1021840caZ.LJFF(FollowNoticeType.OFTEN_WATCH.getComponentId());
    }

    @Override // X.InterfaceC1021830caY
    public final boolean eg() {
        String strYE;
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI == null || !interfaceC1021850caaLJJI.eg()) {
                return false;
            }
            return true;
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            strYE = mPFHomeTabBubbleAbility.yE();
        } else {
            strYE = null;
        }
        return Intrinsics.areEqual(strYE, "homepage_follow");
    }

    @Override // X.InterfaceC1021830caY
    public final boolean ij() {
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null && interfaceC1021850caaLJJI.ij()) {
                return true;
            }
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getBadgeStyle("homepage_follow") == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1021830caY
    public final void jj() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("checkShowing", true);
        bundle.putString("route_cid", "FollowHomeTab_showGeneralBubble_click");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.switchToTab("homepage_follow", bundle);
        }
        EventBusWrapper.post(new C1021890cae());
    }

    @Override // X.InterfaceC1021830caY
    public final int lj() {
        Integer numValueOf;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        int i = 0;
        for (String str : C2208461BOv.LIZIZ().LIZLLL()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (numValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(str))) != null && numValueOf.intValue() != 0) {
                i++;
            }
        }
        return i;
    }

    @Override // X.InterfaceC1021830caY
    public final void oj() {
        InterfaceC1021880cad interfaceC1021880cad;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null) {
                interfaceC1021850caaLJJI.A0(false);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) == null) {
            return;
        }
        interfaceC1021880cad.A0(false);
    }

    @Override // X.InterfaceC1021830caY
    public final void kj(final String str) {
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.0c8i
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = false;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1004550c8g interfaceC1004550c8g;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && topTabAbility.getTabPosition("homepage_nearby") >= 0 && (interfaceC1004550c8g = (InterfaceC1004550c8g) topTabAbility.getTabAbility(InterfaceC1004550c8g.class)) != null) {
                    interfaceC1004550c8g.EU0(str, this.b);
                }
            }
        }, "top_tab");
    }

    @Override // X.InterfaceC1021830caY
    public final void qj(final String str) {
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.0c8h
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = false;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1004550c8g interfaceC1004550c8g;
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && topTabAbility.getTabPosition("homepage_nearby") >= 0 && (interfaceC1004550c8g = (InterfaceC1004550c8g) topTabAbility.getTabAbility(InterfaceC1004550c8g.class)) != null) {
                    interfaceC1004550c8g.Jm0(str, this.b);
                }
            }
        }, "top_tab");
    }

    @Override // X.InterfaceC1021830caY
    public final boolean th(String componentId) {
        int badgeStyle;
        String componentId2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ) {
            InterfaceC1021850caa interfaceC1021850caaLJJI = C2397141Ilx.LIZIZ.LJJI();
            if (interfaceC1021850caaLJJI != null && interfaceC1021850caaLJJI.th(componentId)) {
                return true;
            }
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            badgeStyle = topTabAbility.getBadgeStyle("homepage_follow");
        } else {
            badgeStyle = 0;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            componentId2 = topTabAbility2.getComponentId("homepage_follow");
        } else {
            componentId2 = null;
        }
        if (badgeStyle != 0 && TextUtils.equals(componentId, componentId2)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1021830caY
    public final void nj(int i, NearbyPageType pageType) {
        InterfaceC1004530c8e interfaceC1004530c8e;
        InterfaceC1004980c9N interfaceC1004980c9N;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (interfaceC1004980c9N = (InterfaceC1004980c9N) topTabAbility.getTabAbility(InterfaceC1004980c9N.class)) != null) {
                interfaceC1004980c9N.qM0(i);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null || (interfaceC1004530c8e = (InterfaceC1004530c8e) topTabAbility2.getTabAbility(InterfaceC1004530c8e.class)) == null) {
            return;
        }
        interfaceC1004530c8e.Vn(i);
    }

    @Override // X.InterfaceC1021830caY
    public final void mj(NearbyPageType pageType, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, int i) {
        InterfaceC1004530c8e interfaceC1004530c8e;
        InterfaceC1004980c9N interfaceC1004980c9N;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (interfaceC1004980c9N = (InterfaceC1004980c9N) topTabAbility.getTabAbility(InterfaceC1004980c9N.class)) != null) {
                interfaceC1004980c9N.WB0(nearbyGeneralBubbleStruct, z, i);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null || (interfaceC1004530c8e = (InterfaceC1004530c8e) topTabAbility2.getTabAbility(InterfaceC1004530c8e.class)) == null) {
            return;
        }
        interfaceC1004530c8e.dk1(false, null, false, NearbyDotRemoveEvent.UNKNOWN.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    @Override // X.InterfaceC1021830caY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pj(com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo r7, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r8, X.AbstractC1004940c9J r9, kotlin.coroutines.Continuation<? super java.lang.Integer> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy$setNearbyTabDot$1
            if (r0 == 0) goto L74
            r4 = r10
            com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy$setNearbyTabDot$1 r4 = (com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy$setNearbyTabDot$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            r2 = 2
            if (r0 == 0) goto L30
            if (r0 == r3) goto L50
            if (r0 != r2) goto L7a
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            java.lang.Number r1 = (java.lang.Number) r1
            int r2 = r1.intValue()
        L2b:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r8 != r0) goto L5a
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L2b
            java.lang.Class<X.0c9N> r0 = X.InterfaceC1004980c9N.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.getTabAbility(r0)
            X.0c9N r0 = (X.InterfaceC1004980c9N) r0
            if (r0 == 0) goto L2b
            r4.label = r3
            java.lang.Object r1 = r0.x11(r7, r9, r4)
            if (r1 != r5) goto L53
            return r5
        L50:
            kotlin.ResultKt.throwOnFailure(r1)
        L53:
            java.lang.Number r1 = (java.lang.Number) r1
            int r2 = r1.intValue()
            goto L2b
        L5a:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L2b
            java.lang.Class<X.0c8e> r0 = X.InterfaceC1004530c8e.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r1 = r1.getTabAbility(r0)
            X.0c8e r1 = (X.InterfaceC1004530c8e) r1
            if (r1 == 0) goto L2b
            r4.label = r2
            r0 = 0
            java.lang.Object r1 = r1.lP(r7, r0, r4)
            if (r1 != r5) goto L25
            return r5
        L74:
            com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy$setNearbyTabDot$1 r4 = new com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy$setNearbyTabDot$1
            r4.<init>(r6, r10)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy.pj(com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, X.0c9J, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
