package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC1330370kcC;
import X.AbstractC916920ZrL;
import X.AbstractC925730a5Y;
import X.C0ZO6;
import X.C0ZTJ;
import X.C0ZVG;
import X.C1318760kJT;
import X.C146D;
import X.C1573030qva;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1679860tht;
import X.C195J;
import X.C197Q;
import X.C197S;
import X.C215235195a;
import X.C215293197g;
import X.C787810Uoa;
import X.C790720UtH;
import X.C904540ZTt;
import X.C908190ZdG;
import X.C916660Zqv;
import X.C916910ZrK;
import X.C920120ZwV;
import X.C922050Zzc;
import X.C925080a4V;
import X.C929060aAv;
import X.C929070aAw;
import X.C929080aAx;
import X.C929170aB6;
import X.C929190aB8;
import X.C929260aBF;
import X.C951690alQ;
import X.C951760alX;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC787820Uob;
import X.InterfaceC921980ZzV;
import X.InterfaceC929120aB1;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.LiveAdPreviewNotShowAdWidgetAB;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.pitaya.cep.AdCepServiceImpl;
import com.ss.android.ugc.aweme.commercialize.pitaya.cep.IAdCepService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FeedSlideSource;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveBottomBarWidget;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveWebCardWidget;
import com.ss.android.ugc.aweme.experiment.AdComponentViewLeakFixV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.ab.FeedAdCardAdaptMuteModeAb;
import com.ss.android.ugc.aweme.live_ad.ab.FeedPreviewLoadOptimizeAB;
import com.ss.android.ugc.aweme.local_test.services.ad.info.IAdInfoVisualService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewAdWidget extends AbstractC925730a5Y {
    public final IAdSupportService A = LiveAdSupportService.LJIJ();
    public final ILiveAdService B;
    public final ILiveAdOuterService C;
    public final List<AbstractC1330370kcC> D;
    public C195J E;
    public final TransmitHandler F;
    public final Lazy G;
    public final HashMap<String, Integer> H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10148J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f10149O;
    public final Lazy P;
    public final C790720UtH Q;
    public final AObjectS160S0100000_22 R;
    public final AObjectS160S0100000_22 S;
    public View o;
    public View p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public View f10150t;
    public boolean u;
    public boolean v;
    public Aweme w;
    public boolean x;
    public C0ZVG y;
    public C908190ZdG z;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewAdWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        yi(false);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        yi(true);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C787810Uoa.LJII(this.Q);
    }

    public final C1673740tY1 ui() {
        return (C1673740tY1) this.f10148J.getValue();
    }

    public final C146D vi() {
        return (C146D) this.L.getValue();
    }

    public final Fragment xi() {
        return (Fragment) this.G.getValue();
    }

    public final long wi() {
        long jCurrentTimeMillis = System.currentTimeMillis() - Eh().T;
        if (jCurrentTimeMillis < 0) {
            return 0L;
        }
        return jCurrentTimeMillis;
    }

    public final void zi() {
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null && c916910ZrK.g) {
            VHWidget.si(this, C916660Zqv.class, C925080a4V.LIZ, 4);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C1673830tYA<Boolean> c1673830tYA;
        super.Yh();
        C929060aAv c929060aAv = (C929060aAv) this.K.getValue();
        if (c929060aAv != null && (c1673830tYA = c929060aAv.c) != null) {
            Boolean value = c1673830tYA.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1673830tYA.setValue(bool);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        C1673830tYA<Boolean> c1673830tYA;
        super.Zh();
        C929060aAv c929060aAv = (C929060aAv) this.K.getValue();
        if (c929060aAv != null && (c1673830tYA = c929060aAv.c) != null) {
            Boolean value = c1673830tYA.getValue();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1673830tYA.setValue(bool);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C1673830tYA<Boolean> c1673830tYA;
        C920120ZwV c920120ZwV;
        WidgetManager widgetManager;
        Iterator it = ((ArrayList) this.D).iterator();
        while (it.hasNext()) {
            AbstractC1330370kcC abstractC1330370kcC = (AbstractC1330370kcC) it.next();
            VHPreviewContext vHPreviewContextEh = Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (widgetManager = c920120ZwV.V1) != null) {
                widgetManager.unBind(abstractC1330370kcC);
            }
        }
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.b) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null) {
            c916910ZrK.g = false;
        }
        ((ArrayList) this.D).clear();
        this.x = false;
        C787810Uoa.LJII(this.Q);
        IAdCepService iAdCepServiceLIZJ = AdCepServiceImpl.LIZJ();
        if (iAdCepServiceLIZJ != null) {
            iAdCepServiceLIZJ.LIZIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        Unit unit;
        C1673830tYA<C215235195a> c1673830tYA;
        C1673830tYA<C215235195a> c1673830tYA2;
        super.unLoad();
        if (((Boolean) AdComponentViewLeakFixV2.LIZ.getValue()).booleanValue()) {
            try {
                C195J c195j = this.E;
                if (c195j != null && (c1673830tYA2 = c195j.i) != null) {
                    c1673830tYA2.removeObserver(this.R);
                }
                C195J c195j2 = this.E;
                if (c195j2 != null && (c1673830tYA = c195j2.l) != null) {
                    c1673830tYA.removeObserver(this.S);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.liv473", "unLoad", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0UtH] */
    public LivePreviewAdWidget() {
        ILiveAdService iLiveAdService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null) {
            iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class);
        } else {
            iLiveAdService = null;
        }
        this.B = iLiveAdService;
        this.C = LiveAdOuterService.LJIIL();
        this.D = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePreviewAdWidget_<init>_handler");
        this.F = transmitHandler;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 702));
        this.H = new HashMap<>();
        this.f10148J = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 696));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 697));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 700));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 701));
        this.f10149O = ((Boolean) FeedAdCardAdaptMuteModeAb.LIZ.getValue()).booleanValue();
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 699));
        this.Q = new InterfaceC787820Uob() { // from class: X.0UtH
            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "LivePreviewAdWidget$convertPageLifecycle$1_onEnterConvertPage");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.0fOD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC929120aB1 interfaceC929120aB1;
                        if (PendantConfigImpl.LIZ().isTopViewPendant()) {
                            IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchTopView");
                            if ((iPendantLIZ instanceof InterfaceC929120aB1) && (interfaceC929120aB1 = (InterfaceC929120aB1) iPendantLIZ) != null) {
                                interfaceC929120aB1.LJJLIIJ();
                                interfaceC929120aB1.startPendantCount();
                            }
                        }
                    }
                }, 500L);
            }
        };
        this.R = new AObjectS160S0100000_22(this, 228);
        this.S = new AObjectS160S0100000_22(this, 229);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        ILiveAdService iLiveAdService;
        C1673830tYA<Boolean> c1673830tYA;
        C920120ZwV c920120ZwV;
        C1318760kJT c1318760kJT;
        super.hi();
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (c1318760kJT = c920120ZwV.T1) != null) {
            c1318760kJT.bl1(null, "ad_feed_on_page_unselected");
        }
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.d) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
        if (this.x && Eh().ql1().getValue().booleanValue()) {
            this.A.LJIILLIIL(this.context, this.w, Long.valueOf(wi()), "break", "");
        }
        if (AppContextManager.INSTANCE.isDouyinLite() && CommonAdDataBaseUtils.LJJLIIIJLJLI(this.w)) {
            SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.SLIDE);
            ALog.i("alreadyTopViewSlipAway", "LivePreviewAdWidget onViewHolderUnSelect(), post SLIDE");
        }
        LiveAdSupportService.LJIJ().LIZJ(hashCode());
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.s;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        Aweme aweme = this.w;
        if (aweme != null && aweme.isAd() && (iLiveAdService = this.B) != null) {
            iLiveAdService.clearAdParamsInLiveContainer();
        }
        zi();
        this.x = false;
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null) {
            c916910ZrK.g = false;
        }
        C787810Uoa.LJII(((C929080aAx) this.P.getValue()).LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        InterfaceC1616790s4A<AbstractC916920ZrL> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        C1673830tYA<C215235195a> c1673830tYA;
        C1673830tYA<C215235195a> c1673830tYA2;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe3;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe4;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe5;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe6;
        int i;
        super.Wh();
        this.y = (C0ZVG) Nh(C0ZVG.class);
        this.z = (C908190ZdG) Nh(C908190ZdG.class);
        ViewGroup viewGroup4 = this.containerView;
        C195J c195j = null;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.q1z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.j8a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup6 = this.containerView;
        if (viewGroup6 != null) {
            viewGroup = (ViewGroup) viewGroup6.findViewWithTag(Integer.valueOf(R.id.xr));
        } else {
            viewGroup = null;
        }
        this.q = viewGroup;
        ViewGroup viewGroup7 = this.containerView;
        if (viewGroup7 != null) {
            if (this.f10149O) {
                i = R.id.b4v;
            } else {
                i = R.id.b4u;
            }
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, i);
        } else {
            viewGroup2 = null;
        }
        this.r = viewGroup2;
        ViewGroup viewGroup8 = this.containerView;
        if (viewGroup8 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.za);
        } else {
            viewGroup3 = null;
        }
        this.s = viewGroup3;
        ViewGroup viewGroup9 = this.containerView;
        if (viewGroup9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.uic);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.f10150t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C0ZVG c0zvg = this.y;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent4 = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe6 = publishSubjectOnEvent4.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 395), 153))) != null) {
            autoDispose(disposableSubscribe6);
        }
        C0ZVG c0zvg2 = this.y;
        if (c0zvg2 != null && (interfaceC1616790s4ACl1 = c0zvg2.cl1()) != null && (publishSubjectOnEvent3 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe5 = publishSubjectOnEvent3.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 396), 153))) != null) {
            autoDispose(disposableSubscribe5);
        }
        Disposable disposableSubscribe7 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 397), 153));
        if (disposableSubscribe7 != null) {
            autoDispose(disposableSubscribe7);
        }
        boolean z = Eh() instanceof C920120ZwV;
        C908190ZdG c908190ZdG = this.z;
        if (c908190ZdG != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) c908190ZdG.f.LIZ(c908190ZdG, C908190ZdG.l[4])) != null && (observableOnValueChanged2 = interfaceC1162704Zy2.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 399), 153))) != null) {
            autoDispose(disposableSubscribe4);
        }
        C908190ZdG c908190ZdG2 = this.z;
        if (c908190ZdG2 != null && (interfaceC1616790s4AAl1 = c908190ZdG2.al1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 400), 153))) != null) {
            autoDispose(disposableSubscribe3);
        }
        C908190ZdG c908190ZdG3 = this.z;
        if (c908190ZdG3 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c908190ZdG3.b.LIZ(c908190ZdG3, C908190ZdG.l[0])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 401), 153))) != null) {
            autoDispose(disposableSubscribe2);
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(Eh().z, null, true);
        if (viewModelProviderLIZ != null) {
            c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
        }
        this.E = c195j;
        Fragment fragment = Eh().z;
        if (fragment != null) {
            C195J c195j2 = this.E;
            if (c195j2 != null && (c1673830tYA2 = c195j2.i) != null) {
                c1673830tYA2.observe(fragment, this.R, false);
            }
            C195J c195j3 = this.E;
            if (c195j3 != null && (c1673830tYA = c195j3.l) != null) {
                c1673830tYA.observe(fragment, this.S, false);
            }
        }
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0a9b
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "LivePreviewAdWidget";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                C1673830tYA<Boolean> c1673830tYA3;
                Intrinsics.checkNotNullParameter(params, "params");
                C929060aAv c929060aAv = (C929060aAv) this.LIZ.K.getValue();
                if (c929060aAv != null && (c1673830tYA3 = c929060aAv.c) != null && Intrinsics.areEqual(c1673830tYA3.getValue(), Boolean.TRUE)) {
                    c1673830tYA3.setValue(Boolean.FALSE);
                }
            }
        });
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null && (interfaceC1616790s4AZk1 = c916910ZrK.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 398), 153))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() throws JSONException {
        String aid;
        int iIntValue;
        boolean z;
        int iIntValue2;
        boolean z2;
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        String str2;
        Room roomLIZ;
        String idStr;
        C920120ZwV c920120ZwV;
        C1318760kJT c1318760kJT;
        C922050Zzc unRecyclableData;
        C1673830tYA<C951760alX> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.gi();
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA2 = c1673740tY1Ui.d) != null) {
            c1673830tYA2.setValue(Boolean.TRUE);
        }
        Aweme aweme = vi().getAweme();
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        HashMap<String, Integer> map = this.H;
        Integer num = map.get(aid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(aid, Integer.valueOf(iIntValue + 1));
        this.I++;
        Integer num2 = this.H.get(aid);
        if (num2 != null && num2.intValue() > 1) {
            z = true;
        } else {
            z = false;
        }
        C1673740tY1 c1673740tY1Ui2 = ui();
        if (c1673740tY1Ui2 != null && (c1673830tYA = c1673740tY1Ui2.v) != null) {
            FeedSlideSource feedSlideSource = FeedSlideSource.LIZ;
            int pageType = vi().getPageType();
            feedSlideSource.getClass();
            FeedSlideSource.LIZ(pageType);
            c1673830tYA.setValue(new C951760alX(aid, z));
        }
        FeedSlideSource feedSlideSource2 = FeedSlideSource.LIZ;
        int pageType2 = vi().getPageType();
        Integer num3 = Eh().n;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        feedSlideSource2.getClass();
        FeedSlideSource.LIZIZ(pageType2, iIntValue2);
        Aweme aweme2 = this.w;
        if (aweme2 != null && aweme2.isAd()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            IAdInfoVisualService iAdInfoVisualService = (IAdInfoVisualService) ServiceManager.get().getService(IAdInfoVisualService.class);
            if (iAdInfoVisualService != null) {
                iAdInfoVisualService.setAdInfo(AwemeRawAdExtensions.LIZIZ(this.w), null, null);
            }
        } else {
            IAdInfoVisualService iAdInfoVisualService2 = (IAdInfoVisualService) ServiceManager.get().getService(IAdInfoVisualService.class);
            if (iAdInfoVisualService2 != null) {
                iAdInfoVisualService2.clearAdInfo();
            }
        }
        this.x = true;
        this.u = true;
        if (!AppContextManager.INSTANCE.isDouyinLite() || !CommonAdDataBaseUtils.LJJLIIIJLJLI(this.w) || this.w == null) {
            str = "";
        } else {
            ISplashServiceV2 splashServiceV2 = SplashAdServices.getSplashServiceV2();
            Aweme aweme3 = this.w;
            Intrinsics.checkNotNull(aweme3);
            splashServiceV2.LJIIIIZZ(vi().getRootView(), xi(), aweme3);
            str = "splash";
        }
        if (AdDataBaseUtilsImpl.LIZ().LJIILJJIL(this.w) && (unRecyclableData = getUnRecyclableData()) != null && unRecyclableData.LJI) {
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if (unRecyclableData2 != null) {
                unRecyclableData2.LJI = false;
            }
        } else if (C1679860tht.LJI) {
            C1679860tht.LJI = false;
        } else {
            this.A.LJIILLIIL(this.context, this.w, 0L, "show", str);
        }
        AdCardServiceImpl.LIZ().onLiveViewHolderSelected();
        if (!Eh().ql1().getValue().booleanValue()) {
            this.A.LJIILLIIL(this.context, this.w, 0L, "live_show_failed", "");
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (c1318760kJT = c920120ZwV.T1) != null) {
            c1318760kJT.bl1(null, "ad_feed_on_page_selected");
        }
        LiveAdSupportService.LJIJ().LJ(this.w);
        Aweme aweme4 = this.w;
        if (aweme4 != null && aweme4.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.w)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creative_id", awemeRawAdLIZIZ.getCreativeId());
            jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
            if (CommonAdDataBaseUtils.LJJJJL(this.w) && !CommonAdDataBaseUtils.LJJJJLI(this.w)) {
                str2 = "dou_plus";
            } else {
                str2 = "effective_ad";
            }
            jSONObject.put("is_other_channel", str2);
            jSONObject.put("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.w));
            ILiveAdService iLiveAdService = this.B;
            if (iLiveAdService != null) {
                String str4 = Eh().j;
                Aweme aweme5 = this.w;
                if (aweme5 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme5)) != null && (idStr = roomLIZ.getIdStr()) != null) {
                    str3 = idStr;
                }
                iLiveAdService.putAdParamsToLiveContainer(jSONObject, str4, str3);
            }
        }
        View view = this.N;
        if (view != null) {
            AdViewTagService.LIZJ().LIZIZ(view, this.w, "feed_live_card", null);
        }
        C787810Uoa.LJFF(((C929080aAx) this.P.getValue()).LIZ, ArraysKt___ArraysKt.toList(ConvertPageType.values()));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.Uh(i);
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.g) != null) {
            c1673830tYA.setValue(new C929260aBF(true, 1));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.Sh(i);
        LiveAdSupportService.LJIJ().LIZJ(hashCode());
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.g) != null) {
            c1673830tYA.setValue(new C929260aBF(false, 1));
        }
    }

    public final void yi(boolean z) {
        Aweme aweme;
        if (AppContextManager.INSTANCE.isDouyinLite() && CommonAdDataBaseUtils.LJJLIIIJLJLI(this.w) && (aweme = this.w) != null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            splashAdLogger.d("LivePreviewAdWidget", "onTopViewFirstFrame begin startOrStop inspire " + z + ",aid " + this.w + "?.aid, isAd " + aweme.isAd() + ",isBiddingSplashAd " + CommonAdDataBaseUtils.LJJJIL(aweme));
            if (aweme.isAd() && CommonAdDataBaseUtils.LJJJIL(aweme)) {
                IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchTopView");
                if (iPendantLIZ instanceof InterfaceC929120aB1) {
                    String str = "";
                    try {
                        if (z) {
                            splashAdLogger.d("LivePreviewAdWidget", "onTopViewFirstFrame start inspire");
                            InterfaceC929120aB1 interfaceC929120aB1 = (InterfaceC929120aB1) iPendantLIZ;
                            String aid = aweme.getAid();
                            if (aid != null) {
                                str = aid;
                            }
                            interfaceC929120aB1.LLLLLIL(str);
                            return;
                        }
                        splashAdLogger.d("LivePreviewAdWidget", "onTopViewFirstFrame stop inspire");
                        InterfaceC929120aB1 interfaceC929120aB12 = (InterfaceC929120aB1) iPendantLIZ;
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str = aid2;
                        }
                        interfaceC929120aB12.LLLIIL(str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv473", "ins6lau", "java/lang/Exception", ProfileManager.VERSION);
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                        StringBuilder sb = new StringBuilder("error ");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        sb.append(Unit.INSTANCE);
                        splashAdLogger2.d("LivePreviewAdWidget", sb.toString());
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        ILiveService liveService;
        C920120ZwV c920120ZwV;
        WidgetManager widgetManager;
        C920120ZwV c920120ZwV2;
        WidgetManager widgetManager2;
        C920120ZwV c920120ZwV3;
        WidgetManager widgetManager3;
        C920120ZwV c920120ZwV4;
        WidgetManager widgetManager4;
        AwemeRawAd awemeRawAdLIZIZ;
        C0ZTJ strategyOuterService;
        AwemeRawAd awemeRawAdLIZIZ2;
        BaseAdFeedLifecycleDispatcher baseAdFeedLifecycleDispatcher;
        C920120ZwV c920120ZwV5;
        C1318760kJT c1318760kJT;
        C1673830tYA<Boolean> c1673830tYA;
        C1573030qva c1573030qva;
        C1673830tYA<C146D> c1673830tYA2;
        C920120ZwV c920120ZwV6;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV6 = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV6.x2;
        } else {
            aweme = null;
        }
        this.w = aweme;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(xi(), null, true);
        if (viewModelProviderLIZ != null && (c1573030qva = (C1573030qva) viewModelProviderLIZ.get(C1573030qva.class)) != null && (c1673830tYA2 = c1573030qva.a) != null) {
            c1673830tYA2.setValue(vi());
        }
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.b) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
        int adxCoinCoolSec = 0;
        this.I = 0;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if ((!appContextManager.isDouyinLite() || !CommonAdDataBaseUtils.LJJLIIIJLJLI(this.w)) && !this.A.LJFF() && !((Boolean) LiveAdPreviewNotShowAdWidgetAB.LIZ.getValue()).booleanValue() && ((liveService = TTLiveService.getLiveService()) == null || (strategyOuterService = liveService.getStrategyOuterService()) == null || !((Boolean) strategyOuterService.LJFF("live_ad_preview_not_show_ad_widget", Boolean.FALSE, true, true)).booleanValue())) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.w);
            if (awemeRawAdLIZIZ3 == null || awemeRawAdLIZIZ3.adData == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.w)) == null || awemeRawAdLIZIZ.styleTemplate == null) {
                AdFeedLiveBottomBarWidget adFeedLiveBottomBarWidgetLJI = this.A.LJI(vi());
                ((ArrayList) this.D).add(adFeedLiveBottomBarWidgetLJI);
                VHPreviewContext vHPreviewContextEh2 = Eh();
                if ((vHPreviewContextEh2 instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContextEh2) != null && (widgetManager2 = c920120ZwV2.V1) != null) {
                    widgetManager2.bind(this.r, adFeedLiveBottomBarWidgetLJI);
                }
                this.N = this.r;
                AdFeedLiveWebCardWidget adFeedLiveWebCardWidgetLJIILJJIL = this.A.LJIILJJIL(vi());
                ((ArrayList) this.D).add(adFeedLiveWebCardWidgetLJIILJJIL);
                VHPreviewContext vHPreviewContextEh3 = Eh();
                if ((vHPreviewContextEh3 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh3) != null && (widgetManager = c920120ZwV.V1) != null) {
                    widgetManager.bind(this.s, adFeedLiveWebCardWidgetLJIILJJIL);
                }
                this.N = this.s;
            }
            C197Q adPopupPageWidget = this.A.getAdPopupPageWidget();
            ((ArrayList) this.D).add(adPopupPageWidget);
            VHPreviewContext vHPreviewContextEh4 = Eh();
            if ((vHPreviewContextEh4 instanceof C920120ZwV) && (c920120ZwV4 = (C920120ZwV) vHPreviewContextEh4) != null && (widgetManager4 = c920120ZwV4.V1) != null) {
                widgetManager4.bind((View) null, adPopupPageWidget);
            }
            C197S c197sLIZLLL = C215293197g.LIZIZ.LJIILLIIL().LIZLLL(new C929070aAw(new ALambdaS906S0100000_22(this, 393)));
            ((ArrayList) this.D).add(c197sLIZLLL);
            VHPreviewContext vHPreviewContextEh5 = Eh();
            if ((vHPreviewContextEh5 instanceof C920120ZwV) && (c920120ZwV3 = (C920120ZwV) vHPreviewContextEh5) != null && (widgetManager3 = c920120ZwV3.V1) != null) {
                widgetManager3.bind(this.q, c197sLIZLLL);
            }
        }
        VHPreviewContext vHPreviewContextEh6 = Eh();
        if ((vHPreviewContextEh6 instanceof C920120ZwV) && (c920120ZwV5 = (C920120ZwV) vHPreviewContextEh6) != null && (c1318760kJT = c920120ZwV5.T1) != null) {
            C929190aB8<C929170aB6> c929190aB8 = new C929190aB8<C929170aB6>() { // from class: X.0aB7
                {
                    new C929170aB6();
                }
            };
            c929190aB8.LIZ(new ALambdaS906S0100000_22(this, 394));
            c1318760kJT.bl1(c929190aB8.LIZ, "ad_feed_video_params");
        }
        if (appContextManager.isDouyinLite()) {
            View view = this.o;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            View view2 = this.f10150t;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            if (room != null && (baseAdFeedLifecycleDispatcher = (BaseAdFeedLifecycleDispatcher) this.M.getValue()) != null) {
                baseAdFeedLifecycleDispatcher.LJJIIZ();
            }
        }
        if (C904540ZTt.LIZ) {
            View view3 = this.p;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            View view4 = this.p;
            if (view4 != null) {
                view4.setAlpha(C904540ZTt.LIZ());
            }
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.w);
        if (awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.isAdxCoinLiveAd()) {
            Aweme aweme2 = this.w;
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                adxCoinCoolSec = awemeRawAdLIZIZ2.getAdxCoinCoolSec();
            }
            this.C.LJFF(adxCoinCoolSec * 1000);
        }
        Aweme aweme3 = this.w;
        if (aweme3 != null && AwemeRawAdExtensions.LIZIZ(aweme3) != null) {
            C787810Uoa.LJFF(this.Q, CollectionsKt__CollectionsJVMKt.listOf(ConvertPageType.LIVE_PAGE));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Aweme aweme4 = this.w;
        IAdCepService iAdCepServiceLIZJ = AdCepServiceImpl.LIZJ();
        if (iAdCepServiceLIZJ != null) {
            iAdCepServiceLIZJ.LIZ(aweme4);
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        Aweme aweme;
        if (!FeedPreviewLoadOptimizeAB.LIZ() || ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null && (aweme = c920120ZwV.x2) != null && aweme.isAd())) {
            return true;
        }
        return false;
    }
}
