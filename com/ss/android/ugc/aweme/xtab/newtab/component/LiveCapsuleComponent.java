package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C0APH;
import X.C0FYT;
import X.C1318504z6;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1690660tzJ;
import X.C291890BPk;
import X.C374220Ef3;
import X.C904480ZTn;
import X.C915890Zpg;
import X.C930450aDA;
import X.C932210aG0;
import X.C932240aG3;
import X.C932530aGW;
import X.C932580aGb;
import X.C932590aGc;
import X.C932610aGe;
import X.C932630aGg;
import X.C932640aGh;
import X.C932670aGk;
import X.C932680aGl;
import X.C932740aGr;
import X.C932770aGu;
import X.C932890aH6;
import X.C932900aH7;
import X.C932910aH8;
import X.C932920aH9;
import X.C932930aHA;
import X.C933100aHR;
import X.C933160aHX;
import X.C933360aHr;
import X.C933390aHu;
import X.C933400aHv;
import X.C933440aHz;
import X.C933550aIA;
import X.C945080aal;
import X.InterfaceC931920aFX;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPenetrationImproveExp;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import com.ss.android.ugc.aweme.xtab.newtab.helper.RevisitManualOpenEventController;
import com.ss.android.ugc.aweme.xtab.newtab.response.FeedUpInsertLocation;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelTouchEventFrameLayout;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.FeedUpShowScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LazyLoadRevisitType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveCapsuleComponent extends AbstractC933230aHe {
    public static final int Q = C915890Zpg.LIZIZ(12);
    public C291890BPk A;
    public DmtTextView B;
    public boolean C;
    public boolean D;
    public LinearLayout E;
    public DuxTextView F;
    public DuxImageView G;
    public FrameLayout H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final String f13744J;
    public final int K;
    public final int L;
    public final int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final CompositeDisposable f13745O;
    public final Lazy P;
    public final String c;
    public ViewGroup d;
    public ViewGroup e;
    public ViewGroup f;
    public ViewGroup g;
    public LiveChannelTouchEventFrameLayout h;
    public ViewGroup i;
    public LinearLayout j;
    public final int[] k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public View f13746m;
    public int n;
    public final C932680aGl o;
    public final C932610aGe p;
    public final boolean q;
    public final C932240aG3 r;
    public final C932670aGk s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13747t;
    public final int u;
    public final int v;
    public Disposable w;
    public Disposable x;
    public long y;
    public C932580aGb z;

    public final boolean LJIL() {
        String str = LiveChannelLogger.LIZLLL;
        if (!Intrinsics.areEqual(str, "click") && !Intrinsics.areEqual(str, "slide")) {
            C932530aGW.LJ(this.c, "跟随引导进入，必须展开");
            return true;
        }
        return false;
    }

    public final void LJJIJIL() {
        FeedUpShowScene value;
        C291890BPk c291890BPk;
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.w) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == FeedUpShowScene.FULL_FEED_TOP_BAR && (c291890BPk = this.A) != null) {
            c291890BPk.LIZIZ();
        }
        LJIJI();
    }

    public final boolean LJJJJ() {
        List<Integer> listLJIIJJI = LiveChannelFrequencyControlSetting.LIZ().LJIIJJI();
        if (listLJIIJJI != null && listLJIIJJI.contains(Integer.valueOf(this.n))) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        C932530aGW.LIZIZ(this.c, "destroy capsule component");
        C932210aG0.LJ(false);
        RevisitManualOpenEventController revisitManualOpenEventController = (RevisitManualOpenEventController) this.P.getValue();
        if (revisitManualOpenEventController != null) {
            revisitManualOpenEventController.LIZIZ();
        }
        this.f13745O.clear();
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        this.I = false;
        if (!this.C) {
            LJJJ();
        }
        LJJIJIL();
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        this.I = true;
        this.C = false;
        LJJIIZ();
    }

    public final void LJJIIZ() {
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        Disposable disposable = this.w;
        FeedUpShowScene value = null;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            c933440aHzLIZJ.wM(C933100aHR.LIZ);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.w) != null) {
            value = mutableLiveData.getValue();
        }
        if (value != FeedUpShowScene.NONE) {
            Disposable disposable2 = this.x;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C291890BPk c291890BPk = this.A;
            if (c291890BPk != null) {
                c291890BPk.LIZJ();
            }
        }
    }

    public final void LJJJ() {
        MutableLiveData<Long> mutableLiveData;
        Long lValueOf;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.x) != null) {
            Long value = mutableLiveData.getValue();
            if (value != null) {
                lValueOf = Long.valueOf(value.longValue() + 1);
            } else {
                lValueOf = null;
            }
            mutableLiveData.setValue(lValueOf);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onCreate() {
        Observable observableSkip;
        Disposable disposableSubscribe;
        LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
        Observable observableLIZIZ = LiveTabRevisitLoadStrategyManager.LIZIZ();
        if (observableLIZIZ != null && (observableSkip = observableLIZIZ.skip(1L)) != null && (disposableSubscribe = observableSkip.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 702), 249), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, liveTabRevisitLoadStrategyManager, 126), 249))) != null) {
            this.f13745O.add(disposableSubscribe);
        }
    }

    public final void LJIJ() {
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        FeedUpShowScene value;
        MutableLiveData<FeedUpShowScene> mutableLiveData2;
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            c933440aHzLIZJ.wM(C933100aHR.LIZ);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.w) != null && (value = mutableLiveData.getValue()) != null) {
            int i = C932590aGc.LIZJ[value.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    LJIJJ();
                    return;
                }
                return;
            }
            DmtTextView dmtTextView = this.B;
            if (dmtTextView != null) {
                dmtTextView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151e2));
            }
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, this.A);
            }
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 != null) {
                int i2 = this.K;
                linearLayout2.setPadding(i2, 0, i2, 0);
            }
            this.z = null;
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 == null || (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.w) == null) {
                return;
            }
            mutableLiveData2.setValue(FeedUpShowScene.NONE);
        }
    }

    public final void LJIJI() {
        FeedUpShowScene value;
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.w) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == FeedUpShowScene.NONE) {
            C932530aGW.LJ(this.c, "feedup not show, return");
            return;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedUpRevisitAnimDuration: ");
        sb.append(this.v);
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just("").delay(this.v, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.x = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 695), 249));
    }

    public final void LJIJJ() {
        FeedUpShowScene value;
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        MutableLiveData<FeedUpShowScene> mutableLiveData2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.w) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        if (value != FeedUpShowScene.FULL_FEED_TOP_BAR) {
            return;
        }
        C291890BPk c291890BPk = this.A;
        if (c291890BPk != null) {
            c291890BPk.LIZJ();
        }
        DuxTextView duxTextView = this.F;
        if (duxTextView != null) {
            duxTextView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151e3));
        }
        FrameLayout frameLayout = this.H;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.A);
        }
        UIUtils.setViewVisibility(this.G, 0);
        this.z = null;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.w) != null) {
            mutableLiveData.setValue(FeedUpShowScene.NONE);
        }
    }

    public final boolean LJIJJLI() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        if (!this.q) {
            C932530aGW.LIZIZ(this.c, "未命中实验，不展示复访开播");
            return false;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.v) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                C932530aGW.LIZIZ(this.c, "引导展开手势正在展示，不展示复访开播");
                return false;
            }
            if (this.I) {
                C932530aGW.LIZIZ(this.c, "页面不可见，不展示复访开播");
                return false;
            }
            if (!this.p.LIZJ(this.f13744J)) {
                C932530aGW.LIZIZ(this.c, "未满足频控，不展示复访开播");
                return false;
            }
            return true;
        }
        C932530aGW.LIZIZ(this.c, "复访区未折叠，不展示复访开播");
        return false;
    }

    public final float LJJI() {
        int iIntValue;
        int height;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                return 0.0f;
            }
            height = viewGroup.getHeight() + IMExtKt.LJFF(viewGroup) + Q;
        } else {
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            height = (viewGroup2.getHeight() + IMExtKt.LJFF(viewGroup2)) - (ScreenUtils.getStatusBarHeight() - Q);
        }
        return height;
    }

    public final boolean LJJIFFI() {
        if (LJIL()) {
            return true;
        }
        if (this.s.LIZLLL()) {
            boolean zLJJJJ = LJJJJ();
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("是否展开天窗完全依赖模型，模型结果为");
            sb.append(zLJJJJ);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            return zLJJJJ;
        }
        if (this.o.LIZJ(this.f13744J)) {
            this.o.LIZIZ(this.f13744J, new C932640aGh(-1, SystemClock.elapsedRealtime(), -1L, 0));
            C932530aGW.LJ(this.c, "24h内首次进入，展开复访区");
            return true;
        }
        if (LJJJJ()) {
            C932530aGW.LJ(this.c, "满足看播活跃度，展开复访区");
            return true;
        }
        C932530aGW.LJ(this.c, "不满足展开复访区条件");
        return false;
    }

    public final boolean LJJII() {
        if (LJIL()) {
            return true;
        }
        if (this.s.LIZLLL()) {
            boolean zLJJJJ = LJJJJ();
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("是否展开天窗完全依赖模型，模型结果为");
            sb.append(zLJJJJ);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            return zLJJJJ;
        }
        if (((C932630aGg) this.f13747t.getValue()).LIZJ(this.f13744J)) {
            C932530aGW.LJ(this.c, "满足频控，必须展开");
            return true;
        }
        C932530aGW.LJ(this.c, "不满足展开策略");
        return false;
    }

    public final void LJJIL() {
        Disposable disposable = this.l;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(16L, 16L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.l = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 700), 249), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 701), 249));
    }

    public final void LJJIIZI() {
        FeedUpShowScene value;
        float translationY;
        GuideType value2;
        MutableLiveData<GuideType> mutableLiveData;
        MutableLiveData<GuideType> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        List<FeedItem> listLIZLLL;
        C933440aHz c933440aHzLIZJ;
        int iLJFF;
        FeedUpInsertLocation feedUpInsertLocationLIZ;
        List<FeedItem> listLIZLLL2;
        C933440aHz c933440aHzLIZJ2;
        C932580aGb c932580aGb;
        List<FeedItem> listLIZLLL3;
        String strLIZIZ;
        C933440aHz c933440aHzLIZJ3;
        MutableLiveData<FeedUpShowScene> mutableLiveData4;
        C904480ZTn<Boolean> c904480ZTn;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (c904480ZTn = liveTabFeedCommonViewModelLIZLLL.d) != null) {
            c904480ZTn.setValue(Boolean.TRUE);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL2.w) != null) {
            value = mutableLiveData4.getValue();
        } else {
            value = null;
        }
        if (value != FeedUpShowScene.NONE) {
            if (this.r.LIZ()) {
                C932580aGb c932580aGb2 = this.z;
                if (c932580aGb2 != null && (feedUpInsertLocationLIZ = c932580aGb2.LIZ()) != null) {
                    int i = C932590aGc.LIZ[feedUpInsertLocationLIZ.ordinal()];
                    if (i != 1) {
                        if (i == 2 && (c932580aGb = this.z) != null && (listLIZLLL3 = c932580aGb.LIZLLL()) != null && (!listLIZLLL3.isEmpty()) && (strLIZIZ = c932580aGb.LIZIZ()) != null && strLIZIZ.length() > 0 && (c933440aHzLIZJ3 = LIZJ()) != null) {
                            List<FeedItem> listLIZLLL4 = c932580aGb.LIZLLL();
                            if (listLIZLLL4 == null) {
                                listLIZLLL4 = new ArrayList<>();
                            }
                            c933440aHzLIZJ3.wM(new C933400aHv(listLIZLLL4, c932580aGb.LIZIZ(), c932580aGb.LIZJ()));
                        }
                    } else {
                        C932580aGb c932580aGb3 = this.z;
                        if (c932580aGb3 != null && (listLIZLLL2 = c932580aGb3.LIZLLL()) != null && (c933440aHzLIZJ2 = LIZJ()) != null) {
                            c933440aHzLIZJ2.wM(new C933390aHu(listLIZLLL2, 0));
                        }
                    }
                }
            } else {
                C932580aGb c932580aGb4 = this.z;
                if (c932580aGb4 != null && (listLIZLLL = c932580aGb4.LIZLLL()) != null && (c933440aHzLIZJ = LIZJ()) != null) {
                    c933440aHzLIZJ.wM(new C933390aHu(listLIZLLL, 0));
                }
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            GuideType guideType = GuideType.REVISIT_UNFOLD;
            C932580aGb c932580aGb5 = this.z;
            if (c932580aGb5 != null) {
                iLJFF = c932580aGb5.LJFF();
            } else {
                iLJFF = -1;
            }
            LiveChannelLogger.LJ(guideType, iLJFF);
            LJIJ();
        } else {
            LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.h;
            if (liveChannelTouchEventFrameLayout != null) {
                translationY = liveChannelTouchEventFrameLayout.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            LJJJI(translationY, LJJI(), true);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL3.s) != null) {
            mutableLiveData3.setValue(Boolean.TRUE);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL4.y) != null) {
            value2 = mutableLiveData2.getValue();
        } else {
            value2 = null;
        }
        GuideType guideType2 = GuideType.DISCOVER_UNFOLD;
        if (value2 == guideType2) {
            LiveChannelLogger liveChannelLogger2 = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJ(guideType2, -1);
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL5 = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL5 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL5.y) != null) {
                mutableLiveData.setValue(null);
            }
        }
        C933440aHz c933440aHzLIZJ4 = LIZJ();
        if (c933440aHzLIZJ4 != null) {
            c933440aHzLIZJ4.withState(new ALambdaS92S0110000_22(this, false, 9));
        }
    }

    public static boolean LJJIII(C932900aH7 c932900aH7) {
        List<C0APH> list;
        List<C0APH> list2;
        if (c932900aH7 != null && (list = c932900aH7.LIZ) != null && !list.isEmpty() && (c932900aH7 == null || (list2 = c932900aH7.LIZ) == null || list2.size() != 1)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4)) {
            this.I = true;
            this.C = false;
            LJJIIZ();
        }
        C932210aG0.LJ(false);
    }

    public final void LJJ(boolean z) {
        float translationY;
        LJJJIL(false);
        if (z) {
            LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.h;
            if (liveChannelTouchEventFrameLayout != null) {
                translationY = liveChannelTouchEventFrameLayout.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            LJJIZ(translationY, 0.0f);
            return;
        }
        LJJIJL(0.0f);
    }

    public final void LJJIJLIJ(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.i;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                this.I = false;
                this.b.post(new Runnable() { // from class: X.0aGX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
                        MutableLiveData<Boolean> mutableLiveData;
                        LiveCapsuleComponent liveCapsuleComponent = this.a;
                        if (liveCapsuleComponent.q && !liveCapsuleComponent.C) {
                            if (liveCapsuleComponent.s.LIZLLL()) {
                                liveCapsuleComponent.LJJIJ(new ALambdaS853S0100000_22(liveCapsuleComponent, 807));
                                return;
                            }
                            float translationY = 0.0f;
                            if (liveCapsuleComponent.LJIL() && (liveTabFeedCommonViewModelLIZLLL = liveCapsuleComponent.LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = liveCapsuleComponent.h;
                                if (liveChannelTouchEventFrameLayout != null) {
                                    translationY = liveChannelTouchEventFrameLayout.getTranslationY();
                                }
                                liveCapsuleComponent.LJJJI(translationY, liveCapsuleComponent.LJJI(), true);
                                return;
                            }
                            if (liveCapsuleComponent.r.LIZ()) {
                                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = liveCapsuleComponent.LIZLLL();
                                if (liveTabFeedCommonViewModelLIZLLL2 == null) {
                                    return;
                                }
                                if (Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.e.getValue(), Boolean.TRUE) && Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.r.getValue(), Boolean.FALSE) && liveCapsuleComponent.LJJII()) {
                                    LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = liveCapsuleComponent.h;
                                    if (liveChannelTouchEventFrameLayout2 != null) {
                                        translationY = liveChannelTouchEventFrameLayout2.getTranslationY();
                                    }
                                    liveCapsuleComponent.LJJJI(translationY, liveCapsuleComponent.LJJI(), true);
                                    return;
                                }
                                Boolean value = liveTabFeedCommonViewModelLIZLLL2.e.getValue();
                                Boolean bool = Boolean.FALSE;
                                if (!Intrinsics.areEqual(value, bool) || !Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.s.getValue(), bool) || liveCapsuleComponent.LJJII()) {
                                    return;
                                }
                                liveCapsuleComponent.LJJ(false);
                                return;
                            }
                            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = liveCapsuleComponent.LIZLLL();
                            if (liveTabFeedCommonViewModelLIZLLL3 == null) {
                                return;
                            }
                            if (Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.e.getValue(), Boolean.TRUE) && Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.r.getValue(), Boolean.FALSE) && liveCapsuleComponent.LJJIFFI()) {
                                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout3 = liveCapsuleComponent.h;
                                if (liveChannelTouchEventFrameLayout3 != null) {
                                    translationY = liveChannelTouchEventFrameLayout3.getTranslationY();
                                }
                                liveCapsuleComponent.LJJJI(translationY, liveCapsuleComponent.LJJI(), true);
                                return;
                            }
                            Boolean value2 = liveTabFeedCommonViewModelLIZLLL3.e.getValue();
                            Boolean bool2 = Boolean.FALSE;
                            if (!Intrinsics.areEqual(value2, bool2) || !Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.s.getValue(), bool2) || liveCapsuleComponent.LJJIFFI()) {
                                return;
                            }
                            liveCapsuleComponent.LJJ(false);
                        }
                    }
                });
                LJJIJIL();
                if (!this.C) {
                    LJJJ();
                }
            }
        }
    }

    public final void LJJIJ(Function0<Unit> function0) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.s.LIZLLL() && (((liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) || LJJII())) {
            function0.invoke();
            C932530aGW.LJ(this.c, "走server模型打开复访区开关逻辑");
        } else {
            LJJ(false);
            C932530aGW.LJ(this.c, "走server模型关闭复访区开关逻辑");
        }
    }

    public final void LJJIJIIJI(boolean z) {
        C932770aGu c932770aGu = LiveTabRevisitLoadStrategyManager.LJ;
        if (c932770aGu.LJ) {
            C933440aHz c933440aHzLIZJ = LIZJ();
            if (c933440aHzLIZJ != null) {
                LazyLoadRevisitType type = LazyLoadRevisitType.REQUEST;
                Intrinsics.checkNotNullParameter(type, "type");
                c933440aHzLIZJ.wM(new C933360aHr(type));
            }
            C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", "释放抑制请求");
            return;
        }
        if (c932770aGu.LJFF) {
            this.b.postDelayed(new Runnable() { // from class: X.0aGd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C933440aHz c933440aHzLIZJ2 = this.a.LIZJ();
                    if (c933440aHzLIZJ2 != null) {
                        LazyLoadRevisitType type2 = LazyLoadRevisitType.DISPATCH_DATA;
                        Intrinsics.checkNotNullParameter(type2, "type");
                        c933440aHzLIZJ2.wM(new C933360aHr(type2));
                    }
                    LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                    C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", "释放抑制数据");
                }
            }, LiveTabRevisitLoadStrategyManager.LIZLLL);
        } else {
            C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", "无抑制项，本次复访区无需懒加载");
        }
    }

    public final void LJJIJL(float f) {
        float translationY;
        MutableLiveData<Boolean> mutableLiveData;
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.h;
        if (liveChannelTouchEventFrameLayout != null) {
            translationY = liveChannelTouchEventFrameLayout.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        if (f != Math.abs(translationY)) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed real translationY: ");
            sb.append(f);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = this.h;
            if (liveChannelTouchEventFrameLayout2 != null) {
                liveChannelTouchEventFrameLayout2.setTranslationY(f);
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.j) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCapsuleComponent(InterfaceC931920aFX liveTabChannelContext) {
        int iLJII;
        String curSecUserId;
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "LiveCapsuleComponent";
        this.k = new int[3];
        this.n = -1;
        this.o = new C932680aGl();
        this.p = new C932610aGe();
        this.q = LiveTabPenetrationImproveExp.LIZ();
        C932240aG3 c932240aG3LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ();
        this.r = c932240aG3LIZ;
        C932670aGk c932670aGkLIZ = LiveChannelFrequencyControlSetting.LIZ();
        this.s = c932670aGkLIZ;
        this.f13747t = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1002));
        this.u = c932670aGkLIZ.LJIIIIZZ();
        if (c932240aG3LIZ.LIZ()) {
            iLJII = c932240aG3LIZ.LIZIZ();
        } else {
            iLJII = c932670aGkLIZ.LJII();
        }
        this.v = iLJII;
        this.C = true;
        this.D = true;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        this.f13744J = (iAccountUserServiceUserService == null || (curSecUserId = iAccountUserServiceUserService.getCurSecUserId()) == null) ? "" : curSecUserId;
        this.K = C1621630sBy.LIZJ(10.0f);
        this.L = C1621630sBy.LIZJ(2.0f);
        this.M = C1621630sBy.LIZJ(1.0f);
        this.f13745O = new CompositeDisposable();
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1001));
    }

    public final void LJJJIL(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData5 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            Boolean value = mutableLiveData5.getValue();
            boolean z2 = !z;
            if (!Intrinsics.areEqual(value, Boolean.valueOf(z2))) {
                mutableLiveData5.setValue(Boolean.valueOf(z2));
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL2.a) != null && (!Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.valueOf(z)))) {
            mutableLiveData4.setValue(Boolean.valueOf(z));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL3.b) != null && (!Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.valueOf(z)))) {
            mutableLiveData3.setValue(Boolean.valueOf(z));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL4.c) != null && (!Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.valueOf(z)))) {
            mutableLiveData2.setValue(Boolean.valueOf(z));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL5 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL5 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL5.h) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            LJJIJLIJ(false);
            return;
        }
        boolean z3 = !z;
        LJJIJLIJ(z3);
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJIJIIJIL < 0) {
            C933550aIA.LJJIJIIJIL = !z3 ? 1 : 0;
            if (z3) {
                C933550aIA.LJJIJIL = SystemClock.elapsedRealtime();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstShowSkylightOpen: ");
            sb.append(C933550aIA.LJJIJIIJIL);
            C932530aGW.LIZIZ("LiveTabOnePageMonitor", StringBuilderCache.release(sb));
        }
    }

    public static boolean LJJIIJ(C932910aH8 c932910aH8, C932930aHA c932930aHA) {
        List<C0FYT> list;
        List<C930450aDA> list2 = null;
        if (c932910aH8 != null) {
            list2 = c932910aH8.LIZ;
        }
        if (list2 != null && !list2.isEmpty()) {
            return false;
        }
        if (c932930aHA != null && (list = c932930aHA.LIZ) != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean LJJIIJZLJL(C932890aH6 c932890aH6, C932920aH9 c932920aH9) {
        List<FeedItem> list = null;
        if (c932890aH6 != null) {
            list = c932890aH6.LIZ;
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        if (c932890aH6 != null && c932890aH6.LJI != null) {
            return false;
        }
        if (c932920aH9 != null && c932920aH9.LIZ != null) {
            return false;
        }
        return true;
    }

    public final void LJJIZ(float f, float f2) {
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.h;
        if (liveChannelTouchEventFrameLayout != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(liveChannelTouchEventFrameLayout, "translationY", f, f2);
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C932740aGr() { // from class: X.0aGn
                public DelegateAnimatorListener _d_p;

                @Override // X.C932740aGr, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.a.LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.j) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        MutableLiveData<C0APH> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Long> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_b_res_0x7f0a65f5);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_4_res_0x7f0a65ea);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9l);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_n_res_0x7f0a6601);
        this.f13746m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o20);
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = (LiveChannelTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o5x);
        if (liveChannelTouchEventFrameLayout != null) {
            liveChannelTouchEventFrameLayout.setScrollPredicate(new ALambdaS959S0100000_22(this, 39));
            liveChannelTouchEventFrameLayout.setCallBack(new ALambdaS906S0100000_22(this, 699));
            liveChannelTouchEventFrameLayout.setLiveChannelCommonVM(LIZLLL());
        } else {
            liveChannelTouchEventFrameLayout = null;
        }
        this.h = liveChannelTouchEventFrameLayout;
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2tl_res_0x7f0abb22);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.clo);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS50S0100000_13(this, 248));
        } else {
            viewGroup = null;
        }
        this.i = viewGroup;
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cln);
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData6 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData6.observe(LJ(), new AObjectS160S0100000_22(this, 261));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData5 = liveTabFeedCommonViewModelLIZLLL2.x) != null) {
            mutableLiveData5.observe(LJ(), new C1318504z6(new ALambdaS906S0100000_22(this, 697)));
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LJ);
                }
            }, new LiveCapsuleComponent$observeData$4(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$observeData$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIJJI;
                }
            }, new LiveCapsuleComponent$observeData$6(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL3.h) != null) {
            mutableLiveData4.observe(LJ(), new AObjectS160S0100000_22(this, 262));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL4.f13754t) != null) {
            mutableLiveData3.observe(LJ(), new AObjectS160S0100000_22(this, 263));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL5 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL5 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL5.f13753m) != null) {
            mutableLiveData2.observe(LJ(), new C1318504z6(new ALambdaS906S0100000_22(this, 698)));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL6 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL6 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL6.A) != null) {
            mutableLiveData.observe(LJ(), new C1318504z6(new ALambdaS906S0100000_22(this, 696)));
        }
        C933440aHz c933440aHzLIZJ3 = LIZJ();
        if (c933440aHzLIZJ3 != null) {
            C374220Ef3.LIZIZ(c933440aHzLIZJ3, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJII;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIIIZZ;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIIZ;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIJ;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C933160aHX) obj).LJIIL);
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIILIIL;
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$processFeedTranslation$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIILL;
                }
            }, new LiveCapsuleComponent$processFeedTranslation$8(this, null));
        }
    }

    public final void LJJJI(float f, float f2, boolean z) {
        LJJJIL(true);
        if (z) {
            LJJIZ(f, f2);
        } else {
            LJJIJL(f2);
        }
    }

    public final void LJJIJIIJIL(C932890aH6 c932890aH6, C932910aH8 c932910aH8, C932900aH7 c932900aH7, C932920aH9 c932920aH9, C932930aHA c932930aHA) {
        this.k[0] = !LJJIIJZLJL(c932890aH6, c932920aH9) ? 1 : 0;
        this.k[1] = !LJJIIJ(c932910aH8, c932930aHA) ? 1 : 0;
        this.k[2] = !LJJIII(c932900aH7) ? 1 : 0;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibleAreaTagArr: ");
        sb.append(Arrays.toString(this.k));
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LJJIL();
    }
}
