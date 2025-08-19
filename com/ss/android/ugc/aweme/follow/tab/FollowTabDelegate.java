package com.ss.android.ugc.aweme.follow.tab;

import X.AbstractC21647719h2;
import X.C0G0D;
import X.C1021840caZ;
import X.C1233880i6Z;
import X.C142P;
import X.C142S;
import X.C1BKW;
import X.C1BN0;
import X.C1BN7;
import X.C1BNM;
import X.C1BQV;
import X.C1BUP;
import X.C1D7I;
import X.C1D7J;
import X.C1D7Q;
import X.C202377140m;
import X.C20267814Cb;
import X.C20267914Cc;
import X.C2208721BPv;
import X.C2209671BTm;
import X.C2210121BVf;
import X.C2397141Ilx;
import X.C376701Rq;
import X.C509350JrW;
import X.C565630M0g;
import X.C782040UfH;
import X.C788130Up6;
import X.InterfaceC1021830caY;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1682730tmW;
import X.InterfaceC205148159b;
import X.InterfaceC2210461BWn;
import X.InterfaceC2254741D6v;
import Y.AObjectS158S0100000_20;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.follow.util.FollowThreadUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.homepage.pizza.HomeDotStrategyEnable;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.notice.api.bean.FollowLiveActivityInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FollowTabDelegate implements InterfaceC2254741D6v {
    public final C1BN7 LIZ;
    public C20267814Cb LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public AbstractC21647719h2 LJ;
    public final AObjectS182S0100000_46 LJFF;

    public final void LIZIZ() {
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        C1021840caZ.LIZ.LLIIIJ();
    }

    public final InterfaceC205148159b LJFF() {
        return (InterfaceC205148159b) this.LIZLLL.getValue();
    }

    public final IHomeTabAbilityCommon LIZLLL() {
        C1BN7 c1bn7 = this.LIZ;
        if (c1bn7 instanceof FollowHomeTab) {
            return EzHomePage.getTopTabAbility();
        }
        if (c1bn7 instanceof BottomFollowHomeTab) {
            return EzHomePage.getBottomTabAbility();
        }
        return null;
    }

    public final C1BNM LJI() {
        C1BN7 c1bn7 = this.LIZ;
        if (c1bn7 instanceof FollowHomeTab) {
            return ((C1BQV) c1bn7).a;
        }
        if (c1bn7 instanceof BottomFollowHomeTab) {
            return ((C1BUP) c1bn7).a;
        }
        throw new IllegalStateException("not implemented");
    }

    @Override // X.InterfaceC2254741D6v
    public final C20267814Cb LLLILZJ() {
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL = LIZLLL();
        if (iHomeTabAbilityCommonLIZLLL != null) {
            String str = LJI().LJ;
            Intrinsics.checkNotNull(str);
            if (iHomeTabAbilityCommonLIZLLL.getBadgeStyle(str) == 3) {
                return this.LIZIZ;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC2254741D6v
    public final void LIZ() {
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        C2210121BVf.LIZJ(MultiTabBubble.FOLLOW);
        C2210121BVf.LIZJ(MultiTabBubble.MALL_GUIDE_FULL_FOR_FOLLOW_MULTI_TAB);
        if ((this.LIZ instanceof FollowHomeTab) && LJ() != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null) {
            AObjectS182S0100000_46 observer = this.LJFF;
            Intrinsics.checkNotNullParameter(observer, "observer");
            viewModel.g.removeObserver(observer);
        }
    }

    public final FragmentActivity LIZJ() {
        C1BN7 c1bn7 = this.LIZ;
        if (c1bn7 instanceof FollowHomeTab) {
            return ((C1BQV) c1bn7).LJJIJLIJ();
        }
        Context baseContext = LJI().LIZIZ;
        while (baseContext instanceof ContextWrapper) {
            if (baseContext instanceof Activity) {
                return (FragmentActivity) baseContext;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return (FragmentActivity) baseContext;
    }

    public final boolean LJIIIZ() {
        C1BN7 c1bn7 = this.LIZ;
        if (c1bn7 instanceof FollowHomeTab) {
            return ((C1BQV) c1bn7).LJJJJI();
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null) {
            return false;
        }
        String str = LJI().LJ;
        Intrinsics.checkNotNull(str);
        if (bottomTabAbility.getTabPosition(str) < 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2254741D6v
    public final void LJJLIIIJL() {
        C142S.LIZLLL();
        C2397141Ilx.LIZIZ.LJJIII().LJIILJJIL();
        C142P c142p = C142P.LIZ;
        ((LinkedHashMap) C142P.LJIIIIZZ).clear();
        if (C202377140m.LJIIIIZZ) {
            FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
            FollowAidPreloadPlayDataMgr.LIZLLL("tab_leave");
        }
    }

    @Override // X.InterfaceC2254741D6v
    public final int LLIZLLLIL() {
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL = LIZLLL();
        if (iHomeTabAbilityCommonLIZLLL != null) {
            String str = LJI().LJ;
            Intrinsics.checkNotNull(str);
            if (iHomeTabAbilityCommonLIZLLL.getBadgeStyle(str) != 2 || !LJIIIZ()) {
                return 0;
            }
            return this.LIZJ;
        }
        return 0;
    }

    @Override // X.InterfaceC2254741D6v
    public final void LLLJIL() {
        FragmentActivity fragmentActivityLJ = LJ();
        if (fragmentActivityLJ != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJ);
            if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.Vl1()) {
                C2208721BPv.LJFF(0, "homepage_follow", "yellow_dot", 0, false, null, null);
            }
        }
    }

    @Override // X.InterfaceC2254741D6v
    public final void onEnter() {
        String strWW0;
        if (this.LIZ instanceof FollowHomeTab) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility == null || (strWW0 = mPFTabChangeAbility.WW0("homepage_home")) == null) {
                strWW0 = "";
            }
        } else {
            strWW0 = "bottom_click";
        }
        C1233880i6Z.LIZ("tab_enter_type", strWW0);
        LJFF().LJJI();
        EventBusWrapper.post(new C1D7Q());
    }

    public final FragmentActivity LJ() {
        C1BN7 c1bn7 = this.LIZ;
        if (c1bn7 instanceof FollowHomeTab) {
            return ((C1BQV) c1bn7).b.LJIILIIL();
        }
        if (LJI().LIZIZ instanceof FragmentActivity) {
            return (FragmentActivity) LJI().LIZIZ;
        }
        AhaUtil.Companion companion = AhaUtil.Companion;
        companion.activity().getClass();
        if (ActivityStack.getMainActivity() instanceof FragmentActivity) {
            companion.activity().getClass();
            return (FragmentActivity) ActivityStack.getMainActivity();
        }
        return LIZJ();
    }

    @Override // X.InterfaceC2254741D6v
    public final void LLIIIJ() {
        if (!LJIIIZ()) {
            CrashlyticsWrapper.log(5, "FollowHomeTab", "setShowFollowDotLive called when follow not visible");
            return;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        if (C1021840caZ.LJ()) {
            A0(false);
            return;
        }
        InterfaceC205148159b interfaceC205148159bLJJIII = C2397141Ilx.LIZIZ.LJJIII();
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            interfaceC205148159bLJJIII.LJJIII(FollowNoticeType.LIVE.getGroup(), false, false, null);
            IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL = LIZLLL();
            if (iHomeTabAbilityCommonLIZLLL != null) {
                String str = LJI().LJ;
                Intrinsics.checkNotNull(str);
                iHomeTabAbilityCommonLIZLLL.hideRedPointOrBadge(str, 0, false);
                return;
            }
            return;
        }
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL2 = LIZLLL();
        if (iHomeTabAbilityCommonLIZLLL2 != null) {
            String str2 = LJI().LJ;
            Intrinsics.checkNotNull(str2);
            iHomeTabAbilityCommonLIZLLL2.hideRedPointOrBadge(str2, 0, false);
        }
        interfaceC205148159bLJJIII.LJJIII(FollowNoticeType.LIVE.getGroup(), false, false, null);
    }

    @Override // X.InterfaceC2254741D6v
    public final void LLIIIL() {
        InterfaceC205148159b interfaceC205148159bLJJIII = C2397141Ilx.LIZIZ.LJJIII();
        if (!LJIIIZ()) {
            CrashlyticsWrapper.log(5, "FollowHomeTab", "setShowFollowDotCount called when follow not visible");
            return;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        if (C1021840caZ.LJ()) {
            A0(false);
            return;
        }
        IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL = LIZLLL();
        if (iHomeTabAbilityCommonLIZLLL != null) {
            String str = LJI().LJ;
            Intrinsics.checkNotNull(str);
            iHomeTabAbilityCommonLIZLLL.hideRedPointOrBadge(str, 0, false);
        }
        interfaceC205148159bLJJIII.LJJIII(FollowNoticeType.DOT_COUNT.getGroup(), false, false, null);
    }

    @Override // X.InterfaceC2254741D6v
    public final void LLLIZZ() {
        C2209671BTm viewModel;
        ITopTabAbility topTabAbility;
        FragmentActivity fragmentActivityLJ;
        Runnable runnable = new Runnable() { // from class: X.1BUw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC205148159b interfaceC205148159bLJJIII = C2397141Ilx.LIZIZ.LJJIII();
                FragmentActivity fragmentActivityLIZJ = this.a.LIZJ();
                Intrinsics.checkNotNull(fragmentActivityLIZJ);
                interfaceC205148159bLJJIII.LJIJJLI(fragmentActivityLIZJ, new AObjectS182S0100000_46(this.a, 126));
            }
        };
        Lazy lazy = FollowThreadUtil.LIZ;
        ((Handler) FollowThreadUtil.LIZ.getValue()).post(runnable);
        if ((this.LIZ instanceof FollowHomeTab) && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (fragmentActivityLJ = LJ()) != null) {
            topTabAbility.getViewModel().c.observe(fragmentActivityLJ, new C509350JrW(new ALambdaS904S0100000_20(topTabAbility, 169)));
        }
        C2210121BVf.LIZ(MultiTabBubble.FOLLOW, new InterfaceC2210461BWn() { // from class: X.1BWT
            @Override // X.InterfaceC2210461BWn
            public final void LIZIZ() {
                LIZ();
            }

            @Override // X.InterfaceC2210461BWn
            public final void LIZ() {
                InterfaceC2265571DfE bubbleManager;
                IHomeTabAbilityCommon iHomeTabAbilityCommonLIZLLL = this.LIZ.LIZLLL();
                if (iHomeTabAbilityCommonLIZLLL != null && (bubbleManager = iHomeTabAbilityCommonLIZLLL.getBubbleManager()) != null) {
                    bubbleManager.LIZ();
                }
            }
        });
        FragmentActivity fragmentActivityLJ2 = LJ();
        if (fragmentActivityLJ2 != null) {
            C782040UfH.LIZ(fragmentActivityLJ2);
            AbstractC21647719h2.w.getClass();
            this.LJ = C565630M0g.LIZ(fragmentActivityLJ2);
            if (this.LIZ instanceof FollowHomeTab) {
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null && (viewModel = topTabAbility2.getViewModel()) != null) {
                    AObjectS182S0100000_46 observer = this.LJFF;
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    viewModel.g.observe(fragmentActivityLJ2, observer);
                }
                AbstractC21647719h2 abstractC21647719h2 = this.LJ;
                if (abstractC21647719h2 != null) {
                    abstractC21647719h2.Bl1(fragmentActivityLJ2, new AObjectS158S0100000_20(fragmentActivityLJ2, 36));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021f  */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC2254741D6v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate.LLLJ():void");
    }

    public FollowTabDelegate(C1BN7 followTab) {
        Intrinsics.checkNotNullParameter(followTab, "followTab");
        this.LIZ = followTab;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(325));
        this.LJFF = new AObjectS182S0100000_46(this, 125);
    }

    public static void LJIIJJI(String str) {
        C1D7I c1d7i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("notice_type", str);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        if (TextUtils.equals(str, "live")) {
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            C20267814Cb c20267814CbLLLILZJ = C1021840caZ.LIZ.LLLILZJ();
            if (c20267814CbLLLILZJ != null && (c1d7i = c20267814CbLLLILZJ.LIZIZ) != null) {
                Intrinsics.checkNotNull(c1d7i);
                if (c1d7i.LIZIZ() != null) {
                    C1D7I c1d7i2 = c20267814CbLLLILZJ.LIZIZ;
                    Intrinsics.checkNotNull(c1d7i2);
                    FollowLiveActivityInfo followLiveActivityInfoLIZIZ = c1d7i2.LIZIZ();
                    Intrinsics.checkNotNull(followLiveActivityInfoLIZIZ);
                    if (!TextUtils.isEmpty(followLiveActivityInfoLIZIZ.getType())) {
                        C1D7I c1d7i3 = c20267814CbLLLILZJ.LIZIZ;
                        Intrinsics.checkNotNull(c1d7i3);
                        FollowLiveActivityInfo followLiveActivityInfoLIZIZ2 = c1d7i3.LIZIZ();
                        Intrinsics.checkNotNull(followLiveActivityInfoLIZIZ2);
                        eventMapBuilderNewBuilder.appendParam("notice_type", followLiveActivityInfoLIZIZ2.getType());
                    }
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_social_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate", "com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate", "mobFeedFollowNoticeWhenAtRecommend", "(Ljava/lang/String;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    @Override // X.InterfaceC2254741D6v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0(boolean r15) {
        /*
            r14 = this;
            X.1Ilx r0 = X.C2397141Ilx.LIZIZ
            X.159b r4 = r0.LJJIII()
            boolean r0 = r14.LJIIIZ()
            if (r0 != 0) goto L15
            java.lang.String r2 = "setShowFollowDot called when follow not visible"
            r1 = 5
            java.lang.String r0 = "FollowHomeTab"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            return
        L15:
            r7 = 0
            if (r15 == 0) goto L4a
            int r0 = r4.LJIIJJI()
            r3 = 1
            if (r0 != r3) goto L4a
            X.C2208721BPv.LJI()
            com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon r5 = r14.LIZLLL()
            if (r5 == 0) goto L3b
            X.1BNM r0 = r14.LJI()
            java.lang.String r6 = r0.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r9 = ""
            r8 = r6
            r10 = r7
            r11 = r7
            r12 = r7
            r13 = r7
            r5.showRedPoint(r6, r7, r8, r9, r10, r11, r12, r13)
        L3b:
            java.lang.String r0 = "yellow_dot"
            LJIIJ(r14, r0)
        L40:
            com.ss.android.ugc.aweme.dot.FollowNoticeType r0 = com.ss.android.ugc.aweme.dot.FollowNoticeType.DOT
            int r0 = r0.getGroup()
            r4.LJJIII(r0, r15, r3, r7)
            return
        L4a:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon r2 = r14.LIZLLL()
            r3 = 0
            if (r2 == 0) goto L40
            X.1BNM r0 = r14.LJI()
            java.lang.String r1 = r0.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.hideRedPointOrBadge(r1, r0, r3)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate.A0(boolean):void");
    }

    public final boolean LJIIIIZZ(int i) {
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
            return C142P.LIZ.LJJIIZI(i);
        }
        if (this.LIZ instanceof FollowHomeTab) {
            if (i == FollowNoticeType.LIVE.getGroup()) {
                AbstractC21647719h2 abstractC21647719h2 = this.LJ;
                Intrinsics.checkNotNull(abstractC21647719h2);
                return abstractC21647719h2.Wl1();
            }
            if (i == FollowNoticeType.DOT.getGroup()) {
                AbstractC21647719h2 abstractC21647719h22 = this.LJ;
                Intrinsics.checkNotNull(abstractC21647719h22);
                return abstractC21647719h22.Vl1();
            }
            if (i == FollowNoticeType.DOT_COUNT.getGroup()) {
                AbstractC21647719h2 abstractC21647719h23 = this.LJ;
                Intrinsics.checkNotNull(abstractC21647719h23);
                return abstractC21647719h23.Ul1();
            }
            if (i != FollowNoticeType.OFTEN_WATCH.getGroup()) {
                return false;
            }
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            return C1021840caZ.LIZ.b9();
        }
        if (i == FollowNoticeType.LIVE.getGroup()) {
            return Intrinsics.areEqual(C142S.LIZ, "live");
        }
        if (i == FollowNoticeType.DOT.getGroup()) {
            AbstractC21647719h2 abstractC21647719h24 = this.LJ;
            Intrinsics.checkNotNull(abstractC21647719h24);
            return abstractC21647719h24.Vl1();
        }
        if (i == FollowNoticeType.DOT_COUNT.getGroup()) {
            AbstractC21647719h2 abstractC21647719h25 = this.LJ;
            Intrinsics.checkNotNull(abstractC21647719h25);
            return abstractC21647719h25.Ul1();
        }
        if (i != FollowNoticeType.OFTEN_WATCH.getGroup()) {
            return false;
        }
        return Intrinsics.areEqual(C142S.LIZ, "most_visit");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2254741D6v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0(final X.C20267914Cc r22) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate.B0(X.14Cc):void");
    }

    public static void LJIIJ(FollowTabDelegate followTabDelegate, String str) {
        followTabDelegate.getClass();
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
            C2208721BPv.LJFF(0, "homepage_hot", str, 0, true, null, null);
        }
    }

    @Override // X.InterfaceC2254741D6v
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_follow", (Map<String, String>) params, "com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate", "com.ss.android.ugc.aweme.follow.tab.FollowTabDelegate", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public final void LJII(int i, C20267914Cc c20267914Cc) {
        C1D7J c1d7j;
        int i2;
        Integer numValueOf;
        if (i != 0) {
            if (i != 1) {
                c1d7j = new C1D7J(0, 0, null, false, 14);
            } else {
                c1d7j = new C1D7J(1, 0, null, true, 12);
            }
        } else {
            c1d7j = new C1D7J(c20267914Cc.LIZIZ.LIZ, 0, null, true, 12);
        }
        if (!HomeDotStrategyEnable.LIZ() || (i2 = c1d7j.LIZIZ) == c20267914Cc.LIZIZ.LIZ) {
            LJIIJ(this, c20267914Cc.LIZJ);
        } else if (i2 == 1) {
            LJIIJ(this, "yellow_dot");
        }
        LJFF().LJJIIJ(c20267914Cc.LIZ);
        InterfaceC205148159b interfaceC205148159bLJFF = LJFF();
        C20267814Cb c20267814Cb = c20267914Cc.LIZ;
        if (c20267814Cb != null) {
            numValueOf = Integer.valueOf(c20267814Cb.LIZJ);
        } else {
            numValueOf = null;
        }
        interfaceC205148159bLJFF.LJJIII(C0G0D.LJI(numValueOf), true, c1d7j.LIZ, c20267914Cc.LIZ);
        if (c1d7j.LIZ) {
            LJFF().LJJ(false);
        }
        Function1<C1D7J, Unit> function1 = c20267914Cc.LIZLLL;
        if (function1 != null) {
            function1.invoke(c1d7j);
        }
    }

    @Override // X.InterfaceC2254741D6v
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        LifecycleOwner lifecycleOwner;
        int followStatus;
        Aweme currentItem;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((this.LIZ instanceof FollowHomeTab) && event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB && Intrinsics.areEqual(publicMobParams.LIZ, "homepage_hot") && (lifecycleOwner = (LifecycleOwner) LJI().LIZIZ) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1665400tKZ.class, lifecycleOwner);
            if (interfaceC1682730tmW != null && (currentItem = interfaceC1682730tmW.getCurrentItem()) != null && (author = currentItem.getAuthor()) != null) {
                followStatus = author.getFollowStatus();
            } else {
                followStatus = -1;
            }
            linkedHashMap.put("relation_tag", String.valueOf(followStatus));
        }
        linkedHashMap.put("is_enter_by_dot_bubble", String.valueOf(LJFF().LJJII()));
        if (event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB) {
            String strLJJIJ = LJFF().LJJIJ();
            if (StringExtKt.isNotNullOrEmpty(strLJJIJ) && strLJJIJ != null) {
                linkedHashMap.put("bubble_anchor_id", strLJJIJ);
            }
        }
        linkedHashMap.putAll(LegouBizServiceDefault.LJJIJLIJ().getExtraMobParams("homepage_follow", event, publicMobParams));
        return linkedHashMap;
    }
}
