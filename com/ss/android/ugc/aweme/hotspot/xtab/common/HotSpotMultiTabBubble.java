package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1022180cb7;
import X.C1331610keC;
import X.C1BTA;
import X.C1D5G;
import X.InterfaceC1005100c9Z;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble {
    public static final HotSpotMultiTabBubble LIZ = new HotSpotMultiTabBubble();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    public static int LIZJ = 1;
    public static boolean LIZLLL;

    public static void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || !topTabAbility.tabViewCompletedShow("homepage_pad_hot") || LIZLLL) {
            return;
        }
        LIZLLL = true;
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility == null) {
            return;
        }
        MapModeKtxKt.runOnUiThread(fragment, 0L, new ALambdaS839S0100000_8(mPFHomeTabBubbleAbility, 161));
    }

    public static boolean LIZIZ(final C1D5G c1d5g, final String str) {
        if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIIL(), "homepage_pad_hot")) {
            return false;
        }
        C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_pad_hot", str, 5);
        c1022180cb7.LIZJ = 5;
        c1022180cb7.LJ = true;
        c1022180cb7.LJFF = "homepage_pad_hot";
        c1022180cb7.LIZLLL = false;
        c1022180cb7.LIZIZ = "padhot_breaking_news_bubble";
        c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showBubble$2
            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.r90();
                }
                HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
                System.currentTimeMillis();
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
                HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
                BuildersKt__Builders_commonKt.launch$default(HotSpotMultiTabBubble.LIZIZ, null, null, new HotSpotMultiTabBubble$updateBubbleVersion$1(null), 3, null);
            }

            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
                String enterFrom;
                String strCurrentSelectTab;
                HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
                Activity currentActivity = ApplicationHolder.getCurrentActivity();
                if (currentActivity != null) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 == null || (strCurrentSelectTab = topTabAbility2.currentSelectTab(false)) == null) {
                            strCurrentSelectTab = "";
                        }
                        enterFrom = topTabAbility.getEnterFrom(strCurrentSelectTab, false);
                    } else {
                        enterFrom = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://land_tab?tabid=homepage_pad_hot&enter_from=");
                    sb.append(enterFrom);
                    SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb)).open();
                    IHotSpotFeedService.Companion.getClass();
                    C1331610keC.LIZIZ.mobEnterHomepageTrending("first_tab", enterFrom, "click_homepage_bubble");
                }
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                int i = HotSpotMultiTabBubble.LIZJ;
                if (i == 0) {
                    HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
                    CoroutineScopeKt.cancel$default(HotSpotMultiTabBubble.LIZIZ, null, 1, null);
                    EventBusWrapper.unregister(hotSpotMultiTabBubble);
                } else {
                    HotSpotMultiTabBubble.LIZJ = i - 1;
                    BuildersKt__Builders_commonKt.launch$default(HotSpotMultiTabBubble.LIZIZ, null, null, new HotSpotMultiTabBubble$showBubble$2$onFail$1(c1d5g, str, null), 3, null);
                }
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1D5G r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$1
            if (r0 == 0) goto Lad
            r4 = r15
            com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$1 r4 = (com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lad
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r5 = 4
            r11 = 3
            r6 = 2
            r0 = 1
            r8 = 0
            if (r1 == 0) goto L2f
            if (r1 == r0) goto L4a
            if (r1 == r6) goto L72
            if (r1 == r11) goto L8c
            if (r1 != r5) goto Lb4
            kotlin.ResultKt.throwOnFailure(r7)
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            r4.L$0 = r14
            r4.label = r0
            kotlinx.coroutines.CoroutineScope r7 = com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble.LIZIZ
            com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$getLandingBubbleText$2 r10 = new com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$getLandingBubbleText$2
            r10.<init>(r8)
            r9 = r8
            r12 = r8
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r7, r8, r9, r10, r11, r12)
            java.lang.Object r7 = r0.await(r4)
            if (r7 != r3) goto L51
            return r3
        L4a:
            java.lang.Object r14 = r4.L$0
            X.1D5G r14 = (X.C1D5G) r14
            kotlin.ResultKt.throwOnFailure(r7)
        L51:
            r2 = r7
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lbc
            int r0 = r2.length()
            if (r0 == 0) goto Lbc
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$2 r0 = new com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$2
            r0.<init>(r8)
            r4.L$0 = r14
            r4.L$1 = r2
            r4.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r0 != r3) goto L7d
            return r3
        L72:
            java.lang.Object r2 = r4.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r14 = r4.L$0
            X.1D5G r14 = (X.C1D5G) r14
            kotlin.ResultKt.throwOnFailure(r7)
        L7d:
            r4.L$0 = r14
            r4.L$1 = r2
            r4.label = r11
            r0 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r3) goto L97
            return r3
        L8c:
            java.lang.Object r2 = r4.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r14 = r4.L$0
            X.1D5G r14 = (X.C1D5G) r14
            kotlin.ResultKt.throwOnFailure(r7)
        L97:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$3 r0 = new com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$3
            r0.<init>(r14, r2, r8)
            r4.L$0 = r8
            r4.L$1 = r8
            r4.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r0 != r3) goto L2c
            return r3
        Lad:
            com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$1 r4 = new com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$1
            r4.<init>(r13, r15)
            goto L12
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble.LIZJ(X.1D5G, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
