package com.ss.android.ugc.aweme.follow.tab;

import X.AbstractC1022410cbU;
import X.AbstractC21647719h2;
import X.C0G0D;
import X.C1003310c6g;
import X.C1021840caZ;
import X.C1022170cb6;
import X.C1022200cb9;
import X.C1022210cbA;
import X.C1233880i6Z;
import X.C1299460joL;
import X.C1328330kYu;
import X.C142P;
import X.C142S;
import X.C143X;
import X.C1920010zxE;
import X.C19518411Hv;
import X.C1B2O;
import X.C1BKW;
import X.C1BN0;
import X.C1BNM;
import X.C1BQV;
import X.C1D5G;
import X.C1D7I;
import X.C1D7J;
import X.C1D7K;
import X.C1D7L;
import X.C1D7M;
import X.C1D7N;
import X.C1D7O;
import X.C1D7Q;
import X.C1FJM;
import X.C20191713sm;
import X.C20223013xp;
import X.C20223213xr;
import X.C202377140m;
import X.C20267814Cb;
import X.C20267914Cc;
import X.C2179011A9o;
import X.C2207191BJy;
import X.C2208721BPv;
import X.C2209671BTm;
import X.C2210121BVf;
import X.C2236501CYr;
import X.C2375009Cf;
import X.C2397141Ilx;
import X.C3110012j;
import X.C376701Rq;
import X.C565630M0g;
import X.C782040UfH;
import X.C788130Up6;
import X.C853003Ev;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1021830caY;
import X.InterfaceC1021860cab;
import X.InterfaceC1021880cad;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1682730tmW;
import X.InterfaceC202448143f;
import X.InterfaceC205148159b;
import X.InterfaceC2206011BFk;
import X.InterfaceC2209291BSa;
import X.InterfaceC2210461BWn;
import X.InterfaceC2254741D6v;
import Y.AObjectS158S0100000_20;
import Y.AObjectS161S0100000_23;
import Y.AObjectS96S0200000_46;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.follow.util.FollowThreadUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabBubble;
import com.ss.android.ugc.aweme.homepage.pizza.HomeDotStrategyEnable;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.notice.api.bean.FollowLiveActivityInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FollowHomeTab extends C1BQV implements InterfaceC1021880cad, InterfaceC1021860cab, C1FJM, IEnterTabPredict {
    public final Lazy c;
    public int d;
    public C20267814Cb e;
    public final Lazy f;
    public AbstractC21647719h2 g;
    public final AObjectS96S0200000_46 h;
    public boolean i;
    public boolean j;

    @Override // X.C1BQV, X.C1BN7
    public final Integer LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-main_fragment_follow_tryToLocate_cache_first_new", "");
        try {
            LJJLIIIIJ();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.C1FJM
    public final String LJJIII() {
        return "default";
    }

    @Override // X.C1BQV
    public final void LJJJLIIL() {
        this.i = false;
    }

    @Override // X.C1FJM
    public final void j4() {
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return HtsFollowTwoColumnsAb.LIZ() ? 1 : 0;
    }

    public final void LJJLI() {
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        C1021840caZ.LIZ.LLIIIJ();
    }

    public final InterfaceC205148159b LJJLIIIJ() {
        return (InterfaceC205148159b) this.f.getValue();
    }

    public final InterfaceC2254741D6v LJJLIIIJJI() {
        return (InterfaceC2254741D6v) this.c.getValue();
    }

    public final void LJJLJ() {
        if (this.i) {
            return;
        }
        this.i = true;
        if (C3110012j.LIZ) {
            C143X.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START, IEnterTabPredict.SCENE.SCENE_AFTER_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET};
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        FragmentActivity fragmentActivityLJJIJLIJ;
        super.LJJJLZIJ();
        LJJLJLI("touch_down");
        if (C202377140m.LJIILLIIL && (fragmentActivityLJJIJLIJ = LJJIJLIJ()) != null) {
            C2397141Ilx.LIZIZ.LJJJ(fragmentActivityLJJIJLIJ);
        }
        LJJLJ();
    }

    @Override // X.C1BQV
    public final void LJJJZ() {
        C20223213xr c20223213xrLIZ;
        super.LJJJZ();
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null && (c20223213xrLIZ = C20223013xp.LIZ(fragmentActivityLJJIJLIJ)) != null) {
            LJJLIIIJLLLLLLLZ(c20223213xrLIZ.c);
            FragmentActivity fragmentActivityLJJIJLIJ2 = LJJIJLIJ();
            if (fragmentActivityLJJIJLIJ2 != null) {
                C2397141Ilx.LIZIZ.LJJJ(fragmentActivityLJJIJLIJ2);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        if (C1328330kYu.LIZIZ.LJ() || !HtsFollowTwoColumnsAb.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJJLIIIIJ() {
        String strWW0;
        this.j = true;
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.onEnter();
                return;
            }
            return;
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility == null || (strWW0 = mPFTabChangeAbility.WW0("homepage_home")) == null) {
            strWW0 = "";
        }
        C1233880i6Z.LIZ("tab_enter_type", strWW0);
        LJJLIIIJ().LJJI();
        EventBusWrapper.post(new C1D7Q());
    }

    @Override // X.InterfaceC1021860cab
    public final int LLIZLLLIL() {
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI == null) {
                return 0;
            }
            return interfaceC2254741D6vLJJLIIIJJI.LLIZLLLIL();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            String str = this.a.LJ;
            Intrinsics.checkNotNull(str);
            if (topTabAbility.getBadgeStyle(str) != 2 || !LJJJJI()) {
                return 0;
            }
            return this.d;
        }
        return 0;
    }

    @Override // X.InterfaceC1021860cab
    public final C20267814Cb LLLILZJ() {
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI == null) {
                return null;
            }
            return interfaceC2254741D6vLJJLIIIJJI.LLLILZJ();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            String str = this.a.LJ;
            Intrinsics.checkNotNull(str);
            if (topTabAbility.getBadgeStyle(str) == 3) {
                return this.e;
            }
        }
        return null;
    }

    public final String LJJLIIIJILLIZJL() {
        C1D7I c1d7i;
        FollowLiveActivityInfo followLiveActivityInfoLIZIZ;
        String type;
        Integer numLJJIJIIJI = LJJLIIIJ().LJJIJIIJI();
        if (numLJJIJIIJI != null && numLJJIJIIJI.intValue() == 155) {
            return "high_value_bubble";
        }
        Integer numLJJIJIIJI2 = LJJLIIIJ().LJJIJIIJI();
        if (numLJJIJIIJI2 != null && numLJJIJIIJI2.intValue() == 154) {
            return "most_visit_bubble";
        }
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ == null) {
            return null;
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJJIJLIJ);
        if (abstractC21647719h2LIZ == null) {
            return null;
        }
        if (abstractC21647719h2LIZ.Wl1()) {
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            C20267814Cb c20267814CbLLLILZJ = C1021840caZ.LIZ.LLLILZJ();
            if (c20267814CbLLLILZJ == null || (c1d7i = c20267814CbLLLILZJ.LIZIZ) == null || (followLiveActivityInfoLIZIZ = c1d7i.LIZIZ()) == null || (type = followLiveActivityInfoLIZIZ.getType()) == null) {
                return "live";
            }
            return type;
        }
        if (abstractC21647719h2LIZ.Ul1()) {
            return "number_dot";
        }
        if (abstractC21647719h2LIZ.Vl1()) {
            return "yellow_dot";
        }
        InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
        if (!C1021840caZ.LIZ.b9()) {
            return null;
        }
        return "most_visit";
    }

    @Override // X.InterfaceC1021880cad
    public final void LLIIIJ() {
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLIIIJ();
                return;
            }
            return;
        }
        if (!LJJJJI()) {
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
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                String str = this.a.LJ;
                Intrinsics.checkNotNull(str);
                topTabAbility.hideRedPointOrBadge(str, 0, false);
                return;
            }
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            String str2 = this.a.LJ;
            Intrinsics.checkNotNull(str2);
            topTabAbility2.hideRedPointOrBadge(str2, 0, false);
        }
        interfaceC205148159bLJJIII.LJJIII(FollowNoticeType.LIVE.getGroup(), false, false, null);
    }

    @Override // X.InterfaceC1021880cad
    public final void LLIIIL() {
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLIIIL();
                return;
            }
            return;
        }
        InterfaceC205148159b interfaceC205148159bLJJIII = C2397141Ilx.LIZIZ.LJJIII();
        if (!LJJJJI()) {
            CrashlyticsWrapper.log(5, "FollowHomeTab", "setShowFollowDotCount called when follow not visible");
            return;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        if (C1021840caZ.LJ()) {
            A0(false);
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            String str = this.a.LJ;
            Intrinsics.checkNotNull(str);
            topTabAbility.hideRedPointOrBadge(str, 0, false);
        }
        interfaceC205148159bLJJIII.LJJIII(FollowNoticeType.DOT_COUNT.getGroup(), false, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1021860cab
    public final void Ck() throws JSONException {
        Integer numValueOf;
        Fragment fragment;
        C1B2O c1b2o;
        IMainActivity iMainActivity;
        boolean z;
        int showCount;
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLLJ();
                return;
            }
            return;
        }
        Fragment curFragment = null;
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-main_fragment_follow_tryToLocate_cache_first_new"), null);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            numValueOf = Integer.valueOf(topTabAbility.getTabEnterMethod());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            LJJLIIIJLLLLLLLZ(2);
        }
        if (numValueOf != null && numValueOf.intValue() == 2 && C2375009Cf.LIZ().getBoolean("shouldShowScrollToFeedFollowGuide", true)) {
            C2375009Cf.LIZ().edit().putBoolean("shouldShowScrollToFeedFollowGuide", false).apply();
        }
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        if ((fragment instanceof C1B2O) && (c1b2o = (C1B2O) fragment) != null && C2397141Ilx.LIZIZ.LJJJJ(c1b2o) && LJJIJLIJ() != null && this.g != null) {
            if (LJJLIIIJLJLI(FollowNoticeType.DOT.getGroup())) {
                InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                LJJLIL("yellow_dot");
                C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                c2397141Ilx.LJJLIIIIJ().LJI();
                c2397141Ilx.LJJLIIIIJ().LJ();
                C2208721BPv.LJFF(0, "homepage_hot", "yellow_dot", 0, false, null, null);
            }
            if (LJJLIIIJLJLI(FollowNoticeType.LIVE.getGroup())) {
                LJJLIL("live");
                C2397141Ilx c2397141Ilx2 = C2397141Ilx.LIZIZ;
                c2397141Ilx2.LJJLIIIIJ().LJI();
                c2397141Ilx2.LJJLIIIIJ().LJ();
                C2208721BPv.LJFF(0, "homepage_hot", "live", 0, false, null, null);
            }
            if (LJJLIIIJLJLI(FollowNoticeType.DOT_COUNT.getGroup())) {
                LJJLIL("number_dot");
                AbstractC21647719h2 abstractC21647719h2 = this.g;
                Intrinsics.checkNotNull(abstractC21647719h2);
                InterfaceC202448143f interfaceC202448143f = abstractC21647719h2.s;
                if (interfaceC202448143f != null) {
                    showCount = interfaceC202448143f.getShowCount();
                } else {
                    showCount = 0;
                }
                C2397141Ilx c2397141Ilx3 = C2397141Ilx.LIZIZ;
                c2397141Ilx3.LJJLIIIIJ().LJI();
                c2397141Ilx3.LJJLIIIIJ().LJ();
                C2208721BPv.LJFF(showCount, "homepage_hot", "number_dot", 0, false, null, null);
            }
            if (LJJLIIIJLJLI(FollowNoticeType.OFTEN_WATCH.getGroup())) {
                LJJLIL("most_visit");
                C2397141Ilx c2397141Ilx4 = C2397141Ilx.LIZIZ;
                c2397141Ilx4.LJJLIIIIJ().LJI();
                c2397141Ilx4.LJJLIIIIJ().LJ();
                C2208721BPv.LJFF(0, "homepage_hot", "most_visit", 0, false, null, null);
            }
            AbstractC21647719h2 abstractC21647719h22 = this.g;
            Intrinsics.checkNotNull(abstractC21647719h22);
            abstractC21647719h22.Wl1();
            if (c1b2o != null) {
                InterfaceC2206011BFk iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldRefreshTriggeredByNotice, FollowFeedService.getFollowDotNoticeManager().isAnyFollowNoticeViewShow() = ");
                C2397141Ilx c2397141Ilx5 = C2397141Ilx.LIZIZ;
                sb.append(c2397141Ilx5.LJJIII().LJIIZILJ());
                sb.append(", isAnyFollowNoticeStatusShow() = ");
                sb.append(c2397141Ilx5.LJJIII().LJIILLIIL());
                ALog.i("FollowHomeTab", StringBuilderCache.release(sb));
                if (iMFSwipeRefreshAbility != null && iMFSwipeRefreshAbility.T10()) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null && topTabAbility2.getTabEnterMethod() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        iMFSwipeRefreshAbility.eT(8, "", true);
                    } else {
                        iMFSwipeRefreshAbility.eT(2, "", true);
                    }
                } else {
                    KeyEventDispatcher.Component componentLJJIJLIJ = LJJIJLIJ();
                    if ((componentLJJIJLIJ instanceof IMainActivity) && (iMainActivity = (IMainActivity) componentLJJIJLIJ) != null) {
                        curFragment = iMainActivity.getCurFragment();
                    }
                    if ((curFragment instanceof InterfaceC2209291BSa) && (curFragment instanceof LifecycleOwner)) {
                        c2397141Ilx5.LJJJJZI(curFragment);
                    }
                }
            }
            InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
            InterfaceC1021830caY interfaceC1021830caY3 = C1021840caZ.LIZ;
            interfaceC1021830caY3.oj();
            FollowFlowerYellowDotDowngrade.LIZIZ();
            interfaceC1021830caY3.LLIIIL();
            LJJLI();
            if (c1b2o != null) {
                c1b2o.wV(System.currentTimeMillis());
            }
        }
        AbstractC21647719h2 abstractC21647719h23 = this.g;
        if (abstractC21647719h23 != null && abstractC21647719h23.Vl1()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("notice_type", "yellow_dot");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tab.fol47", "mfolnotdot", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("follow_notice_dis");
            mobClickObtain.setLabelName("follow_bottom_tab");
            mobClickObtain.setJsonObject(jSONObject);
            MobClickHelper.onEvent(mobClickObtain);
        }
        EventBusWrapper.post(new C1003310c6g());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(FamiliarTabService.INSTANCE.cornerExtensionsService().LIZ());
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && LJJIJLIJ() != null) {
            C2397141Ilx c2397141Ilx6 = C2397141Ilx.LIZIZ;
            FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
            Intrinsics.checkNotNull(fragmentActivityLJJIJLIJ);
            Boolean boolLJJLIIIJ = c2397141Ilx6.LJJLIIIJ(fragmentActivityLJJIJLIJ);
            if (boolLJJLIIIJ != null) {
                boolean zBooleanValue = boolLJJLIIIJ.booleanValue();
                AbstractC21647719h2 abstractC21647719h24 = this.g;
                if (abstractC21647719h24 != null) {
                    abstractC21647719h24.Ol1("FollowHomeTab#onEnterFollowTabEx", !zBooleanValue);
                }
            }
        }
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        LJJLJLI("scroll_offset");
        LJJLJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 148));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(324));
        this.h = new AObjectS96S0200000_46(this, tabContext, 3);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLLIZZ();
                return;
            }
            return;
        }
        C142S.LIZLLL();
        C2397141Ilx.LIZIZ.LJJIII().LJIILJJIL();
        C142P c142p = C142P.LIZ;
        ((LinkedHashMap) C142P.LJIIIIZZ).clear();
        if (C202377140m.LJIIIIZZ) {
            FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
            FollowAidPreloadPlayDataMgr.LIZLLL("tab_leave");
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        super.LJJIIJZLJL(c2207191BJy);
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLLJIL();
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJJIJLIJ);
            if (abstractC21647719h2LIZ != null && abstractC21647719h2LIZ.Vl1()) {
                C2208721BPv.LJFF(0, "homepage_follow", "yellow_dot", 0, false, null, null);
            }
        }
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        EventBusWrapper.unregister(this);
        C2210121BVf.LIZJ(MultiTabBubble.FOLLOW);
        C2210121BVf.LIZJ(MultiTabBubble.MALL_GUIDE_FULL_FOR_FOLLOW_MULTI_TAB);
        if (LJJIJLIJ() != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null) {
            AObjectS96S0200000_46 observer = this.h;
            Intrinsics.checkNotNullParameter(observer, "observer");
            viewModel.g.removeObserver(observer);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        String str;
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            C1299460joL c1299460joLZk1 = C1299460joL.Zk1(fragmentActivityLJJIJLIJ);
            Intrinsics.checkNotNullExpressionValue(c1299460joLZk1, "getViewModel(...)");
            if (i == 2) {
                str = "slide";
            } else {
                str = "click";
            }
            c1299460joLZk1.a = str;
            int i2 = c1299460joLZk1.d;
            if (i2 < 2) {
                c1299460joLZk1.d = i2 + 1;
            }
            if (c1299460joLZk1.Yk1()) {
                c1299460joLZk1.b = System.currentTimeMillis();
            }
        }
    }

    public final void LJJLJLI(final String str) {
        if (!this.i) {
            if (C3110012j.LIZ || C202377140m.LJIILLIIL) {
                Runnable runnable = new Runnable() { // from class: X.14Dm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C03CA.LIZ("follow_preload_event", TuplesKt.to("is_valid", String.valueOf(this.a.j)), TuplesKt.to("preload_type", str));
                    }
                };
                Lazy lazy = FollowThreadUtil.LIZ;
                ((Handler) FollowThreadUtil.LIZ.getValue()).postDelayed(runnable, 1000L);
            }
        }
    }

    public static void LJJLIL(String str) {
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_social_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "mobFeedFollowNoticeWhenAtRecommend", "(Ljava/lang/String;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    @Override // X.InterfaceC1021880cad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0(boolean r15) {
        /*
            r14 = this;
            X.1D6v r0 = r14.LJJLIIIJJI()
            if (r0 == 0) goto L10
            X.1D6v r0 = r14.LJJLIIIJJI()
            if (r0 == 0) goto Lf
            r0.A0(r15)
        Lf:
            return
        L10:
            X.1Ilx r0 = X.C2397141Ilx.LIZIZ
            X.159b r4 = r0.LJJIII()
            boolean r0 = r14.LJJJJI()
            if (r0 != 0) goto L25
            java.lang.String r2 = "setShowFollowDot called when follow not visible"
            r1 = 5
            java.lang.String r0 = "FollowHomeTab"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            return
        L25:
            r7 = 0
            if (r15 == 0) goto L58
            int r0 = r4.LJIIJJI()
            r3 = 1
            if (r0 != r3) goto L58
            X.C2208721BPv.LJI()
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r5 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r5 == 0) goto L49
            X.1BNM r0 = r14.a
            java.lang.String r6 = r0.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r9 = ""
            r8 = r6
            r10 = r7
            r11 = r7
            r12 = r7
            r13 = r7
            r5.showRedPoint(r6, r7, r8, r9, r10, r11, r12, r13)
        L49:
            java.lang.String r0 = "yellow_dot"
            LJJLIIJ(r14, r0)
        L4e:
            com.ss.android.ugc.aweme.dot.FollowNoticeType r0 = com.ss.android.ugc.aweme.dot.FollowNoticeType.DOT
            int r0 = r0.getGroup()
            r4.LJJIII(r0, r15, r3, r7)
            return
        L58:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r2 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            r3 = 0
            if (r2 == 0) goto L4e
            X.1BNM r0 = r14.a
            java.lang.String r1 = r0.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.hideRedPointOrBadge(r1, r0, r3)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.tab.FollowHomeTab.A0(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        FragmentActivity fragmentActivityLJJIJLIJ;
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C2179011A9o.LIZ[predictScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (C202377140m.LJIIZILJ && (fragmentActivityLJJIJLIJ = LJJIJLIJ()) != null) {
                                C2397141Ilx.LIZIZ.LJJJ(fragmentActivityLJJIJLIJ);
                            }
                            LJJLJ();
                            return;
                        }
                        return;
                    }
                    LJJJJLL(1.0f);
                    return;
                }
                LJJJJZI();
                return;
            }
            LJJJZ();
            return;
        }
        LJJJLZIJ();
    }

    public final boolean LJJLIIIJLJLI(int i) {
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
            return C142P.LIZ.LJJIIZI(i);
        }
        if (i == FollowNoticeType.LIVE.getGroup()) {
            AbstractC21647719h2 abstractC21647719h2 = this.g;
            Intrinsics.checkNotNull(abstractC21647719h2);
            return abstractC21647719h2.Wl1();
        }
        if (i == FollowNoticeType.DOT.getGroup()) {
            AbstractC21647719h2 abstractC21647719h22 = this.g;
            Intrinsics.checkNotNull(abstractC21647719h22);
            return abstractC21647719h22.Vl1();
        }
        if (i == FollowNoticeType.DOT_COUNT.getGroup()) {
            AbstractC21647719h2 abstractC21647719h23 = this.g;
            Intrinsics.checkNotNull(abstractC21647719h23);
            return abstractC21647719h23.Ul1();
        }
        if (i == FollowNoticeType.OFTEN_WATCH.getGroup()) {
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            return C1021840caZ.LIZ.b9();
        }
        return false;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        C2209671BTm viewModel;
        FragmentActivity fragmentActivityLJJIJLIJ;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1021860cab.class, this, (LifecycleOwner) obj);
        EventBusWrapper.register(this);
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.LLLIZZ();
                return;
            }
            return;
        }
        LJJIL().post(new Runnable() { // from class: X.0cbO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC205148159b interfaceC205148159bLJJIII = C2397141Ilx.LIZIZ.LJJIII();
                FragmentActivity fragmentActivityLJIILIIL = this.a.b.LJIILIIL();
                Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
                interfaceC205148159bLJJIII.LJIJJLI(fragmentActivityLJIILIIL, new AObjectS161S0100000_23(this.a, 85));
            }
        });
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (fragmentActivityLJJIJLIJ = LJJIJLIJ()) != null) {
            topTabAbility.getViewModel().c.observe(fragmentActivityLJJIJLIJ, new C853003Ev(new ALambdaS904S0100000_20(topTabAbility, 168)));
        }
        C2210121BVf.LIZ(MultiTabBubble.FOLLOW, new InterfaceC2210461BWn() { // from class: X.1BWU
            @Override // X.InterfaceC2210461BWn
            public final void LIZIZ() {
                LIZ();
            }

            @Override // X.InterfaceC2210461BWn
            public final void LIZ() {
                InterfaceC2265571DfE bubbleManager;
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null && (bubbleManager = topTabAbility2.getBubbleManager()) != null) {
                    bubbleManager.LIZ();
                }
            }
        });
        FragmentActivity fragmentActivityLJJIJLIJ2 = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ2 != null) {
            C782040UfH.LIZ(fragmentActivityLJJIJLIJ2);
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null && (viewModel = topTabAbility2.getViewModel()) != null) {
                AObjectS96S0200000_46 observer = this.h;
                Intrinsics.checkNotNullParameter(observer, "observer");
                viewModel.g.observe(fragmentActivityLJJIJLIJ2, observer);
            }
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJJIJLIJ2);
            this.g = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.Bl1(fragmentActivityLJJIJLIJ2, new AObjectS158S0100000_20(fragmentActivityLJJIJLIJ2, 35));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, X.0cb6] */
    @Override // X.InterfaceC1021880cad
    public final void B0(final C20267914Cc modelWrapper) {
        UrlStruct urlStruct;
        Integer numValueOf;
        UrlStruct urlStruct2;
        Function1<C1D7J, Unit> function1;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI != null) {
                interfaceC2254741D6vLJJLIIIJJI.B0(modelWrapper);
                return;
            }
            return;
        }
        if (!LJJJJI()) {
            CrashlyticsWrapper.log(5, "FollowHomeTab", "setShowFollowTabNotice called when follow not visible");
            Function1<C1D7J, Unit> function12 = modelWrapper.LIZLLL;
            if (function12 != null) {
                function12.invoke(new C1D7J(0, 0, "follow not visible", false, 10));
                return;
            }
            return;
        }
        C20267814Cb c20267814Cb = modelWrapper.LIZ;
        if (c20267814Cb == null) {
            CrashlyticsWrapper.log(5, "FollowHomeTab", "setShowFollowTabNotice, dotModel == null");
            Function1<C1D7J, Unit> function13 = modelWrapper.LIZLLL;
            if (function13 != null) {
                function13.invoke(new C1D7J(0, 0, "invalid data", false, 10));
                return;
            }
            return;
        }
        C1D7I c1d7i = c20267814Cb.LIZIZ;
        Integer numValueOf2 = null;
        UrlStruct urlStruct3 = null;
        c1022200cb9 = 0;
        c1022200cb9 = 0;
        T c1022200cb9 = 0;
        if (c1d7i != null && c1d7i.LIZIZ() != null) {
            this.e = c20267814Cb;
        }
        boolean z = c20267814Cb.LIZ;
        if (z && LJJLIIIJ().LJIIJJI() == 1) {
            C2208721BPv.LJI();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null) {
                Function1<C1D7J, Unit> function14 = modelWrapper.LIZLLL;
                if (function14 != null) {
                    function14.invoke(new C1D7J(0, 0, "setShowFollowTabNotice, invalid ability", false, 10));
                    return;
                }
                return;
            }
            C1D7O c1d7o = modelWrapper.LIZIZ;
            String str5 = "";
            if (c1d7o instanceof C1D7N) {
                String str6 = this.a.LJ;
                Intrinsics.checkNotNull(str6);
                C20267814Cb c20267814Cb2 = modelWrapper.LIZ;
                if (c20267814Cb2 != null && (str4 = c20267814Cb2.LJIIIZ) != null) {
                    str5 = str4;
                }
                topTabAbility.showRedPoint(str6, null, str6, str5, new ALambdaS520S0200000_48(this, modelWrapper, 31), null, null, null);
                return;
            }
            if (c1d7o instanceof C1D7M) {
                C1D7M c1d7m = (C1D7M) c1d7o;
                this.d = c1d7m.LIZIZ;
                String str7 = this.a.LJ;
                Intrinsics.checkNotNull(str7);
                Integer numValueOf3 = Integer.valueOf(c1d7m.LIZIZ);
                C20267814Cb c20267814Cb3 = modelWrapper.LIZ;
                if (c20267814Cb3 != null && (str3 = c20267814Cb3.LJIIIZ) != null) {
                    str5 = str3;
                }
                topTabAbility.showRedPoint(str7, numValueOf3, str7, str5, new ALambdaS520S0200000_48(this, modelWrapper, 32), null, null, null);
                return;
            }
            if (c1d7o instanceof C1D7K) {
                String str8 = this.a.LJ;
                Intrinsics.checkNotNull(str8);
                String str9 = ((C1D7K) c1d7o).LIZIZ;
                C20267814Cb c20267814Cb4 = modelWrapper.LIZ;
                if (c20267814Cb4 != null && (str2 = c20267814Cb4.LJIIIZ) != null) {
                    str5 = str2;
                }
                topTabAbility.showBadgeText(str8, str9, str8, str5, new ALambdaS520S0200000_48(this, modelWrapper, 33), null, null, null);
                return;
            }
            if (c1d7o instanceof C1D7L) {
                C2236501CYr c2236501CYr = ((C1D7L) c1d7o).LIZIZ;
                String str10 = this.a.LJ;
                if (str10 == null) {
                    return;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (c2236501CYr.LIZ() == 2) {
                    List<UrlStruct> listLIZIZ = c2236501CYr.LIZIZ();
                    if (listLIZIZ != null) {
                        urlStruct3 = listLIZIZ.get(0);
                    }
                    C1920010zxE c1920010zxE = new C1920010zxE(urlStruct3, 6);
                    String strLIZJ = c2236501CYr.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    objectRef.element = new C1022170cb6(str10, 5, c1920010zxE, strLIZJ);
                } else if (c2236501CYr.LIZ() == 1) {
                    List<UrlStruct> listLIZIZ2 = c2236501CYr.LIZIZ();
                    if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                        List<UrlStruct> listLIZIZ3 = c2236501CYr.LIZIZ();
                        if (listLIZIZ3 != null) {
                            urlStruct = (UrlStruct) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ3, 0);
                        } else {
                            urlStruct = null;
                        }
                        String strLIZJ2 = c2236501CYr.LIZJ();
                        if (strLIZJ2 == null) {
                            strLIZJ2 = "";
                        }
                        List<UrlStruct> listLIZIZ4 = c2236501CYr.LIZIZ();
                        if (listLIZIZ4 != null && listLIZIZ4.size() == 1) {
                            String str11 = this.a.LJ;
                            Intrinsics.checkNotNull(str11);
                            c1022200cb9 = new C1022210cbA(str11, 0, urlStruct, strLIZJ2, 26);
                        } else {
                            List<UrlStruct> listLIZIZ5 = c2236501CYr.LIZIZ();
                            if (listLIZIZ5 != null) {
                                numValueOf = Integer.valueOf(listLIZIZ5.size());
                            } else {
                                numValueOf = null;
                            }
                            Intrinsics.checkNotNull(numValueOf);
                            if (numValueOf.intValue() >= 2) {
                                List<UrlStruct> listLIZIZ6 = c2236501CYr.LIZIZ();
                                if (listLIZIZ6 != null) {
                                    urlStruct2 = (UrlStruct) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ6, 1);
                                } else {
                                    urlStruct2 = null;
                                }
                                String str12 = this.a.LJ;
                                Intrinsics.checkNotNull(str12);
                                c1022200cb9 = new C1022200cb9(str12, new C1920010zxE(urlStruct, 6), new C1920010zxE(urlStruct2, 6), strLIZJ2);
                            }
                        }
                    }
                    objectRef.element = c1022200cb9;
                }
                AbstractC1022410cbU abstractC1022410cbU = (AbstractC1022410cbU) objectRef.element;
                if (abstractC1022410cbU != null) {
                    C20267814Cb c20267814Cb5 = modelWrapper.LIZ;
                    if (c20267814Cb5 != null && (str = c20267814Cb5.LJIIIZ) != null) {
                        str5 = str;
                    }
                    abstractC1022410cbU.LIZIZ = str5;
                }
                AbstractC1022410cbU abstractC1022410cbU2 = (AbstractC1022410cbU) objectRef.element;
                if (abstractC1022410cbU2 != null) {
                    abstractC1022410cbU2.LIZLLL = false;
                }
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (objectRef.element != 0 && mPFHomeTabBubbleAbility != null) {
                    if (!mPFHomeTabBubbleAbility.canShow() && (function1 = modelWrapper.LIZLLL) != null) {
                        function1.invoke(new C1D7J(0, 0, "show bubble fail: other is showing", false, 10));
                    }
                    mPFHomeTabBubbleAbility.Cb0((AbstractC1022410cbU) objectRef.element, new InterfaceC1005100c9Z() { // from class: X.1D7G
                        public long LIZ;
                        public boolean LIZIZ;
                        public boolean LIZJ;

                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showBubble: onClick(), notice name = ");
                            sb.append(modelWrapper.LIZJ);
                            CrashlyticsWrapper.log("FollowHomeTab", StringBuilderCache.release(sb));
                            this.LIZIZ = true;
                            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                            C1021840caZ.LIZ.jj();
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                            Function1<C1D7J, Unit> function15;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showBubble: onDismiss(), notice name = ");
                            sb.append(modelWrapper.LIZJ);
                            CrashlyticsWrapper.log("FollowHomeTab", StringBuilderCache.release(sb));
                            if (System.currentTimeMillis() - this.LIZ < 5000 && !this.LIZIZ) {
                                this.LIZJ = true;
                                Function1<C1D7J, Unit> function16 = modelWrapper.LIZLLL;
                                if (function16 != null) {
                                    function16.invoke(new C1D7J(0, 3, "show bubble dismiss because of user", false, 2));
                                    return;
                                }
                                return;
                            }
                            if (this.LIZIZ || this.LIZJ || (function15 = modelWrapper.LIZLLL) == null) {
                                return;
                            }
                            function15.invoke(new C1D7J(0, 2, "show bubble dismiss because of time", false, 2));
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            AbstractC1022410cbU abstractC1022410cbU3;
                            ITopTabAbility topTabAbility2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showBubble: onShow(), notice name = ");
                            sb.append(modelWrapper.LIZJ);
                            CrashlyticsWrapper.log("FollowHomeTab", StringBuilderCache.release(sb));
                            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                            if (C1021840caZ.LIZ.Fd() && (topTabAbility2 = EzHomePage.getTopTabAbility()) != null) {
                                String str13 = this.a.LJ;
                                Intrinsics.checkNotNull(str13);
                                topTabAbility2.hideRedPointOrBadge(str13, 0, false);
                            }
                            this.LIZ = System.currentTimeMillis();
                            this.LJJLIIIJ().LJJIIZ(modelWrapper);
                            this.LJJLIIIJ().LJJ(false);
                            String str14 = C142P.LJIIZILJ;
                            if (StringExtKt.isNotNullOrEmpty(str14) && str14 != null && (abstractC1022410cbU3 = objectRef.element) != null) {
                                abstractC1022410cbU3.LJIIL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bubble_anchor_id", str14));
                            }
                            Function1<C1D7J, Unit> function15 = modelWrapper.LIZLLL;
                            if (function15 != null) {
                                function15.invoke(new C1D7J(0, 0, null, true, 14));
                            }
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Integer numValueOf4;
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                            InterfaceC205148159b interfaceC205148159bLJJLIIIJ = this.LJJLIIIJ();
                            C20267814Cb c20267814Cb6 = modelWrapper.LIZ;
                            if (c20267814Cb6 != null) {
                                numValueOf4 = Integer.valueOf(c20267814Cb6.LIZJ);
                            } else {
                                numValueOf4 = null;
                            }
                            interfaceC205148159bLJJLIIIJ.LJJIII(C0G0D.LJI(numValueOf4), true, false, null);
                            Function1<C1D7J, Unit> function15 = modelWrapper.LIZLLL;
                            if (function15 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("show bubble fail: ");
                                sb.append(failMessage);
                                function15.invoke(new C1D7J(0, 0, StringBuilderCache.release(sb), false, 10));
                            }
                        }
                    });
                    return;
                }
                Function1<C1D7J, Unit> function15 = modelWrapper.LIZLLL;
                if (function15 == null) {
                    return;
                }
                function15.invoke(new C1D7J(0, 0, "show bubble fail: invalid data", false, 10));
                return;
            }
            CrashlyticsWrapper.log("FollowHomeTab", "setShowFollowTabNotice, uiData invalid");
            Function1<C1D7J, Unit> function16 = modelWrapper.LIZLLL;
            if (function16 == null) {
                return;
            }
            function16.invoke(new C1D7J(0, 0, "setShowFollowTabNotice, invalid uiData", false, 10));
            return;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            String str13 = this.a.LJ;
            Intrinsics.checkNotNull(str13);
            topTabAbility2.hideRedPointOrBadge(str13, 0, false);
        }
        C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility2 != null) {
            String str14 = this.a.LJ;
            Intrinsics.checkNotNull(str14);
            mPFHomeTabBubbleAbility2.Bh1(str14);
        }
        InterfaceC205148159b interfaceC205148159bLJJLIIIJ = LJJLIIIJ();
        C20267814Cb c20267814Cb6 = modelWrapper.LIZ;
        if (c20267814Cb6 != null) {
            numValueOf2 = Integer.valueOf(c20267814Cb6.LIZJ);
        }
        interfaceC205148159bLJJLIIIJ.LJJIII(C0G0D.LJI(numValueOf2), z, false, modelWrapper.LIZ);
        Function1<C1D7J, Unit> function17 = modelWrapper.LIZLLL;
        if (function17 == null) {
            return;
        }
        function17.invoke(new C1D7J(0, 0, null, false, 14));
    }

    public static void LJJLIIJ(FollowHomeTab followHomeTab, String str) {
        followHomeTab.getClass();
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
            C2208721BPv.LJFF(0, "homepage_hot", str, 0, true, null, null);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_follow", (Map<String, String>) params, "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1FJM
    public final String LJJIJIIJIL(int i, String str) {
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return "有未读消息";
        }
        if (i == 2) {
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 26377);
                sb.append(str);
                sb.append("条未读消息");
                return StringBuilderCache.release(sb);
            }
        } else if (i == 3 && str != null && str.length() != 0) {
            if (Intrinsics.areEqual("直播", str)) {
                return "关注的作者正在直播";
            }
            if (Intrinsics.areEqual("常看", str)) {
                return "常看的作者有新动态";
            }
        }
        return null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        String str;
        String str2;
        String strLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        TypeIntrinsics.asMutableMap(params);
        if (Intrinsics.areEqual(enterType, "switch_top_tab") && (strLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null) {
            params.put("notice_type", strLJJLIIIJILLIZJL);
        }
        if (C20191713sm.LIZJ()) {
            String strLJJLIIIJILLIZJL2 = LJJLIIIJILLIZJL();
            if (strLJJLIIIJILLIZJL2 != null) {
                params.put("notice_type", strLJJLIIIJILLIZJL2);
            }
            params.put("enter_from", "homepage_hot");
            params.put("enter_method", MobEventParamsKey.EnterMethod.getValue());
            C19518411Hv c19518411Hv = C20191713sm.LIZLLL;
            String str3 = "";
            if (c19518411Hv == null || (str = c19518411Hv.LIZIZ) == null) {
                str = "";
            }
            params.put("group_id", str);
            C19518411Hv c19518411Hv2 = C20191713sm.LIZLLL;
            if (c19518411Hv2 != null && (str2 = c19518411Hv2.LIZJ) != null) {
                str3 = str2;
            }
            params.put("author_id", str3);
        }
        params.put("is_enter_by_dot_bubble", String.valueOf(LJJLIIIJ().LJJII()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_follow", (Map<String, String>) params, "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "com.ss.android.ugc.aweme.follow.tab.FollowHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public final void LJJLIIIJL(int i, C20267914Cc c20267914Cc) {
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
            LJJLIIJ(this, c20267914Cc.LIZJ);
        } else if (i2 == 1) {
            LJJLIIJ(this, "yellow_dot");
        }
        LJJLIIIJ().LJJIIJ(c20267914Cc.LIZ);
        InterfaceC205148159b interfaceC205148159bLJJLIIIJ = LJJLIIIJ();
        C20267814Cb c20267814Cb = c20267914Cc.LIZ;
        if (c20267814Cb != null) {
            numValueOf = Integer.valueOf(c20267814Cb.LIZJ);
        } else {
            numValueOf = null;
        }
        interfaceC205148159bLJJLIIIJ.LJJIII(C0G0D.LJI(numValueOf), true, c1d7j.LIZ, c20267914Cc.LIZ);
        if (c1d7j.LIZ) {
            LJJLIIIJ().LJJ(false);
        }
        Function1<C1D7J, Unit> function1 = c20267914Cc.LIZLLL;
        if (function1 != null) {
            function1.invoke(c1d7j);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        LifecycleOwner lifecycleOwner;
        int followStatus;
        Aweme currentItem;
        User author;
        Map<String, String> mapLJLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (LJJLIIIJJI() != null) {
            InterfaceC2254741D6v interfaceC2254741D6vLJJLIIIJJI = LJJLIIIJJI();
            if (interfaceC2254741D6vLJJLIIIJJI == null || (mapLJLL = interfaceC2254741D6vLJJLIIIJJI.LJLL(event, publicMobParams)) == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return mapLJLL;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MainPageMobEvent mainPageMobEvent = MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB;
        if (event == mainPageMobEvent && Intrinsics.areEqual(publicMobParams.LIZ, "homepage_hot") && (lifecycleOwner = (LifecycleOwner) this.a.LIZIZ) != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1665400tKZ.class, lifecycleOwner);
            if (interfaceC1682730tmW != null && (currentItem = interfaceC1682730tmW.getCurrentItem()) != null && (author = currentItem.getAuthor()) != null) {
                followStatus = author.getFollowStatus();
            } else {
                followStatus = -1;
            }
            linkedHashMap.put("relation_tag", String.valueOf(followStatus));
        }
        linkedHashMap.put("is_enter_by_dot_bubble", String.valueOf(LJJLIIIJ().LJJII()));
        if (event == mainPageMobEvent) {
            String strLJJIJ = LJJLIIIJ().LJJIJ();
            if (StringExtKt.isNotNullOrEmpty(strLJJIJ) && strLJJIJ != null) {
                linkedHashMap.put("bubble_anchor_id", strLJJIJ);
            }
        }
        linkedHashMap.putAll(LegouBizServiceDefault.LJJIJLIJ().getExtraMobParams("homepage_follow", event, publicMobParams));
        return linkedHashMap;
    }
}
