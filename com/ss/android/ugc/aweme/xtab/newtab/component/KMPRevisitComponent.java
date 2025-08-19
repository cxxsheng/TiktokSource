package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C0APH;
import X.C0FDE;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1690660tzJ;
import X.C374220Ef3;
import X.C384230EvC;
import X.C384370EvQ;
import X.C384450EvY;
import X.C915890Zpg;
import X.C920280Zwl;
import X.C925010a4O;
import X.C932210aG0;
import X.C932240aG3;
import X.C932460aGP;
import X.C932510aGU;
import X.C932530aGW;
import X.C932570aGa;
import X.C932610aGe;
import X.C932630aGg;
import X.C932640aGh;
import X.C932670aGk;
import X.C932680aGl;
import X.C932730aGq;
import X.C932740aGr;
import X.C932770aGu;
import X.C932790aGw;
import X.C932840aH1;
import X.C932860aH3;
import X.C933160aHX;
import X.C933360aHr;
import X.C933440aHz;
import X.C933550aIA;
import X.C945080aal;
import X.InterfaceC384160Ev5;
import X.InterfaceC384630Evq;
import X.InterfaceC931920aFX;
import X.InterfaceC932830aH0;
import X.RunnableC932470aGQ;
import Y.AConsumerS109S0100000_22;
import Y.AObserverS240S0100000_8;
import Y.AObserverS252S0100000_22;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabTabData;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperimentEnhanced;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveKmpPerformanceSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabForceRefreshOnResumeConfig;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPenetrationImproveExp;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import com.ss.android.ugc.aweme.xtab.newtab.helper.RevisitManualOpenEventController;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.view.KMPFrameLayout;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelTouchEventFrameLayout;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LazyLoadRevisitType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class KMPRevisitComponent extends AbstractC933230aHe {
    public RefreshType A;
    public C932730aGq B;
    public boolean C;
    public int D;
    public boolean E;
    public LiveTabForceRefreshStyle F;
    public final CompositeDisposable G;
    public C384230EvC H;
    public C384370EvQ I;

    /* renamed from: J, reason: collision with root package name */
    public final C932860aH3 f13740J;
    public final Lazy K;
    public final C384450EvY L;
    public final C932570aGa M;
    public final C932510aGU N;

    /* renamed from: O, reason: collision with root package name */
    public LiveTabSkylightEnvironment f13741O;
    public final InterfaceC931920aFX c;
    public final String d;
    public LiveChannelTouchEventFrameLayout e;
    public FrameLayout f;
    public KMPFrameLayout g;
    public ViewGroup h;
    public View i;
    public int j;
    public final long k;
    public final RunnableC932470aGQ l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13742m;
    public final C932680aGl n;
    public final C932610aGe o;
    public final boolean p;
    public final C932240aG3 q;
    public final C932670aGk r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public long f13743t;
    public boolean u;
    public boolean v;
    public Disposable w;
    public boolean x;
    public final String y;
    public int z;

    static {
        C915890Zpg.LIZIZ(12);
    }

    public final boolean LJIJI() {
        String str = LiveChannelLogger.LIZLLL;
        if (!Intrinsics.areEqual(str, "click") && !Intrinsics.areEqual(str, "slide")) {
            C932530aGW.LJ(this.d, "跟随引导进入，必须展开");
            return true;
        }
        return false;
    }

    @Override // X.AbstractC933230aHe
    public final void onStart() {
        C933440aHz c933440aHzLIZJ;
        if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJFF() && (c933440aHzLIZJ = LIZJ()) != null) {
            c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this, 688));
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        C932730aGq c932730aGq = this.B;
        if (c932730aGq != null) {
            c932730aGq.LJI();
        }
        this.x = true;
        this.u = false;
        QmiHandler.removeCallbacks2(this.b, this.l);
    }

    public final void LJIJ() {
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just("").delay(this.s, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.w = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS892S0100000_8(this, 412), 248));
    }

    public final void LJJIIJZLJL() {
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
    public final void LJIIL() {
        ISkylightViewModel iSkylightViewModel;
        C932530aGW.LJ(this.d, "kmpRevist --- onDestroyView");
        LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.f13741O;
        if (liveTabSkylightEnvironment != null && (iSkylightViewModel = liveTabSkylightEnvironment.LJIIJ) != null) {
            iSkylightViewModel.LJII();
        }
        C932730aGq c932730aGq = this.B;
        if (c932730aGq != null) {
            c932730aGq.LJ(false);
        }
        C932730aGq c932730aGq2 = this.B;
        if (c932730aGq2 != null) {
            c932730aGq2.LJII();
        }
        EventBusWrapper.unregister(this);
        this.L.LIZLLL = null;
        this.f13741O = null;
        this.B = null;
        C932790aGw c932790aGw = C932210aG0.LJFF;
        c932790aGw.LIZJ = null;
        c932790aGw.LIZLLL.clear();
        c932790aGw.LIZ = null;
        this.G.clear();
        RevisitManualOpenEventController revisitManualOpenEventController = (RevisitManualOpenEventController) this.K.getValue();
        if (revisitManualOpenEventController != null) {
            revisitManualOpenEventController.LIZIZ();
        }
    }

    public final float LJIJJLI() {
        int iIntValue;
        int iLIZJ;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            KMPFrameLayout kMPFrameLayout = this.g;
            if (kMPFrameLayout == null) {
                return 0.0f;
            }
            iLIZJ = C1621630sBy.LIZJ(this.z) + IMExtKt.LJFF(kMPFrameLayout);
        } else {
            KMPFrameLayout kMPFrameLayout2 = this.g;
            if (kMPFrameLayout2 == null) {
                return 0.0f;
            }
            iLIZJ = (C1621630sBy.LIZJ(this.z) + IMExtKt.LJFF(kMPFrameLayout2)) - ScreenUtils.getStatusBarHeight();
        }
        return iLIZJ;
    }

    public final boolean LJIL() {
        Integer numValueOf;
        if (LJIJI()) {
            return true;
        }
        if (this.n.LIZJ(this.y)) {
            this.n.LIZIZ(this.y, new C932640aGh(-1, SystemClock.elapsedRealtime(), -1L, 0));
            C932530aGW.LJ(this.d, "24h内首次进入，展开复访区");
            return true;
        }
        List<Integer> listLJIIJJI = LiveChannelFrequencyControlSetting.LIZ().LJIIJJI();
        if (listLJIIJJI != null) {
            C932790aGw c932790aGw = C932210aG0.LJFF;
            if (c932790aGw != null) {
                numValueOf = Integer.valueOf(c932790aGw.LJI);
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listLJIIJJI, numValueOf)) {
                C932530aGW.LJ(this.d, "满足看播活跃度，展开复访区");
                return true;
            }
        }
        C932530aGW.LJ(this.d, "不满足展开复访区条件");
        return false;
    }

    public final boolean LJJ() {
        boolean z = true;
        if (LJIJI()) {
            return true;
        }
        if (this.r.LIZLLL()) {
            List<Integer> listLJIIJJI = LiveChannelFrequencyControlSetting.LIZ().LJIIJJI();
            if (listLJIIJJI == null || !listLJIIJJI.contains(Integer.valueOf(this.j))) {
                z = false;
            }
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("是否展开天窗完全依赖模型，模型结果为");
            sb.append(z);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            return z;
        }
        if (((C932630aGg) this.f13742m.getValue()).LIZJ(this.y)) {
            C932530aGW.LJ(this.d, "满足频控，必须展开");
            return true;
        }
        C932530aGW.LJ(this.d, "不满足展开策略");
        return false;
    }

    public final void LJJI() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        if (this.r.LIZLLL() && (((liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) || LJJ())) {
            this.b.post(new Runnable() { // from class: X.0aGS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float translationY;
                    KMPRevisitComponent kMPRevisitComponent = this.a;
                    LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = kMPRevisitComponent.e;
                    if (liveChannelTouchEventFrameLayout != null) {
                        translationY = liveChannelTouchEventFrameLayout.getTranslationY();
                    } else {
                        translationY = 0.0f;
                    }
                    kMPRevisitComponent.LJJIIZI(translationY, this.a.LJIJJLI(), true);
                }
            });
            C932530aGW.LJ(this.d, "走server模型打开复访区开关逻辑");
        } else {
            LJIJJ(false);
            C932530aGW.LJ(this.d, "走server模型关闭复访区开关逻辑");
        }
    }

    public final void LJJIIZ() {
        C933440aHz c933440aHzLIZJ;
        C933440aHz c933440aHzLIZJ2;
        if (!this.E && !C932460aGP.LIZ()) {
            return;
        }
        if (this.E) {
            LiveTabForceRefreshStyle liveTabForceRefreshStyle = this.F;
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryForceRefreshByStyle: forceRefreshType： ");
            sb.append(liveTabForceRefreshStyle);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            int i = C920280Zwl.LIZ[liveTabForceRefreshStyle.ordinal()];
            if (i != 1) {
                if (i == 2 && (c933440aHzLIZJ2 = LIZJ()) != null) {
                    c933440aHzLIZJ2.el1(RefreshMethod.REVISIT_FORCE_REFRESH);
                }
            } else {
                C933440aHz c933440aHzLIZJ3 = LIZJ();
                if (c933440aHzLIZJ3 != null) {
                    c933440aHzLIZJ3.dl1(RefreshMethod.REFRESH_AUTO_FORCE);
                }
            }
        } else if (C932460aGP.LIZ() && (c933440aHzLIZJ = LIZJ()) != null) {
            c933440aHzLIZJ.el1(RefreshMethod.REVISIT_FORCE_REFRESH);
        }
        C932730aGq c932730aGq = this.B;
        if (c932730aGq != null) {
            c932730aGq.LIZJ();
        }
        this.E = false;
        this.F = LiveTabForceRefreshStyle.NO_OP;
    }

    @Override // X.AbstractC933230aHe
    public final void onCreate() {
        Observable observableSkip;
        Disposable disposableSubscribe;
        C932790aGw c932790aGw = C932210aG0.LJFF;
        C932510aGU skyLightFuncAdapter = this.N;
        c932790aGw.getClass();
        Intrinsics.checkNotNullParameter(skyLightFuncAdapter, "skyLightFuncAdapter");
        c932790aGw.LIZJ = skyLightFuncAdapter;
        C932570aGa listener = this.M;
        Intrinsics.checkNotNullParameter(listener, "listener");
        c932790aGw.LIZLLL.add(listener);
        this.L.LIZ = System.currentTimeMillis();
        this.f13741O = c932790aGw.LIZIZ();
        this.B = c932790aGw.LIZIZ;
        EventBusWrapper.register(this);
        LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
        Observable observableLIZIZ = LiveTabRevisitLoadStrategyManager.LIZIZ();
        if (observableLIZIZ != null && (observableSkip = observableLIZIZ.skip(1L)) != null && (disposableSubscribe = observableSkip.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 694), 248), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, liveTabRevisitLoadStrategyManager, 125), 248))) != null) {
            this.G.add(disposableSubscribe);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        InterfaceC384630Evq interfaceC384630EvqLIZ;
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        this.x = false;
        C932730aGq c932730aGq = this.B;
        if (c932730aGq != null) {
            c932730aGq.LJFF();
        }
        if (!this.u) {
            LJJIIJZLJL();
            if (((Boolean) LiveTabForceRefreshOnResumeConfig.LIZ.getValue()).booleanValue()) {
                LJJIIZ();
                C932530aGW.LIZIZ(this.d, "force refresh on onResume()");
            }
        }
        LJIJ();
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && (interfaceC384630EvqLIZ = this.L.LIZ()) != null && interfaceC384630EvqLIZ.LJ()) {
            this.b.postDelayed(this.l, this.k);
        }
    }

    public final void LJJII(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC384630Evq interfaceC384630EvqLIZ = this.L.LIZ();
        if (interfaceC384630EvqLIZ != null) {
            interfaceC384630EvqLIZ.LIZIZ(z);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.h) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                this.x = true;
                this.u = false;
                C932730aGq c932730aGq = this.B;
                if (c932730aGq != null) {
                    c932730aGq.LJ(false);
                }
                InterfaceC384630Evq interfaceC384630EvqLIZ = this.L.LIZ();
                if (interfaceC384630EvqLIZ != null) {
                    interfaceC384630EvqLIZ.LIZLLL();
                }
                QmiHandler.removeCallbacks2(this.b, this.l);
            }
        }
    }

    public final void LJJIFFI(final boolean z) {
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
            this.b.postDelayed(new Runnable(z) { // from class: X.0aGo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C932730aGq c932730aGq = this.a.B;
                    if (c932730aGq != null) {
                        c932730aGq.LIZ();
                    }
                    this.a.LJJIIJZLJL();
                    LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                    C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", "释放抑制数据");
                }
            }, LiveTabRevisitLoadStrategyManager.LIZLLL);
        } else {
            C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", "无抑制项，本次复访区无需懒加载");
        }
    }

    public final void LJJIII(float f) {
        float translationY;
        MutableLiveData<Boolean> mutableLiveData;
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.e;
        if (liveChannelTouchEventFrameLayout != null) {
            translationY = liveChannelTouchEventFrameLayout.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        if (f != Math.abs(translationY)) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed real translationY: ");
            sb.append(f);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = this.e;
            if (liveChannelTouchEventFrameLayout2 != null) {
                liveChannelTouchEventFrameLayout2.setTranslationY(f);
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.j) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
    }

    @Subscribe
    public final void onForceRefresh(C925010a4O event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive force refresh, ");
        sb.append(event.LIZ);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        if (!this.u) {
            this.E = true;
            this.F = event.LIZIZ;
            String str2 = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("force refresh is true, ");
            sb2.append(event.LIZ);
            C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        C933440aHz c933440aHzLIZJ;
        InterfaceC384630Evq interfaceC384630EvqLIZ;
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                this.x = false;
                this.b.post(new Runnable() { // from class: X.0aGV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
                        MutableLiveData<Boolean> mutableLiveData;
                        KMPRevisitComponent kMPRevisitComponent = this.a;
                        if (kMPRevisitComponent.p && !kMPRevisitComponent.u) {
                            if (kMPRevisitComponent.r.LIZLLL()) {
                                kMPRevisitComponent.LJJI();
                                return;
                            }
                            float translationY = 0.0f;
                            if (kMPRevisitComponent.LJIJI() && (liveTabFeedCommonViewModelLIZLLL = kMPRevisitComponent.LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = kMPRevisitComponent.e;
                                if (liveChannelTouchEventFrameLayout != null) {
                                    translationY = liveChannelTouchEventFrameLayout.getTranslationY();
                                }
                                kMPRevisitComponent.LJJIIZI(translationY, kMPRevisitComponent.LJIJJLI(), true);
                                return;
                            }
                            if (kMPRevisitComponent.q.LIZ()) {
                                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = kMPRevisitComponent.LIZLLL();
                                if (liveTabFeedCommonViewModelLIZLLL2 == null) {
                                    return;
                                }
                                if (Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.e.getValue(), Boolean.TRUE) && Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.r.getValue(), Boolean.FALSE) && kMPRevisitComponent.LJJ()) {
                                    LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = kMPRevisitComponent.e;
                                    if (liveChannelTouchEventFrameLayout2 != null) {
                                        translationY = liveChannelTouchEventFrameLayout2.getTranslationY();
                                    }
                                    kMPRevisitComponent.LJJIIZI(translationY, kMPRevisitComponent.LJIJJLI(), true);
                                    return;
                                }
                                Boolean value = liveTabFeedCommonViewModelLIZLLL2.e.getValue();
                                Boolean bool = Boolean.FALSE;
                                if (!Intrinsics.areEqual(value, bool) || !Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL2.s.getValue(), bool) || kMPRevisitComponent.LJJ()) {
                                    return;
                                }
                                kMPRevisitComponent.LJIJJ(false);
                                return;
                            }
                            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = kMPRevisitComponent.LIZLLL();
                            if (liveTabFeedCommonViewModelLIZLLL3 == null) {
                                return;
                            }
                            if (Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.e.getValue(), Boolean.TRUE) && Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.r.getValue(), Boolean.FALSE) && kMPRevisitComponent.LJIL()) {
                                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout3 = kMPRevisitComponent.e;
                                if (liveChannelTouchEventFrameLayout3 != null) {
                                    translationY = liveChannelTouchEventFrameLayout3.getTranslationY();
                                }
                                kMPRevisitComponent.LJJIIZI(translationY, kMPRevisitComponent.LJIJJLI(), true);
                                return;
                            }
                            Boolean value2 = liveTabFeedCommonViewModelLIZLLL3.e.getValue();
                            Boolean bool2 = Boolean.FALSE;
                            if (!Intrinsics.areEqual(value2, bool2) || !Intrinsics.areEqual(liveTabFeedCommonViewModelLIZLLL3.s.getValue(), bool2) || kMPRevisitComponent.LJIL()) {
                                return;
                            }
                            kMPRevisitComponent.LJIJJ(false);
                        }
                    }
                });
                if (!this.u) {
                    LJJIIJZLJL();
                    LJJIIZ();
                }
                C932730aGq c932730aGq = this.B;
                if (c932730aGq != null) {
                    c932730aGq.LJ(true);
                }
                FrameLayout frameLayout = this.f;
                if (frameLayout != null && frameLayout.getVisibility() == 0 && (interfaceC384630EvqLIZ = this.L.LIZ()) != null && interfaceC384630EvqLIZ.LJ()) {
                    this.b.postDelayed(this.l, this.k);
                }
                if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJFF() && (c933440aHzLIZJ = LIZJ()) != null) {
                    c933440aHzLIZJ.withState(new ALambdaS906S0100000_22(this, 688));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0aGa] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0aGU] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0aGQ] */
    public KMPRevisitComponent(InterfaceC931920aFX liveTabChannelContext) {
        int iLJII;
        String curSecUserId;
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "KMPCapsuleComponent";
        this.j = -1;
        this.k = LiveTabV2RevisitOperateFrequencySetting.LIZ().LJII() * 1000;
        this.l = new Runnable() { // from class: X.0aGQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C932530aGW.LIZIZ(this.a.d, "delayDismissTask execute");
                this.a.LJJII(false);
            }
        };
        this.f13742m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1000));
        this.n = new C932680aGl();
        this.o = new C932610aGe();
        this.p = LiveTabPenetrationImproveExp.LIZ();
        C932240aG3 c932240aG3LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ();
        this.q = c932240aG3LIZ;
        C932670aGk c932670aGkLIZ = LiveChannelFrequencyControlSetting.LIZ();
        this.r = c932670aGkLIZ;
        if (c932240aG3LIZ.LIZ()) {
            iLJII = c932240aG3LIZ.LIZIZ();
        } else {
            iLJII = c932670aGkLIZ.LJII();
        }
        this.s = iLJII;
        this.u = true;
        this.v = true;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        this.y = (iAccountUserServiceUserService == null || (curSecUserId = iAccountUserServiceUserService.getCurSecUserId()) == null) ? "" : curSecUserId;
        this.F = LiveTabForceRefreshStyle.NO_OP;
        this.G = new CompositeDisposable();
        C932860aH3 c932860aH3 = (C932860aH3) LiveKmpPerformanceSetting.LIZIZ.getValue();
        this.f13740J = c932860aH3;
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(999));
        C384450EvY c384450EvY = new C384450EvY();
        LiveChannelFrequencyControlSetting.LIZ().getClass();
        c384450EvY.LIZJ = c932860aH3.LJ();
        c384450EvY.LIZIZ = new InterfaceC384160Ev5() { // from class: X.0aGR
            @Override // X.InterfaceC384160Ev5
            public final boolean getFoldStatus() {
                MutableLiveData<Boolean> mutableLiveData;
                Boolean value;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.LIZ.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
                    return value.booleanValue();
                }
                return true;
            }

            @Override // X.InterfaceC384160Ev5
            public final void LIZ() {
                float translationY;
                GuideType value;
                MutableLiveData<GuideType> mutableLiveData;
                MutableLiveData<GuideType> mutableLiveData2;
                MutableLiveData<Boolean> mutableLiveData3;
                KMPRevisitComponent kMPRevisitComponent = this.LIZ;
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = kMPRevisitComponent.e;
                if (liveChannelTouchEventFrameLayout != null) {
                    translationY = liveChannelTouchEventFrameLayout.getTranslationY();
                } else {
                    translationY = 0.0f;
                }
                kMPRevisitComponent.LJJIIZI(translationY, kMPRevisitComponent.LJIJJLI(), true);
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = kMPRevisitComponent.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL.s) != null) {
                    mutableLiveData3.setValue(Boolean.TRUE);
                }
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = kMPRevisitComponent.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.y) != null) {
                    value = mutableLiveData2.getValue();
                } else {
                    value = null;
                }
                GuideType guideType = GuideType.DISCOVER_UNFOLD;
                if (value == guideType) {
                    LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                    LiveChannelLogger.LJ(guideType, -1);
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = kMPRevisitComponent.LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.y) != null) {
                        mutableLiveData.setValue(null);
                    }
                }
                C933440aHz c933440aHzLIZJ = kMPRevisitComponent.LIZJ();
                if (c933440aHzLIZJ != null) {
                    c933440aHzLIZJ.withState(new ALambdaS92S0110000_22(kMPRevisitComponent, false, 8));
                }
            }
        };
        this.L = c384450EvY;
        this.M = new InterfaceC932830aH0() { // from class: X.0aGa
            @Override // X.InterfaceC932830aH0
            public final void LIZ() {
                MutableLiveData<Boolean> mutableLiveData;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.LIZ.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC932830aH0
            public final void LJFF() {
                MutableLiveData<Boolean> mutableLiveData;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.LIZ.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC932830aH0
            public final void LIZLLL(C2005307ma info) {
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC932830aH0
            public final void LJI(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC932830aH0
            public final void LIZJ(int i) {
                RevisitAreaBizTag revisitAreaBizTag;
                MutableLiveData<RevisitAreaBizTag> mutableLiveData;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
                MutableLiveData<Boolean> mutableLiveData2;
                RevisitAreaBizTag[] revisitAreaBizTagArrValues = RevisitAreaBizTag.values();
                int length = revisitAreaBizTagArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        revisitAreaBizTag = revisitAreaBizTagArrValues[i2];
                        if (revisitAreaBizTag.getTag() == i) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        revisitAreaBizTag = null;
                        break;
                    }
                }
                if (revisitAreaBizTag != RevisitAreaBizTag.TOP_BAR && (liveTabFeedCommonViewModelLIZLLL = this.LIZ.LIZLLL()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = this.LIZ.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.A) != null) {
                    mutableLiveData.setValue(revisitAreaBizTag);
                }
            }

            @Override // X.InterfaceC932830aH0
            public final void LJ(int i) {
                String str = this.LIZ.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHeightChange Height: ");
                sb.append(i);
                C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
                if (i > 0) {
                    KMPRevisitComponent kMPRevisitComponent = this.LIZ;
                    if (kMPRevisitComponent.z != i) {
                        kMPRevisitComponent.z = i;
                    }
                }
            }

            @Override // X.InterfaceC932830aH0
            public final void LIZIZ(KMPTabUIInfo tabInfo) {
                MutableLiveData<C0APH> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.LIZ.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                KMPRevisitComponent kMPRevisitComponent = this.LIZ;
                kMPRevisitComponent.getClass();
                C0APH c0aph = new C0APH();
                c0aph.LIZ = tabInfo.LIZ;
                c0aph.LIZJ = tabInfo.LIZIZ;
                c0aph.LJFF = tabInfo.LIZLLL;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = kMPRevisitComponent.LIZLLL();
                if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.f13753m) != null) {
                    mutableLiveData.setValue(c0aph);
                }
                C933440aHz c933440aHzLIZJ = kMPRevisitComponent.LIZJ();
                if (c933440aHzLIZJ != null) {
                    c933440aHzLIZJ.cl1(c0aph, true);
                }
            }

            @Override // X.InterfaceC932830aH0
            public final void LJII(C384240EvD skylightData) {
                C933440aHz c933440aHzLIZJ;
                Intrinsics.checkNotNullParameter(skylightData, "skylightData");
                if (!skylightData.LIZIZ) {
                    ArrayList arrayList = new ArrayList();
                    LiveTabTabData[] liveTabTabDataArr = skylightData.LIZJ;
                    if (liveTabTabDataArr != null) {
                        for (LiveTabTabData liveTabTabData : liveTabTabDataArr) {
                            C0APH c0aph = new C0APH();
                            c0aph.LIZ = liveTabTabData.LIZ;
                            c0aph.LJFF = liveTabTabData.LIZLLL;
                            c0aph.LIZJ = liveTabTabData.LIZJ;
                            c0aph.LIZIZ = liveTabTabData.LIZIZ;
                            arrayList.add(c0aph);
                        }
                    }
                    if ((!arrayList.isEmpty()) && (c933440aHzLIZJ = this.LIZ.LIZJ()) != null) {
                        c933440aHzLIZJ.wM(new C933370aHs(arrayList));
                    }
                    KMPRevisitComponent kMPRevisitComponent = this.LIZ;
                    kMPRevisitComponent.H = skylightData.LIZLLL;
                    kMPRevisitComponent.j = skylightData.LIZ;
                    kMPRevisitComponent.I = skylightData.LJ;
                }
            }
        };
        this.N = new C932840aH1() { // from class: X.0aGU
            @Override // X.C932840aH1
            public final boolean LJFF() {
                LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                boolean zLIZJ = LiveTabRevisitLoadStrategyManager.LIZJ(this.LIZ.d);
                LiveTabRevisitLoadStrategyManager.LJ.LIZIZ = false;
                return zLIZJ;
            }

            @Override // X.C932840aH1
            public final void LIZJ() {
                C933550aIA.LIZ.getClass();
                if (C933550aIA.LJI <= 0) {
                    C933550aIA.LJI = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                    C933550aIA.LJII();
                }
            }

            @Override // X.C932840aH1
            public final void LIZLLL() {
                C933550aIA.LIZ.getClass();
                if (C933550aIA.LJ <= 0) {
                    C933550aIA.LJ = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                    C933550aIA.LJII();
                }
            }

            @Override // X.C932840aH1
            public final void LJ() {
                C933550aIA.LIZ.getClass();
                if (C933550aIA.LJFF <= 0) {
                    C933550aIA.LJFF = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                    C933550aIA.LJII();
                }
            }

            @Override // X.C932840aH1
            public final Map<String, String> LIZIZ() {
                C933920aIl.LIZ.getClass();
                C933930aIm c933930aImLIZLLL = C933920aIl.LIZLLL();
                HashMap map = new HashMap();
                String str = c933930aImLIZLLL.LIZIZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                map.put("city_name", str);
                String str3 = c933930aImLIZLLL.LIZ;
                if (str3 != null) {
                    str2 = str3;
                }
                map.put("city_code", str2);
                return map;
            }

            @Override // X.C932840aH1
            public final void LJII(boolean z) {
                LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                LiveTabRevisitLoadStrategyManager.LJ.LJFF = z;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x004a A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:3:0x0006, B:5:0x002a, B:7:0x0034, B:8:0x0044, B:11:0x004c, B:13:0x0052, B:15:0x0058, B:17:0x0064, B:19:0x0077, B:10:0x004a), top: B:24:0x0006 }] */
            @Override // X.C932840aH1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C928820aAX r13) {
                /*
                    r12 = this;
                    java.lang.String r0 = "enterParams"
                    r11 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    com.bytedance.android.livesdkapi.depend.model.live.Room r2 = new com.bytedance.android.livesdkapi.depend.model.live.Room     // Catch: java.lang.Exception -> L7f
                    r2.<init>()     // Catch: java.lang.Exception -> L7f
                    java.lang.String r0 = r11.LIZIZ     // Catch: java.lang.Exception -> L7f
                    long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L7f
                    r2.setId(r0)     // Catch: java.lang.Exception -> L7f
                    java.lang.String r0 = r11.LJI     // Catch: java.lang.Exception -> L7f
                    r2.setOwnerUserIdString(r0)     // Catch: java.lang.Exception -> L7f
                    com.bytedance.android.live.base.model.feed.FeedItem r7 = new com.bytedance.android.live.base.model.feed.FeedItem     // Catch: java.lang.Exception -> L7f
                    r7.<init>()     // Catch: java.lang.Exception -> L7f
                    java.lang.String r0 = r11.LIZ     // Catch: java.lang.Exception -> L7f
                    r7.resId = r0     // Catch: java.lang.Exception -> L7f
                    r7.setRoom(r2)     // Catch: java.lang.Exception -> L7f
                    java.lang.String[] r6 = r11.LJ     // Catch: java.lang.Exception -> L7f
                    r5 = 0
                    if (r6 == 0) goto L4a
                    java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L7f
                    int r0 = r6.length     // Catch: java.lang.Exception -> L7f
                    r4.<init>(r0)     // Catch: java.lang.Exception -> L7f
                    int r3 = r6.length     // Catch: java.lang.Exception -> L7f
                    r2 = 0
                L32:
                    if (r2 >= r3) goto L44
                    r0 = r6[r2]     // Catch: java.lang.Exception -> L7f
                    long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L7f
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L7f
                    r4.add(r0)     // Catch: java.lang.Exception -> L7f
                    int r2 = r2 + 1
                    goto L32
                L44:
                    long[] r9 = kotlin.collections.CollectionsKt.toLongArray(r4)     // Catch: java.lang.Exception -> L7f
                    if (r9 != 0) goto L4c
                L4a:
                    long[] r9 = new long[r5]     // Catch: java.lang.Exception -> L7f
                L4c:
                    com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent r0 = r12.LIZ     // Catch: java.lang.Exception -> L7f
                    X.0aFX r0 = r0.c     // Catch: java.lang.Exception -> L7f
                    if (r0 == 0) goto La6
                    android.content.Context r0 = r0.getContext()     // Catch: java.lang.Exception -> L7f
                    if (r0 == 0) goto La6
                    com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent r3 = r12.LIZ     // Catch: java.lang.Exception -> L7f
                    com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Exception -> L7f
                    boolean r0 = r0.isLiveAvailable()     // Catch: java.lang.Exception -> L7f
                    if (r0 != 0) goto L77
                    X.0jLC r8 = new X.0jLC     // Catch: java.lang.Exception -> L7f
                    java.lang.String r2 = "homepage_tablive"
                    java.lang.String r1 = "live_cover"
                    java.lang.String r0 = ""
                    r8.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> L7f
                    X.0aFX r6 = r3.c     // Catch: java.lang.Exception -> L7f
                    X.0a2Y r10 = r11.LJFF     // Catch: java.lang.Exception -> L7f
                    com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightRoomEnterHelper.LIZJ(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L7f
                    return
                L77:
                    X.0aFX r1 = r3.c     // Catch: java.lang.Exception -> L7f
                    X.0a2Y r0 = r11.LJFF     // Catch: java.lang.Exception -> L7f
                    com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightRoomEnterHelper.LIZLLL(r1, r7, r9, r0, r11)     // Catch: java.lang.Exception -> L7f
                    return
                L7f:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.xt.new10.com3.KMPRevisitComponent$skyLightEnvAdapter$1"
                    java.lang.String r2 = "enro"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent r0 = r12.LIZ
                    java.lang.String r2 = r0.d
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "kmp enter room error: "
                    r1.append(r0)
                    java.lang.String r0 = r4.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C932530aGW.LIZJ(r2, r0)
                La6:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C932510aGU.LIZ(X.0aAX):void");
            }

            @Override // X.C932840aH1
            public final void LJI(boolean z) {
                float translationY;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
                MutableLiveData<Boolean> mutableLiveData;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2;
                MutableLiveData<Boolean> mutableLiveData2;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3;
                MutableLiveData<Boolean> mutableLiveData3;
                LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4;
                MutableLiveData<Boolean> mutableLiveData4;
                MutableLiveData<Boolean> mutableLiveData5;
                String str;
                final KMPRevisitComponent kMPRevisitComponent = this.LIZ;
                if (kMPRevisitComponent.z <= 0) {
                    kMPRevisitComponent.LJIJJ(false);
                    C932530aGW.LJ(kMPRevisitComponent.d, "callback height less than 0, fold revisit area");
                    return;
                }
                if (!z) {
                    boolean z2 = C932460aGP.LIZLLL;
                    C932460aGP.LIZLLL = false;
                    boolean z3 = C932210aG0.LJIIIIZZ;
                    if (!z2 && !z3) {
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL5 = kMPRevisitComponent.LIZLLL();
                        if (liveTabFeedCommonViewModelLIZLLL5 != null && (mutableLiveData5 = liveTabFeedCommonViewModelLIZLLL5.e) != null && Intrinsics.areEqual(mutableLiveData5.getValue(), Boolean.TRUE)) {
                            C384370EvQ c384370EvQ = kMPRevisitComponent.I;
                            if (c384370EvQ != null) {
                                str = c384370EvQ.LIZ;
                            } else {
                                str = null;
                            }
                            if (Intrinsics.areEqual(str, "TIMER")) {
                                C932530aGW.LJ(kMPRevisitComponent.d, "revisit area is fold, no need to unfold on partial refresh ");
                                return;
                            }
                        }
                        if (kMPRevisitComponent.r.LIZLLL()) {
                            kMPRevisitComponent.LJJI();
                            return;
                        }
                        if (kMPRevisitComponent.p && (liveTabFeedCommonViewModelLIZLLL3 = kMPRevisitComponent.LIZLLL()) != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL3.e) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE) && (liveTabFeedCommonViewModelLIZLLL4 = kMPRevisitComponent.LIZLLL()) != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL4.r) != null && Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.TRUE) && kMPRevisitComponent.A == RefreshType.FULL) {
                            C932530aGW.LJ(kMPRevisitComponent.d, "revisit area is fold, no need to unfold on full refresh ");
                            return;
                        }
                        RefreshType refreshType = kMPRevisitComponent.A;
                        if (!kMPRevisitComponent.q.LIZ() ? !(!kMPRevisitComponent.p || refreshType == RefreshType.LOCAL_UPDATE || (((liveTabFeedCommonViewModelLIZLLL = kMPRevisitComponent.LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.s) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) || kMPRevisitComponent.LJIL())) : !(refreshType == RefreshType.LOCAL_UPDATE || (((liveTabFeedCommonViewModelLIZLLL2 = kMPRevisitComponent.LIZLLL()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.s) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) || kMPRevisitComponent.LJJ()))) {
                            C932530aGW.LJ(kMPRevisitComponent.d, "revisit area is fold, not hit unfold strategy ");
                            kMPRevisitComponent.LJIJJ(false);
                            return;
                        } else {
                            C932530aGW.LJ(kMPRevisitComponent.d, "pass all condition, unfold revisit");
                            kMPRevisitComponent.b.post(new Runnable() { // from class: X.0aGT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    MutableLiveData<Boolean> mutableLiveData6;
                                    float translationY2;
                                    C933550aIA.LIZ.getClass();
                                    C933550aIA.LJFF();
                                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL6 = kMPRevisitComponent.LIZLLL();
                                    if (liveTabFeedCommonViewModelLIZLLL6 != null && (mutableLiveData6 = liveTabFeedCommonViewModelLIZLLL6.e) != null && Intrinsics.areEqual(mutableLiveData6.getValue(), Boolean.TRUE)) {
                                        C932530aGW.LJ(kMPRevisitComponent.d, "revisit area is fold now. change transY with anim");
                                        KMPRevisitComponent kMPRevisitComponent2 = kMPRevisitComponent;
                                        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = kMPRevisitComponent2.e;
                                        if (liveChannelTouchEventFrameLayout != null) {
                                            translationY2 = liveChannelTouchEventFrameLayout.getTranslationY();
                                        } else {
                                            translationY2 = 0.0f;
                                        }
                                        kMPRevisitComponent2.LJJIIZI(translationY2, kMPRevisitComponent.LJIJJLI(), true);
                                        return;
                                    }
                                    float fLJIJJLI = kMPRevisitComponent.LJIJJLI();
                                    String str2 = kMPRevisitComponent.d;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("calculate translate Y: ");
                                    sb.append(fLJIJJLI);
                                    C932530aGW.LJ(str2, StringBuilderCache.release(sb));
                                    kMPRevisitComponent.LJJIIZI(-1.0f, fLJIJJLI, false);
                                }
                            });
                            return;
                        }
                    }
                }
                C932530aGW.LJ(kMPRevisitComponent.d, "force unfold");
                LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = kMPRevisitComponent.e;
                if (liveChannelTouchEventFrameLayout != null) {
                    translationY = liveChannelTouchEventFrameLayout.getTranslationY();
                } else {
                    translationY = 0.0f;
                }
                kMPRevisitComponent.LJJIIZI(translationY, kMPRevisitComponent.LJIJJLI(), true);
            }
        };
    }

    public final void LJIJJ(boolean z) {
        float translationY;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData4.setValue(Boolean.TRUE);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL2.a) != null) {
            Boolean value = mutableLiveData3.getValue();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(value, bool)) {
                mutableLiveData3.setValue(bool);
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL3.b) != null) {
            Boolean value2 = mutableLiveData2.getValue();
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(value2, bool2)) {
                mutableLiveData2.setValue(bool2);
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL4.c) != null) {
            Boolean value3 = mutableLiveData.getValue();
            Boolean bool3 = Boolean.FALSE;
            if (!Intrinsics.areEqual(value3, bool3)) {
                mutableLiveData.setValue(bool3);
            }
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        LJIJ();
        this.b.postDelayed(this.l, this.k);
        if (z) {
            LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = this.e;
            if (liveChannelTouchEventFrameLayout != null) {
                translationY = liveChannelTouchEventFrameLayout.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            LJJIIJ(translationY, 0.0f);
        } else {
            LJJIII(0.0f);
        }
        C933550aIA.LIZ.getClass();
        C933550aIA.LJFF();
    }

    public final void LJJIIJ(float f, float f2) {
        float translationY;
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout;
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout2 = this.e;
        if (liveChannelTouchEventFrameLayout2 != null) {
            translationY = liveChannelTouchEventFrameLayout2.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        if (f2 != Math.abs(translationY) && (liveChannelTouchEventFrameLayout = this.e) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(liveChannelTouchEventFrameLayout, "translationY", f, f2);
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C932740aGr() { // from class: X.0aGm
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
        MutableLiveData<C0APH> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Long> mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        ISkylightViewModel iSkylightViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o20);
        LiveChannelTouchEventFrameLayout liveChannelTouchEventFrameLayout = (LiveChannelTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o5x);
        if (liveChannelTouchEventFrameLayout != null) {
            liveChannelTouchEventFrameLayout.setScrollPredicate(new ALambdaS945S0100000_8(this, 86));
            liveChannelTouchEventFrameLayout.setCallBack(new ALambdaS906S0100000_22(this, 693));
            liveChannelTouchEventFrameLayout.setLiveChannelCommonVM(LIZLLL());
        } else {
            liveChannelTouchEventFrameLayout = null;
        }
        this.e = liveChannelTouchEventFrameLayout;
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxr);
        KMPFrameLayout kMPFrameLayout = (KMPFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxq);
        kMPFrameLayout.setVisibility(0);
        kMPFrameLayout.setCommonVM(LIZLLL());
        this.g = kMPFrameLayout;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_b_res_0x7f0a65f5);
        viewGroup.setVisibility(8);
        this.h = viewGroup;
        Context context = this.c.getContext();
        if (context != null && (liveTabSkylightEnvironment = this.f13741O) != null) {
            ComposeView composeViewLIZJ = C932210aG0.LJI.LIZJ(context, liveTabSkylightEnvironment);
            KMPFrameLayout kMPFrameLayout2 = this.g;
            if (kMPFrameLayout2 != null) {
                kMPFrameLayout2.addView(composeViewLIZJ);
            }
            liveTabSkylightEnvironment.LJIIIIZZ = this.f13740J.LJ();
            C384450EvY c384450EvY = this.L;
            LiveTabSkylightEnvironment liveTabSkylightEnvironment2 = this.f13741O;
            if (liveTabSkylightEnvironment2 != null) {
                iSkylightViewModel = liveTabSkylightEnvironment2.LJIIJ;
            } else {
                iSkylightViewModel = null;
            }
            c384450EvY.LJ = iSkylightViewModel;
            C932530aGW.LJ(this.d, "load kmpRevisitView");
        }
        Context context2 = this.c.getContext();
        if (context2 != null) {
            ComposeView composeViewLIZ = C932210aG0.LJI.LIZ(context2, this.L);
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.addView(composeViewLIZ);
            }
            C932530aGW.LJ(this.d, "load kmpCapsuleView");
        }
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJJI <= 0) {
            C933550aIA.LJJJI = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData7 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData7.observe(LJ(), new AObserverS252S0100000_22(this, 25));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData6 = liveTabFeedCommonViewModelLIZLLL2.x) != null) {
            mutableLiveData6.observe(LJ(), new C0FDE(new ALambdaS906S0100000_22(this, 692)));
        }
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LJ);
                }
            }, new KMPRevisitComponent$observeData$4(this, null));
        }
        C933440aHz c933440aHzLIZJ2 = LIZJ();
        if (c933440aHzLIZJ2 != null) {
            C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent$observeData$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIJ;
                }
            }, new KMPRevisitComponent$observeData$6(this, null));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData5 = liveTabFeedCommonViewModelLIZLLL3.f13754t) != null) {
            mutableLiveData5.observe(LJ(), new AObserverS252S0100000_22(this, 26));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL4.p) != null) {
            mutableLiveData4.observe(LJ(), new AObserverS240S0100000_8(this, 9));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL5 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL5 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL5.f13753m) != null) {
            mutableLiveData3.observe(LJ(), new C0FDE(new ALambdaS892S0100000_8(this, 413)));
        }
        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
        Disposable disposableSubscribe = LiveChannelLogger.LIZJ().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 689), 248));
        if (disposableSubscribe != null) {
            this.G.add(disposableSubscribe);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL6 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL6 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL6.f13753m) != null) {
            mutableLiveData2.observe(LJ(), new C0FDE(new ALambdaS906S0100000_22(this, 690)));
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL7 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL7 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL7.A) != null) {
            mutableLiveData.observe(LJ(), new C0FDE(new ALambdaS906S0100000_22(this, 691)));
        }
    }

    public final void LJJIIZI(float f, float f2, boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData4 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData4.setValue(Boolean.FALSE);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL2.a) != null) {
            Boolean value = mutableLiveData3.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                mutableLiveData3.setValue(bool);
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL3.b) != null) {
            Boolean value2 = mutableLiveData2.getValue();
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(value2, bool2)) {
                mutableLiveData2.setValue(bool2);
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL4 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL4 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL4.c) != null) {
            Boolean value3 = mutableLiveData.getValue();
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.areEqual(value3, bool3)) {
                mutableLiveData.setValue(bool3);
            }
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        QmiHandler.removeCallbacks2(this.b, this.l);
        if (z) {
            LJJIIJ(f, f2);
        } else {
            LJJIII(f2);
        }
        C933550aIA.LIZ.getClass();
        C933550aIA.LJFF();
    }
}
