package com.ss.android.ugc.aweme.container.c2;

import X.C013V;
import X.C03NF;
import X.C0GAI;
import X.C1000010c1M;
import X.C1000430c22;
import X.C1002580c5V;
import X.C1002590c5W;
import X.C1003870c7a;
import X.C1003980c7l;
import X.C1007020cCf;
import X.C1008860cFd;
import X.C1009660cGv;
import X.C1013890cNk;
import X.C1017960cUJ;
import X.C1127590fL8;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C1905980zab;
import X.C1GPI;
import X.C202392141b;
import X.C2236081CXb;
import X.C460860HvV;
import X.C788130Up6;
import X.C972280bId;
import X.C972400bIp;
import X.C972440bIt;
import X.C972830bJW;
import X.C973550bKg;
import X.C973570bKi;
import X.C973600bKl;
import X.C975750bOE;
import X.C976360bPD;
import X.C976490bPQ;
import X.C976970bQC;
import X.C978060bRx;
import X.C978830bTC;
import X.C979050bTY;
import X.C979170bTk;
import X.C979260bTt;
import X.C979270bTu;
import X.C979280bTv;
import X.C979390bU6;
import X.C979520bUJ;
import X.C979750bUg;
import X.C979890bUu;
import X.C979940bUz;
import X.C980160bVL;
import X.C980510bVu;
import X.C980750bWI;
import X.C980760bWJ;
import X.C980830bWQ;
import X.C980850bWS;
import X.C980950bWc;
import X.C981140bWv;
import X.C981160bWx;
import X.C981270bX8;
import X.C981500bXV;
import X.C981570bXc;
import X.C981620bXh;
import X.C982130bYW;
import X.C982150bYY;
import X.C982170bYa;
import X.C983940bbR;
import X.C984700bcf;
import X.C985020bdB;
import X.C987510bhC;
import X.C987560bhH;
import X.C987930bhs;
import X.C987950bhu;
import X.C988020bi1;
import X.C988110biA;
import X.C988280biR;
import X.C988290biS;
import X.C988300biT;
import X.C988310biU;
import X.C988410bie;
import X.C988430big;
import X.C988480bil;
import X.C988560bit;
import X.C988960bjX;
import X.C988970bjY;
import X.C989100bjl;
import X.C989600bkZ;
import X.C989870bl0;
import X.C989900bl3;
import X.C989930bl6;
import X.C990190blW;
import X.C990220blZ;
import X.C990330blk;
import X.C990460blx;
import X.C990510bm2;
import X.C990590bmA;
import X.C993790brK;
import X.C994330bsC;
import X.C994460bsP;
import X.C995430bty;
import X.C997040bwZ;
import X.C997300bwz;
import X.C997480bxH;
import X.C998990bzi;
import X.C999050bzo;
import X.C999180c01;
import X.InterfaceC1009270cGI;
import X.InterfaceC1676930tdA;
import X.InterfaceC202449143g;
import X.InterfaceC565180LzN;
import X.InterfaceC972510bJ0;
import X.InterfaceC978700bSz;
import X.InterfaceC978770bT6;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC981650bXk;
import X.InterfaceC982040bYN;
import X.InterfaceC982050bYO;
import X.InterfaceC987890bho;
import X.InterfaceC988370bia;
import X.InterfaceC988390bic;
import X.InterfaceC988490bim;
import X.InterfaceC989020bjd;
import X.RunnableC1916820zs5;
import X.RunnableC977680bRL;
import X.RunnableC980890bWW;
import Y.AConsumerS110S0100000_23;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.Log;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.GrouponUIComponentStateManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh.FeedEventAutoRefreshHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.OrderEventHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.LifeGrouponStayRecognition;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.LifeGrouponPinTopDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.NearbyPinDelegateLifeCycle;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.SwitchType;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedJatoBoostExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.CommonDialogRefreshHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.utils.CommonDialogPerfManager;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantFloatLayer;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.NearbyC2SwitchButton;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.TabNoticeComponent;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.PreloadDiamondTask;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2Fragment extends NearbyC2BaseFragment implements IAccountService.ILoginOrLogoutListener {
    public static final /* synthetic */ int T2 = 0;
    public C987510bhC B;
    public InterfaceC988390bic<C988960bjX, C979940bUz> C;
    public InterfaceC202449143g C1;
    public InterfaceC980900bWX E;
    public Runnable G;
    public FeedSwipeRefreshLayout H1;
    public C980510bVu H2;
    public C976970bQC L0;
    public NearbyC2SwitchButton M;
    public C981160bWx N;

    /* renamed from: O, reason: collision with root package name */
    public C988300biT f9267O;
    public C981140bWv P;
    public InterfaceC1009270cGI P0;
    public boolean P1;
    public boolean P2;
    public C1000430c22 R;
    public NearbyPendantFloatLayer S;
    public C1127590fL8 T;
    public LifeGrouponPinTopDelegate U;
    public C988110biA V1;
    public NearbyDiamondVM Z;
    public C988560bit b2;
    public TabNoticeComponent g2;
    public C980850bWS y;
    public C978060bRx z;
    public final Lazy A = LazyKt__LazyJVMKt.lazy((NearbyC2Fragment$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NearbyC2Fragment$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C984700bcf D = C984700bcf.LIZIZ;
    public final C979390bU6 F = new C979390bU6();
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 307));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 306));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9266J = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 309));
    public final C988430big K = new C988430big(RV());
    public final C981270bX8 L = new C981270bX8();
    public final CopyOnWriteArrayList<C981620bXh> Q = new CopyOnWriteArrayList<>();
    public boolean V = true;
    public final Lazy W = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 322));

    /* renamed from: X, reason: collision with root package name */
    public final Disposable f9268X = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 307), 46));

    /* renamed from: Y, reason: collision with root package name */
    public final C989100bjl f9269Y = new InterfaceC565180LzN() { // from class: X.0bjl
        @Override // X.InterfaceC565180LzN
        public final void onClose() {
        }

        @Override // X.InterfaceC565180LzN
        public final void onOpen() {
            ((NearbyC2GestureView) this.a.V0.getValue()).LIZLLL(3);
        }
    };
    public final Lazy H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 149));
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 317));
    public final C981570bXc b1 = new C981570bXc();
    public final Lazy g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 311));
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 313));
    public final Lazy u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 315));
    public final Lazy v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 308));
    public final Lazy x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 314));
    public final Lazy y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 310));
    public final Lazy L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 319));
    public final Lazy T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 320));
    public final Lazy p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 312));
    public final Lazy u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 321));
    public final Lazy v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 323));
    public final Lazy x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 148));
    public final C980160bVL y2 = new InterfaceC987890bho() { // from class: X.0bVL
        @Override // X.InterfaceC987890bho
        public final NearbyC2DialogHelper OY() {
            return this.a.TV();
        }

        @Override // X.InterfaceC987890bho
        public final NearbyHalfDialogManager fj() {
            return this.a.fj();
        }

        @Override // X.InterfaceC987890bho
        public final void Ks0() {
            this.a.TV().LJIIIIZZ();
        }

        @Override // X.InterfaceC987890bho
        public final NearbyBottomDialogStruct g40() {
            NearbyHalfDialogManager nearbyHalfDialogManagerFj = this.a.fj();
            if (nearbyHalfDialogManagerFj != null) {
                return nearbyHalfDialogManagerFj.LIZLLL();
            }
            return null;
        }

        @Override // X.InterfaceC987890bho
        public final void gz(NearbyDiamondVM nearbyDiamondVM) {
            NearbyC2DialogHelper nearbyC2DialogHelperTV = this.a.TV();
            C981140bWv c981140bWv = this.a.P;
            if (c981140bWv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv = null;
            }
            nearbyC2DialogHelperTV.LIZJ(c981140bWv, nearbyDiamondVM);
        }
    };
    public final C988280biR C2 = new InterfaceC981650bXk() { // from class: X.0biR
        @Override // X.InterfaceC981650bXk
        public final void LIZ(AppBarStateChangeListener appBarStateChangeListener) {
        }

        @Override // X.InterfaceC981650bXk
        public final AppBarStateChangeListener LJII() {
            return null;
        }

        @Override // X.InterfaceC981650bXk
        public final void LJIIIIZZ(AppBarStateChangeListener appBarStateChangeListener) {
        }

        @Override // X.InterfaceC981650bXk
        public final boolean LIZJ() {
            return this.LIZ.V;
        }

        @Override // X.InterfaceC981650bXk
        public final C981570bXc LJFF() {
            return this.LIZ.b1;
        }

        @Override // X.InterfaceC981650bXk
        public final InterfaceC982050bYO LJI() {
            return this.LIZ.G2;
        }

        @Override // X.InterfaceC981650bXk
        public final NearbyC2DialogHelper LJIIIZ() {
            return this.LIZ.TV();
        }

        @Override // X.InterfaceC981650bXk
        public final InterfaceC981130bWu LJ() {
            C987510bhC c987510bhC = this.LIZ.B;
            if (c987510bhC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c2Container");
                return null;
            }
            return c987510bhC;
        }

        @Override // X.InterfaceC981650bXk
        public void onRefreshEvent(C973600bKl c973600bKl) {
            if (c973600bKl != null) {
                this.LIZ.onRefresh(c973600bKl);
            }
        }

        @Override // X.InterfaceC981650bXk
        public final void LIZIZ(C981620bXh listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            CopyOnWriteArrayList<C981620bXh> copyOnWriteArrayList = this.LIZ.Q;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(listener);
            }
        }

        @Override // X.InterfaceC981650bXk
        public final void LIZLLL(C981620bXh listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            CopyOnWriteArrayList<C981620bXh> copyOnWriteArrayList = this.LIZ.Q;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.addIfAbsent(listener);
            }
        }
    };
    public final C988290biS G2 = new InterfaceC982050bYO() { // from class: X.0biS
        @Override // X.InterfaceC982050bYO
        public final C982080bYR LIZ() {
            return (C982080bYR) this.LIZ.p2.getValue();
        }
    };

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment
    public final void JV() {
        this.P0 = null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyC2Fragment";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/container/c2/NearbyC2Fragment";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NearbyC2Fragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_tab_location_refresh_real_time", "sktk");
        try {
            NV(view, bundle);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC980900bWX Qy() {
        return this.E;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment
    public final C981140bWv IV() {
        C981140bWv c981140bWv = this.P;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            return null;
        }
        return c981140bWv;
    }

    public final C990460blx RV() {
        return (C990460blx) this.I.getValue();
    }

    public final InterfaceC972510bJ0 SV() {
        return (InterfaceC972510bJ0) this.H.getValue();
    }

    public final NearbyC2DialogHelper TV() {
        return (NearbyC2DialogHelper) this.x1.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989190bju
    public final NearbyHalfDialogManager fj() {
        return (NearbyHalfDialogManager) this.u1.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989190bju
    public final CityChangeHandler gp() {
        return (CityChangeHandler) this.v1.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final C989600bkZ iA() {
        return (C989600bkZ) this.r.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final C1007020cCf mO() {
        return (C1007020cCf) this.p1.getValue();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC978810bTA uj() {
        return (C978830bTC) this.y1.getValue();
    }

    public final void VV() {
        FrameLayout frameLayout;
        View view = getView();
        C981160bWx c981160bWx = null;
        if ((view instanceof FrameLayout) && (frameLayout = (FrameLayout) view) != null) {
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C981160bWx c981160bWx2 = this.N;
            if (c981160bWx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            } else {
                c981160bWx = c981160bWx2;
            }
            C1017960cUJ.LIZLLL(this, frameLayout, c981160bWx.LIZ);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onDestroyView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ZV(INearbyFragment.Origin.ON_RESUME_STOP);
        LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.U;
        if (lifeGrouponPinTopDelegate != null) {
            lifeGrouponPinTopDelegate.LIZIZ();
        }
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.f7938m);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJ();
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC980940bWb
    public final InterfaceC988490bim rt() {
        C988970bjY c988970bjY = C988970bjY.LIZIZ;
        C981140bWv c981140bWv = this.P;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv = null;
        }
        InterfaceC988490bim interfaceC988490bimLIZ = c988970bjY.LIZ(c981140bWv);
        if (!(interfaceC988490bimLIZ instanceof InterfaceC988390bic)) {
            return null;
        }
        return interfaceC988490bimLIZ;
    }

    public final boolean OV() {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ;
        if (C989900bl3.LJIIIZ(this.f7938m) != null || (((nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.f7938m)) != null && nearbyOpenSubPageHandlerLJIIJ.LJ) || Intrinsics.areEqual(TV().LJI.getValue(), Boolean.TRUE))) {
            return false;
        }
        return true;
    }

    public final int PV() {
        InterfaceC1009270cGI interfaceC1009270cGI = this.P0;
        if (interfaceC1009270cGI != null) {
            return interfaceC1009270cGI.i6();
        }
        C981160bWx c981160bWx = this.N;
        if (c981160bWx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx = null;
        }
        return c981160bWx.LIZLLL.LIZLLL().LIZ().LIZIZ(getActivity());
    }

    public final void dW() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel bubble: ");
        sb.append("auto_scroll");
        CrashlyticsWrapper.log("NearbyC2Fragment", StringBuilderCache.release(sb));
        C1007020cCf c1007020cCf = (C1007020cCf) this.p1.getValue();
        ((PriorityQueue) c1007020cCf.b).clear();
        QmiHandler.removeCallbacksAndMessages2(c1007020cCf.d, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onStart();
        if (C989930bl6.LIZ()) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0bjq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic = this.a.C;
                        if (interfaceC988390bic != null) {
                            interfaceC988390bic.Jr();
                        }
                    }
                });
                return;
            }
            return;
        }
        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic = this.C;
        if (interfaceC988390bic == null) {
            return;
        }
        interfaceC988390bic.Jr();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (isHidden()) {
            return;
        }
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onStop();
        aW(INearbyFragment.Origin.ON_RESUME_STOP);
        if (C989900bl3.LJIIJ(this.f7938m) != null) {
            C999180c01.LIZ.LIZIZ = true;
        }
    }

    public final void cW() {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ;
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ2 = C989900bl3.LJIIJ(this.f7938m);
        if (nearbyOpenSubPageHandlerLJIIJ2 != null) {
            nearbyOpenSubPageHandlerLJIIJ2.LIZ();
        }
        if (C980830bWQ.LIZ() && (nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.f7938m)) != null && nearbyOpenSubPageHandlerLJIIJ.LJ) {
            nearbyOpenSubPageHandlerLJIIJ.LJ = false;
            C978060bRx c978060bRx = this.z;
            if (c978060bRx != null) {
                Intrinsics.checkNotNull(c978060bRx);
                ((Handler) this.A.getValue()).postDelayed(new RunnableC977680bRL(this, c978060bRx), 400L);
                return;
            }
            C980850bWS c980850bWS = this.y;
            if (c980850bWS == null) {
                return;
            }
            Intrinsics.checkNotNull(c980850bWS);
            ((Handler) this.A.getValue()).postDelayed(new RunnableC980890bWW(this, c980850bWS), 400L);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onPause();
        LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.U;
        if (lifeGrouponPinTopDelegate != null) {
            lifeGrouponPinTopDelegate.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.PAUSEP);
            Log.d("Craig", "进入二级页面");
        }
        TV().LJIIIIZZ();
        C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.f7938m);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJFF();
        }
        C988430big c988430big = this.K;
        INearbyFragment.Origin origin = INearbyFragment.Origin.ON_NEARBY_PAUSE;
        c988430big.getClass();
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (c988430big.b) {
            Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989490bkO
    public final void wU() {
        C999050bzo c999050bzo;
        String str;
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.f7938m);
        if (nearbyUndertakePerfOptManagerLIZ != null) {
            C981140bWv c981140bWv = this.P;
            if (c981140bWv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv = null;
            }
            nearbyUndertakePerfOptManagerLIZ.LJFF(c981140bWv);
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL != null && (str = c993790brKLJIIL.LJJJJL) != null) {
            C979050bTY c979050bTYLIZ = C979170bTk.LIZ(this.f7938m.getEnterFrom());
            if (c979050bTYLIZ != null) {
                c979050bTYLIZ.bl1(str);
            }
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(this.f7938m);
            if (c993790brKLJIIL2 != null) {
                c993790brKLJIIL2.LJJJJL = null;
            }
        }
        fj().LJIIIZ();
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.f7938m);
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            nearbyOpenSubPageHandlerLJIIJ.LJ(this.f7938m, true, false);
        }
        C993790brK c993790brKLJIIL3 = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL3 != null && (c999050bzo = c993790brKLJIIL3.LJIJJ) != null) {
            Integer triggerType = c999050bzo.LIZ.getTriggerType();
            if (triggerType == null || triggerType.intValue() != 4) {
                c999050bzo.LIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0bjl] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.0bVL] */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0biR] */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0biS] */
    public NearbyC2Fragment() {
        if (NearbyC2FeedJatoBoostExp.LIZ()) {
            ThreadPoolHelper.getDefaultExecutor().execute(RunnableC1916820zs5.a);
        }
        C460860HvV.LIZ.LIZJ(getContext());
        C1013890cNk.LIZ.LIZIZ();
        C990330blk.LJ(PreloadDiamondTask.a);
        this.P2 = true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        ValueAnimator valueAnimator;
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
        super.onDestroy();
        C972830bJW<FeedEventAutoRefreshHelper> c972830bJW = FeedEventAutoRefreshHelper.LJFF;
        FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.f7938m);
        C981160bWx c981160bWx = null;
        if (feedEventAutoRefreshHelperLIZ != null) {
            OrderEventHelper.LIZJ.remove(feedEventAutoRefreshHelperLIZ);
            C982150bYY.LIZ.getClass();
            C982150bYY.LIZIZ.remove(feedEventAutoRefreshHelperLIZ);
            if (C982170bYa.LIZ()) {
                feedEventAutoRefreshHelperLIZ.LIZIZ = null;
            }
        }
        C982150bYY c982150bYY = C982150bYY.LIZ;
        c982150bYY.getClass();
        C1009660cGv.LIZJ(c982150bYY);
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onDestroy();
        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic = this.C;
        if (interfaceC988390bic != null) {
            interfaceC988390bic.onDestroy();
        }
        NearbyPendantFloatLayer nearbyPendantFloatLayer = this.S;
        if (nearbyPendantFloatLayer != null) {
            nearbyPendantFloatLayer.onDestroy();
        }
        this.Q.clear();
        NearbyC2GestureView nearbyC2GestureView = (NearbyC2GestureView) this.V0.getValue();
        if (nearbyC2GestureView.LJFF) {
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = nearbyC2GestureView.LJIIL;
            if (duxGuestureGuideLottieAnimationView2 != null && duxGuestureGuideLottieAnimationView2.isAnimating() && (duxGuestureGuideLottieAnimationView = nearbyC2GestureView.LJIIL) != null) {
                duxGuestureGuideLottieAnimationView.cancelAnimation();
            }
        } else {
            ValueAnimator valueAnimator2 = nearbyC2GestureView.LJIILL;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = nearbyC2GestureView.LJIILL) != null) {
                valueAnimator.end();
            }
            AnimatorSet animatorSet3 = nearbyC2GestureView.LJIILLIIL;
            if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = nearbyC2GestureView.LJIILLIIL) != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet4 = nearbyC2GestureView.LJIIZILJ;
            if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = nearbyC2GestureView.LJIIZILJ) != null) {
                animatorSet.cancel();
            }
        }
        TimonTransmit.android_view_View_removeCallbacks(nearbyC2GestureView.LIZIZ, nearbyC2GestureView.LJIIJJI);
        if (!this.f9268X.isDisposed()) {
            this.f9268X.dispose();
        }
        fj().onDestroy();
        AccountProxyService.get().removeLoginOrLogoutListener(this);
        C1002590c5W.LIZ(this.f7938m).unregister(this);
        C976970bQC c976970bQC = this.L0;
        if (c976970bQC != null) {
            AccountProxyService.get().userService().removeUserChangeListener(c976970bQC);
        }
        TabNoticeComponent tabNoticeComponent = this.g2;
        if (tabNoticeComponent != null) {
            tabNoticeComponent.onDestroy();
        }
        LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.U;
        if (lifeGrouponPinTopDelegate != null) {
            lifeGrouponPinTopDelegate.LIZLLL();
        }
        InterfaceC980900bWX interfaceC980900bWX = this.E;
        if (interfaceC980900bWX != null) {
            interfaceC980900bWX.removeScrollListener((RecyclerView.OnScrollListener) this.T1.getValue());
        }
        C988430big c988430big = this.K;
        Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        c788130Up6.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC982040bYN.class, c988430big);
        c988430big.a.clear();
        C990460blx c990460blxRV = RV();
        c788130Up6.getClass();
        C788130Up6.LJIIJJI(c990460blxRV);
        C980160bVL c980160bVL = this.y2;
        c788130Up6.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC987890bho.class, c980160bVL);
        this.F.LIZLLL();
        C988430big c988430big2 = this.K;
        C981270bX8 c2LifeComponent = this.L;
        c988430big2.getClass();
        Intrinsics.checkNotNullParameter(c2LifeComponent, "c2LifeComponent");
        c988430big2.a.remove(c2LifeComponent);
        C972830bJW<NearbyFeedDurationMgr> c972830bJW2 = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.f7938m);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LIZIZ = null;
            nearbyFeedDurationMgrLIZ.LIZJ = null;
        }
        C972830bJW<GrouponUIComponentStateManager> c972830bJW3 = GrouponUIComponentStateManager.LJII;
        GrouponUIComponentStateManager grouponUIComponentStateManagerLIZ = C979270bTu.LIZ(this.f7938m);
        if (grouponUIComponentStateManagerLIZ != null) {
            C979260bTt c979260bTt = grouponUIComponentStateManagerLIZ.LJI;
            C1002590c5W.LIZ(c979260bTt.LIZ.LJ).unregister(c979260bTt);
        }
        C981160bWx c981160bWx2 = this.N;
        if (c981160bWx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
        } else {
            c981160bWx = c981160bWx2;
        }
        C981160bWx.LJI.remove(c981160bWx.LIZ.getServerCode());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.C1 = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H1;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == PoiState.CLOSE) {
            cW();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTriggerScene(C972400bIp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SV().LJII(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (event.LIZIZ == GoodsDialogState.CLOSE && !StringsKt__StringsJVMKt.endsWith$default(str, "DitoPoiDetailActivity", false, 2, null)) {
            cW();
        }
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ) {
            fj().LJIILIIL();
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC989190bju, com.ss.android.ugc.aweme.container.common.fragment.INearbyFragment
    public void onNearbyTabRefreshEvent(C994460bsP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onRefresh(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefresh(C973600bKl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.dependLifecycle()) {
            HV().refreshC2(event);
        } else {
            YV(event);
        }
    }

    public final void UV(final C980850bWS c980850bWS) {
        this.y = c980850bWS;
        if (c980850bWS.LJ() > 0 && this.z == null) {
            if (OV() && TV().LIZLLL()) {
                ((Handler) this.A.getValue()).postDelayed(new Runnable() { // from class: X.0bWU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CrashlyticsWrapper.log("try scroll diamond triggered by update");
                        this.a.eW(Integer.valueOf(c980850bWS.LJ()));
                        this.a.y = null;
                    }
                }, 300L);
            }
            dW();
        }
    }

    public final void WV(boolean z) {
        if (z) {
            return;
        }
        C981140bWv c981140bWv = this.P;
        C987510bhC c987510bhC = null;
        if (c981140bWv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c981140bWv = null;
        }
        C987510bhC c987510bhC2 = this.B;
        if (c987510bhC2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Container");
        } else {
            c987510bhC = c987510bhC2;
        }
        new C997480bxH(c981140bWv, c987510bhC.LJIIIIZZ);
    }

    public final void eW(Integer num) {
        int iIntValue;
        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic;
        if (num != null && num.intValue() >= 0 && (iIntValue = num.intValue()) >= 0 && (interfaceC988390bic = this.C) != null) {
            int iDp0 = interfaceC988390bic.Dp0(iIntValue);
            InterfaceC980900bWX interfaceC980900bWX = this.E;
            if (interfaceC980900bWX != null) {
                interfaceC980900bWX.TO0(0, true, iDp0, 0);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void fmpFinished(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C988430big c988430big = this.K;
        c988430big.getClass();
        Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(event);
        }
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.LIZ(event);
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this);
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bTp
                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.OnFirstFrame;
                }
            }, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            RV().LJ();
            if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                aW(INearbyFragment.Origin.ON_SHOW_HIDE);
                return;
            }
            return;
        }
        RV().LJFF();
        ZV(INearbyFragment.Origin.ON_SHOW_HIDE);
    }

    public final void YV(C973600bKl c973600bKl) {
        if (!c973600bKl.LJI) {
            if (c973600bKl.LIZIZ.showLoading()) {
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H1;
                if (feedSwipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                    feedSwipeRefreshLayout = null;
                }
                feedSwipeRefreshLayout.LJIIIIZZ(true, false);
            }
            if (c973600bKl.LIZIZ.scroll2Top()) {
                InterfaceC980900bWX interfaceC980900bWX = this.E;
                if (interfaceC980900bWX != null) {
                    interfaceC980900bWX.j5(false);
                }
                this.z = null;
                this.y = null;
            }
        }
        SV().LIZJ(c973600bKl, (C972280bId) this.L1.getValue(), new ALambdaS496S0200000_23(c973600bKl, this, 39));
        if (c973600bKl.LIZIZ.scroll2Top()) {
            VV();
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.handlePageStop(z);
        C988110biA c988110biA = this.V1;
        if (c988110biA != null && (mutableLiveData2 = c988110biA.a) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        this.V = false;
        CrashlyticsWrapper.log("NearbyC2Fragment", "handlePageStop");
        if (this.R != null) {
            C1000430c22.LIZLLL = false;
        }
        NearbyDiamondVM nearbyDiamondVM = this.Z;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
            mutableLiveData.setValue(6);
        }
        BtmSDK.INSTANCE.onPageHide((Object) this, Boolean.TRUE);
        LifeGrouponPinTopDelegate lifeGrouponPinTopDelegate = this.U;
        if (lifeGrouponPinTopDelegate != null) {
            lifeGrouponPinTopDelegate.LIZ();
        }
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.handlePageStop(z);
        C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
        CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.f7938m);
        if (commonDialogRefreshHelperLIZ != null) {
            commonDialogRefreshHelperLIZ.LIZJ = false;
        }
        C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
        FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.f7938m);
        if (feedEventAutoRefreshHelperLIZ != null) {
            feedEventAutoRefreshHelperLIZ.LIZJ = false;
        }
        C972830bJW<NearbyFeedDurationMgr> c972830bJW3 = NearbyFeedDurationMgr.LJIILL;
        NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.f7938m);
        if (nearbyFeedDurationMgrLIZ != null) {
            nearbyFeedDurationMgrLIZ.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C980510bVu c980510bVu = this.H2;
        if (c980510bVu != null) {
            NearbyDiamondVM nearbyDiamondVM = this.Z;
            if (nearbyDiamondVM != null) {
                nearbyDiamondVM.q = c980510bVu;
            }
            this.b1.LIZIZ = c980510bVu;
        }
        this.H2 = null;
        HV().getC2RefreshEventLD().observe(RV(), new C03NF(new ALambdaS907S0100000_23(this, 321)));
        HV().getOnC2FullPageClick().observe(RV(), new C03NF(new ALambdaS885S0100000_1(this, 94)));
        RV().c.addObserver(new C990510bm2(this));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C988430big c988430big = this.K;
        c988430big.getClass();
        Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
        while (it.hasNext()) {
            it.next().onConfigurationChanged(newConfig);
        }
        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic = this.C;
        if (interfaceC988390bic != null) {
            interfaceC988390bic.he();
        }
        InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic2 = this.C;
        if (interfaceC988390bic2 != null) {
            interfaceC988390bic2.refreshView();
        }
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.getClass();
        Iterator it2 = ((ArrayList) c988300biT.a).iterator();
        while (it2.hasNext()) {
            ((InterfaceC988370bia) it2.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint ; isVisibleToUser : ");
        sb.append(z);
        CrashlyticsWrapper.log("NearbyC2Fragment", StringBuilderCache.release(sb));
        String str = null;
        if (z) {
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.f7938m);
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LJJJJZI();
            }
            if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY) {
                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                C981160bWx c981160bWx = this.N;
                if (c981160bWx == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("c2Context");
                    c981160bWx = null;
                }
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(c981160bWx.LIZ);
                if (nearbyEnterStatusHelperLIZ != null) {
                    str = nearbyEnterStatusHelperLIZ.LIZ().LIZJ;
                }
                C989870bl0.LIZ = str;
            }
            if (!this.P2) {
                C980760bWJ c980760bWJEV = EV();
                c980760bWJEV.b = c980760bWJEV.Zk1();
                return;
            } else {
                this.P2 = false;
                return;
            }
        }
        if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY) {
            C989870bl0.LIZ = null;
        }
        C997040bwZ.LIZJ(this.f7938m);
    }

    public final void XV(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        LiveData<NearbyPendantStruct> nearbyActivityPendant;
        NearbyPendantFloatLayer nearbyPendantFloatLayer;
        if (z) {
            return;
        }
        this.T = new C1127590fL8(C997300bwz.LIZIZ(this.f7938m), (Pair) this.x2.getValue());
        this.S = new NearbyPendantFloatLayer(RV(), NearbyFeedStyle.DUAL, C997300bwz.LIZIZ(this.f7938m), this.f7938m, (Pair) this.x2.getValue());
        InterfaceC980900bWX interfaceC980900bWX = this.E;
        if (interfaceC980900bWX != null) {
            interfaceC980900bWX.LJLZ(new C988410bie(this.S));
        }
        FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
        if (floatLayerServiceLJI != null) {
            floatLayerServiceLJI.initService();
            C1127590fL8 c1127590fL8 = this.T;
            if (c1127590fL8 != null && (nearbyPendantFloatLayer = this.S) != null) {
                floatLayerServiceLJI.LJFF(true, c1127590fL8, new ALambdaS907S0100000_23(nearbyPendantFloatLayer, 315));
            }
        }
        NearbyContainerViewModel nearbyContainerViewModelHV = HV();
        if (nearbyContainerViewModelHV != null && (nearbyActivityPendant = nearbyContainerViewModelHV.getNearbyActivityPendant()) != null) {
            nearbyActivityPendant.observe(RV(), new C03NF(new ALambdaS907S0100000_23(this, 316)));
        }
        C981160bWx c981160bWx = this.N;
        if (c981160bWx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx = null;
        }
        ((C980750bWI) ViewModelProviders.of(c981160bWx.LIZJ.a).get(C980750bWI.class)).e.observe(RV(), new C03NF(new ALambdaS907S0100000_23(this, 317)));
        NearbyDiamondVM nearbyDiamondVM = this.Z;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
            mutableLiveData.observe(RV(), new C03NF(new ALambdaS907S0100000_23(this, 319)));
        }
        TV().LJI.observe(RV(), new C03NF(new ALambdaS907S0100000_23(this, 320)));
    }

    public final void ZV(INearbyFragment.Origin origin) {
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<Integer> mutableLiveData;
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData2;
        C1000430c22 c1000430c22;
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!isHidden() && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            ((LifeGrouponStayRecognition) this.u2.getValue()).LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNearbyResume ; origin : ");
            sb.append(origin);
            CrashlyticsWrapper.log("NearbyC2Fragment", StringBuilderCache.release(sb));
            FragmentActivity activity = getActivity();
            if (activity != null && (c1000430c22 = this.R) != null) {
                c1000430c22.LIZJ(activity, "from_on_resume");
            }
            C999180c01.LIZ.LIZIZ = false;
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (mutableLiveData2 = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).g) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY && (nearbyDiamondVM = this.Z) != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
                mutableLiveData.setValue(3);
            }
            if (this.V) {
                C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
                CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.f7938m);
                if (commonDialogRefreshHelperLIZ != null) {
                    commonDialogRefreshHelperLIZ.LIZ();
                }
                C972830bJW<FeedEventAutoRefreshHelper> c972830bJW2 = FeedEventAutoRefreshHelper.LJFF;
                FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.f7938m);
                if (feedEventAutoRefreshHelperLIZ != null) {
                    feedEventAutoRefreshHelperLIZ.LIZJ();
                }
            }
            C988430big c988430big = this.K;
            c988430big.getClass();
            if (c988430big.b) {
                if (c988430big.c) {
                    c988430big.c = false;
                } else {
                    Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
                    while (it.hasNext()) {
                        it.next().handleResumeP(new C1690660tzJ(1, 2, 0));
                    }
                }
            }
            C981500bXV.LIZ(this.f7938m, SwitchType.PAGE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    @Override // X.C1B2O, X.InterfaceC1025670cgk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePauseP(X.C1690660tzJ r8) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment.handlePauseP(X.0tzJ):void");
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        boolean z;
        View view;
        String str;
        String str2;
        View view2;
        String str3;
        String str4;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        this.V = true;
        C1000010c1M.LIZ(this.f7938m);
        CrashlyticsWrapper.log("NearbyC2Fragment", "handleResumeP");
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        C988300biT c988300biT = null;
        if ((z || (c1690660tzJ != null && (c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5))) && (view = getView()) != null) {
            NearbyPageType nearbyPageType = this.f7938m;
            C980510bVu c980510bVu = this.b1.LIZIZ;
            if (c980510bVu != null) {
                str = c980510bVu.LIZ;
                str2 = c980510bVu.LIZIZ;
            } else {
                str = null;
                str2 = null;
            }
            C994330bsC.LJFF(nearbyPageType, str, str2, view);
        }
        if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY && (view2 = getView()) != null) {
            NearbyPageType nearbyPageType2 = this.f7938m;
            C980510bVu c980510bVu2 = this.b1.LIZIZ;
            if (c980510bVu2 != null) {
                str3 = c980510bVu2.LIZ;
                str4 = c980510bVu2.LIZIZ;
            } else {
                str3 = null;
                str4 = null;
            }
            C994330bsC.LJFF(nearbyPageType2, str3, str4, view2);
        }
        RV().LIZLLL();
        ((C990590bmA) this.W.getValue()).LIZJ();
        ((LifeGrouponStayRecognition) this.u2.getValue()).LJ();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, activity);
            if (interfaceC1676930tdA != null) {
                interfaceC1676930tdA.zP0(0.0f, "NearbyC2Fragment_handleResumeP");
            }
        }
        C988430big c988430big = this.K;
        c988430big.b = true;
        Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
        while (it.hasNext()) {
            it.next().handleResumeP(c1690660tzJ);
        }
        C988300biT c988300biT2 = this.f9267O;
        if (c988300biT2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
        } else {
            c988300biT = c988300biT2;
        }
        c988300biT.handleResumeP(c1690660tzJ);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.C1B2O
    public final boolean nf(boolean z) {
        CrashlyticsWrapper.log("NearbyC2", "NearbyC2Fragment tryRefresh !!!");
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.H1;
        C981160bWx c981160bWx = null;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.LJIIIIZZ(true, false);
        if (C972440bIt.LIZ && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.H1;
            if (feedSwipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout2 = null;
            }
            TimonTransmit.android_view_View_post(feedSwipeRefreshLayout2, new Runnable() { // from class: X.0bc1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                    C981160bWx c981160bWx2 = this.a.N;
                    FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = null;
                    if (c981160bWx2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("c2Context");
                        c981160bWx2 = null;
                    }
                    C999570c0e.LIZ(c981160bWx2.LIZ);
                    FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = this.a.H1;
                    if (feedSwipeRefreshLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                    } else {
                        feedSwipeRefreshLayout3 = feedSwipeRefreshLayout4;
                    }
                    feedSwipeRefreshLayout3.LJIIIIZZ(false, true);
                }
            });
            C981160bWx c981160bWx2 = this.N;
            if (c981160bWx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            } else {
                c981160bWx = c981160bWx2;
            }
            C976490bPQ.LIZIZ(c981160bWx.LIZ, true);
            return false;
        }
        SV().LIZJ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_BOTTOM_NAV, null, null, null, null, false, null, 0, 508), (C972280bId) this.L1.getValue(), new ALambdaS907S0100000_23(this, 324));
        ((NearbyC2GestureView) this.V0.getValue()).LIZLLL(5);
        VV();
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
        if (c993790brKLJIIL != null) {
            c993790brKLJIIL.LJJJJJ = true;
        }
        return true;
    }

    public final void aW(INearbyFragment.Origin origin) {
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(origin, "origin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNearbyStop ; origin : ");
        sb.append(origin);
        CrashlyticsWrapper.log("NearbyC2Fragment", StringBuilderCache.release(sb));
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().getConfigSetter().unmute();
        if (origin == INearbyFragment.Origin.ON_RESUME_STOP) {
            C981160bWx c981160bWx = null;
            if (AppStatusManager.getInstance().isAppBackground()) {
                C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                C981160bWx c981160bWx2 = this.N;
                if (c981160bWx2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("c2Context");
                } else {
                    c981160bWx = c981160bWx2;
                }
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(c981160bWx.LIZ);
                if (nearbyC2FmpManagerLIZIZ != null) {
                    nearbyC2FmpManagerLIZIZ.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_BACKGROUND);
                }
            } else {
                C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                C981160bWx c981160bWx3 = this.N;
                if (c981160bWx3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("c2Context");
                } else {
                    c981160bWx = c981160bWx3;
                }
                NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(c981160bWx.LIZ);
                if (nearbyC2FmpManagerLIZIZ2 != null) {
                    nearbyC2FmpManagerLIZIZ2.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_INNER_PAGE);
                }
            }
        }
        if (!Intrinsics.areEqual(ActivityStack.getTopActivity(), ActivityStack.getMainActivity())) {
            VV();
            ((NearbyC2GestureView) this.V0.getValue()).LIZLLL(7);
        }
        if (this.f7938m == NearbyPageType.PAGE_GROUP_BUY && (nearbyDiamondVM = this.Z) != null && (mutableLiveData = nearbyDiamondVM.k) != null) {
            mutableLiveData.setValue(2);
        }
        if (AppStatusManager.getInstance().isAppBackground()) {
            ((NearbyC2GestureView) this.V0.getValue()).LIZLLL(4);
            ((LifeGrouponStayRecognition) this.u2.getValue()).LIZIZ();
        }
        C972830bJW<CommonDialogRefreshHelper> c972830bJW3 = CommonDialogRefreshHelper.LIZLLL;
        CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.f7938m);
        if (commonDialogRefreshHelperLIZ != null) {
            commonDialogRefreshHelperLIZ.LIZJ = false;
        }
        C972830bJW<FeedEventAutoRefreshHelper> c972830bJW4 = FeedEventAutoRefreshHelper.LJFF;
        FeedEventAutoRefreshHelper feedEventAutoRefreshHelperLIZ = C979520bUJ.LIZ(this.f7938m);
        if (feedEventAutoRefreshHelperLIZ != null) {
            feedEventAutoRefreshHelperLIZ.LIZJ = false;
        }
        C988430big c988430big = this.K;
        c988430big.getClass();
        if (c988430big.b) {
            Iterator<InterfaceC989020bjd> it = c988430big.a.iterator();
            while (it.hasNext()) {
                it.next().handlePauseP(new C1690660tzJ(1, 2, 0));
            }
        }
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        Keva.getRepo(NearbyC2LynxCardPreloadManager.LJIIIZ).storeLong(NearbyC2LynxCardPreloadManager.LJIIJ, System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018f  */
    @Override // X.C1B2O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePageResume(boolean r16) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment.handlePageResume(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        LaunchParams launchParams;
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        super.onCreate(bundle);
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
        C981160bWx c981160bWx = null;
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LJJJJJL;
        } else {
            str = null;
        }
        int i = C0GAI.LIZ[this.f7938m.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1008860cFd.LJIILL(this, "a2552.b834745", str);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C1008860cFd.LJIILL(this, "a2552.b735718", str);
            }
        } else {
            C1008860cFd.LJIILL(this, "a2552.b809975", str);
        }
        if (C013V.LIZ) {
            C1GPI.LIZ();
        }
        Bundle arguments = getArguments();
        if (arguments == null || (launchParams = (LaunchParams) arguments.getParcelable("nearby_c2_launch_params")) == null) {
            launchParams = new LaunchParams(0);
        }
        KV(launchParams.a);
        C988480bil c988480bil = new C988480bil();
        c988480bil.LIZ = this.C2;
        c988480bil.LIZIZ = SV();
        c988480bil.LIZLLL = this.p;
        c988480bil.LIZJ = (CommonResourceAbility) this.f9266J.getValue();
        c988480bil.LJ = FV().LIZLLL().LIZ();
        c988480bil.LJFF = HV();
        c988480bil.LJI = new ALambdaS854S0100000_23(this, 316);
        C988310biU c988310biU = new C988310biU(this, launchParams.a, RV(), c988480bil);
        this.N = new C981160bWx(launchParams.a, this, RV(), FV(), HV(), EV(), c988310biU, this);
        C981140bWv c981140bWv = new C981140bWv(c988310biU, this);
        this.P = c981140bWv;
        C988300biT c988300biT = new C988300biT(c981140bWv);
        this.f9267O = c988300biT;
        c988300biT.onCreate();
        C987930bhs c987930bhs = (C987930bhs) this.g1.getValue();
        C981140bWv c2Context = this.P;
        if (c2Context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
            c2Context = null;
        }
        boolean zLJ = FV().LIZJ().LJ();
        c987930bhs.getClass();
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        c987930bhs.c = c2Context;
        C988020bi1 c988020bi1 = new C988020bi1(c2Context.getPageType());
        c987930bhs.d = c988020bi1;
        c988020bi1.LIZ = zLJ;
        c987930bhs.e = new C987950bhu(c2Context.getPageType());
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (mutableLiveData = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).g) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C1002590c5W.LIZ(this.f7938m).register(this);
        C981160bWx c981160bWx2 = this.N;
        if (c981160bWx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx2 = null;
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(c981160bWx2.LIZ);
        if (nearbyUndertakePerfOptManagerLIZ != null) {
            C981140bWv c981140bWv2 = this.P;
            if (c981140bWv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextAdapter");
                c981140bWv2 = null;
            }
            nearbyUndertakePerfOptManagerLIZ.LJFF(c981140bWv2);
            nearbyUndertakePerfOptManagerLIZ.LJ();
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        C981160bWx c981160bWx3 = this.N;
        if (c981160bWx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx3 = null;
        }
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(c981160bWx3.LIZ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LJJJJJ(HV().getHasTriggerFeedStyleSwitch());
        }
        C972830bJW<CommonDialogPerfManager> c972830bJW2 = CommonDialogPerfManager.LJFF;
        C981160bWx c981160bWx4 = this.N;
        if (c981160bWx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx4 = null;
        }
        CommonDialogPerfManager commonDialogPerfManagerLIZ = C973570bKi.LIZ(c981160bWx4.LIZ);
        if (commonDialogPerfManagerLIZ != null && commonDialogPerfManagerLIZ.LIZ <= 0) {
            commonDialogPerfManagerLIZ.LIZ = System.currentTimeMillis();
        }
        C981160bWx c981160bWx5 = this.N;
        if (c981160bWx5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx5 = null;
        }
        if (c981160bWx5.LIZ == NearbyPageType.TAB_GROUP_BUY) {
            C990220blZ.LIZIZ(this);
            PreloadDiamondTask.a.getClass();
            PreloadDiamondTask.f = true;
        }
        fj().LJII(NearbyDiamondVM.class, this);
        C976970bQC c976970bQC = new C976970bQC(this.f7938m);
        AccountProxyService.get().userService().addUserChangeListener(c976970bQC);
        this.L0 = c976970bQC;
        C1002580c5V c1002580c5V = C1002580c5V.LIZIZ;
        C981160bWx c981160bWx6 = this.N;
        if (c981160bWx6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            c981160bWx6 = null;
        }
        if (c1002580c5V.LIZ(c981160bWx6.LIZ).LIZIZ()) {
            C981160bWx c981160bWx7 = this.N;
            if (c981160bWx7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("c2Context");
            } else {
                c981160bWx = c981160bWx7;
            }
            this.U = new LifeGrouponPinTopDelegate(c981160bWx.LIZ, this, HV(), (CommonResourceAbility) this.f9266J.getValue());
        }
        this.K.bB0(this.L);
        this.F.LIZJ();
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        NearbyC2LynxCardPreloadManager.LJII(this, this.f7938m);
        if (getContext() != null) {
            C990190blW.LIZLLL.LJIIIIZZ(this, this.f7938m);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment, X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        String str3;
        String str4;
        String str5;
        C980510bVu c980510bVu = new C980510bVu();
        c980510bVu.LIZ = str;
        c980510bVu.LIZIZ = str2;
        String str6 = null;
        if (isAdded()) {
            NearbyDiamondVM nearbyDiamondVM = this.Z;
            if (nearbyDiamondVM != null) {
                nearbyDiamondVM.q = c980510bVu;
            }
            this.b1.LIZIZ = c980510bVu;
            this.H2 = null;
        } else {
            this.H2 = c980510bVu;
        }
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.f7938m);
        String str7 = "";
        if (nearbyEnterStatusHelperLIZ != null) {
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            nearbyEnterStatusHelperLIZ.LIZIZ = str4;
            if (str2 == null) {
                str5 = "";
            } else {
                str5 = str2;
            }
            nearbyEnterStatusHelperLIZ.LIZJ = str5;
        }
        NearbyPageType nearbyPageType = this.f7938m;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
        if (nearbyPageType == nearbyPageType2) {
            C998990bzi.LIZIZ(false);
        }
        if (C989900bl3.LJIILJJIL(this.f7938m)) {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.f7938m);
            if (c993790brKLJIIL != null) {
                str6 = c993790brKLJIIL.LJJJJJL;
            }
            BtmSDK.INSTANCE.updateBtmPage(this, str6);
        }
        HashMap<String, Object> map = new HashMap<>();
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_method", str2);
        map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.f7938m));
        C988560bit c988560bit = this.b2;
        if (c988560bit != null) {
            c988560bit.gl1(C979750bUg.LJIIJ(this.f7938m), map, SessionParamsType.TRACK_PARAMS);
        }
        if (this.f7938m == nearbyPageType2) {
            final JSONObject jSONObject = new JSONObject();
            try {
                C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.f7938m);
                if (nearbyMobCommonManagerLIZ != null && (str3 = nearbyMobCommonManagerLIZ.LJFF) != null) {
                    str7 = str3;
                }
                Result.m1866constructorimpl(jSONObject.put("enter_homepage_fresh_id", str7));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con.c2.NearbyC2Fragment", "sendFreshId", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            InterfaceC978770bT6 interfaceC978770bT6 = new InterfaceC978770bT6(jSONObject) { // from class: X.0bkM
                public final Object LIZ;

                @Override // X.InterfaceC978770bT6
                public final String getName() {
                    return "triggerEnterHomepageFresh";
                }

                @Override // X.InterfaceC978770bT6
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            };
            InterfaceC988390bic<C988960bjX, C979940bUz> interfaceC988390bic = this.C;
            if (interfaceC988390bic != null) {
                interfaceC988390bic.LJIIIZ(interfaceC978770bT6);
            }
        }
        this.F.getClass();
        C979390bU6.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04fb A[LOOP:0: B:214:0x04f5->B:216:0x04fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0536 A[PHI: r5
      0x0536: PHI (r5v3 boolean) = (r5v2 boolean), (r5v5 boolean), (r5v5 boolean) binds: [B:229:0x0532, B:140:0x03be, B:142:0x03c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0584  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NV(android.view.View r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment.NV(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLJIIIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C988300biT c988300biT = this.f9267O;
        if (c988300biT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyC2RootComponent");
            c988300biT = null;
        }
        c988300biT.onCreateView(inflater, viewGroup, bundle);
        C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
        if (NearbyC2MultiTabOptExperiment.LJ(this.f7938m) && (viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d2689, getContext(), "homepage_groupon")) != null) {
            return viewLJIIIZ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2689, viewGroup, false);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (i != 1) {
            if (i != 3) {
                return;
            }
        } else {
            InterfaceC980900bWX interfaceC980900bWX = this.E;
            if (interfaceC980900bWX != null) {
                interfaceC980900bWX.showLoading();
            }
        }
        Keva keva = C1003980c7l.LIZ;
        NearbyPageType pageType = this.f7938m;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJIIIIZZ = null;
        }
        C989900bl3.LJIILL(this.f7938m);
        onRefresh(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508));
    }
}
