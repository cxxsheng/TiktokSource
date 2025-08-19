package com.ss.android.ugc.aweme.feed.widget.entertip;

import X.AbstractC916920ZrL;
import X.AbstractC925730a5Y;
import X.C157300cC;
import X.C916910ZrK;
import X.C920120ZwV;
import X.C920540ZxB;
import X.C924560a3f;
import X.C924620a3l;
import X.C924660a3p;
import X.InterfaceC1616790s4A;
import X.InterfaceC920450Zx2;
import X.InterfaceC920470Zx4;
import X.InterfaceC920480Zx5;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOptV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideAutoEnterCancelView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewGuideTipWidget extends AbstractC925730a5Y {
    public LiveGuideAutoEnterCancelView o;
    public ViewGroup p;
    public LivePreviewAutoEnterTrigger q;
    public InterfaceC920450Zx2 r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10184t = LazyKt__LazyJVMKt.lazy((LivePreviewGuideTipWidget$enableOptAnim$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.widget.entertip.LivePreviewGuideTipWidget$enableOptAnim$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(C157300cC.LIZ);
        }
    });

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2224;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewGuideTipWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_z_res_0x7f0a6595;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        InterfaceC920450Zx2 interfaceC920450Zx2 = this.r;
        if (interfaceC920450Zx2 != null) {
            interfaceC920450Zx2.reset();
        }
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger = this.q;
        if (livePreviewAutoEnterTrigger != null) {
            livePreviewAutoEnterTrigger.LIZJ(false);
        }
    }

    public final boolean ui() {
        return ((Boolean) this.f10184t.getValue()).booleanValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        InterfaceC920450Zx2 interfaceC920450Zx2;
        super.Yh();
        if (ui() && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        InterfaceC920450Zx2 interfaceC920450Zx2;
        super.gi();
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null) {
            c916910ZrK.f = false;
        }
        if (ui() && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        InterfaceC920450Zx2 interfaceC920450Zx2;
        super.hi();
        if (ui() && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger = this.q;
        if (livePreviewAutoEnterTrigger != null) {
            EventBusWrapper.unregister(livePreviewAutoEnterTrigger);
            livePreviewAutoEnterTrigger.LIZ("detach");
            livePreviewAutoEnterTrigger.LJ.dispose();
            livePreviewAutoEnterTrigger.LIZJ = null;
            livePreviewAutoEnterTrigger.LIZLLL = null;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView = this.o;
        if (liveGuideAutoEnterCancelView != null) {
            liveGuideAutoEnterCancelView.LIZ(0L);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        ViewGroup viewGroup;
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView;
        View view;
        InterfaceC1616790s4A<AbstractC916920ZrL> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.containerView;
        InterfaceC920450Zx2 c924560a3f = null;
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kd__res_0x7f0a46c2);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            liveGuideAutoEnterCancelView = (LiveGuideAutoEnterCancelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.kea);
        } else {
            liveGuideAutoEnterCancelView = null;
        }
        this.o = liveGuideAutoEnterCancelView;
        Context context = this.context;
        if (context != null) {
            List<String> list = LiveAutoEnterUtils.LIZ;
            int iLJ = LiveAutoEnterUtils.LIZ(Eh(), this.s).LJ();
            if (iLJ != 1) {
                if (iLJ != 2) {
                    if (iLJ == 3) {
                        c924560a3f = new C924620a3l(context);
                    }
                } else {
                    c924560a3f = new C924660a3p(context);
                }
            } else {
                c924560a3f = new C924560a3f(context);
            }
            ViewGroup viewGroup5 = this.p;
            if (viewGroup5 != null) {
                viewGroup5.addView(c924560a3f.getView());
            }
        }
        this.r = c924560a3f;
        Disposable disposableSubscribe2 = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 515), 191));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null && (interfaceC1616790s4AZk1 = c916910ZrK.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 516), 191))) != null) {
            autoDispose(disposableSubscribe);
        }
        InterfaceC920450Zx2 interfaceC920450Zx2 = this.r;
        if (interfaceC920450Zx2 != null && (view = interfaceC920450Zx2.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS59S0100000_22(this, 38));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        InterfaceC920450Zx2 interfaceC920450Zx2;
        super.Sh(i);
        if (ui() && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        LottieAnimationView animView;
        InterfaceC920450Zx2 interfaceC920450Zx2;
        LottieAnimationView animView2;
        super.Th(i);
        InterfaceC920450Zx2 interfaceC920450Zx22 = this.r;
        if (interfaceC920450Zx22 != null && (animView = interfaceC920450Zx22.getAnimView()) != null && animView.isAnimating() && LivePreviewFluencyOptV2.LIZ() && (interfaceC920450Zx2 = this.r) != null && (animView2 = interfaceC920450Zx2.getAnimView()) != null) {
            animView2.pauseAnimation();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        InterfaceC920450Zx2 interfaceC920450Zx2;
        super.Uh(i);
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null) {
            c916910ZrK.f = false;
        }
        if (ui() && Eh().c && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.LIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        LottieAnimationView animView;
        InterfaceC920450Zx2 interfaceC920450Zx2;
        LottieAnimationView animView2;
        super.Vh(i);
        InterfaceC920450Zx2 interfaceC920450Zx22 = this.r;
        if (interfaceC920450Zx22 != null && (animView = interfaceC920450Zx22.getAnimView()) != null && !animView.isAnimating() && Eh().c && LivePreviewFluencyOptV2.LIZ() && (interfaceC920450Zx2 = this.r) != null && (animView2 = interfaceC920450Zx2.getAnimView()) != null) {
            animView2.resumeAnimation();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        InterfaceC920470Zx4 interfaceC920470Zx4;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        ImageModel icon;
        List<String> urls;
        String str;
        InterfaceC920450Zx2 interfaceC920450Zx2;
        InterfaceC920450Zx2 interfaceC920450Zx22;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.s = aweme;
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView = this.o;
        if (liveGuideAutoEnterCancelView != null) {
            List<String> list = LiveAutoEnterUtils.LIZ;
            liveGuideAutoEnterCancelView.setStyle(LiveAutoEnterUtils.LIZ(Eh(), aweme).LJ());
        }
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger = new LivePreviewAutoEnterTrigger(Eh(), (C916910ZrK) Nh(C916910ZrK.class));
        this.q = livePreviewAutoEnterTrigger;
        InterfaceC920450Zx2 interfaceC920450Zx23 = this.r;
        if (interfaceC920450Zx23 instanceof InterfaceC920470Zx4) {
            interfaceC920470Zx4 = (InterfaceC920470Zx4) interfaceC920450Zx23;
        } else {
            interfaceC920470Zx4 = null;
        }
        LiveGuideAutoEnterCancelView liveGuideAutoEnterCancelView2 = this.o;
        livePreviewAutoEnterTrigger.LIZJ = interfaceC920470Zx4;
        livePreviewAutoEnterTrigger.LIZLLL = liveGuideAutoEnterCancelView2;
        livePreviewAutoEnterTrigger.LJ = new CompositeDisposable();
        Disposable disposableSubscribe = livePreviewAutoEnterTrigger.LIZ.getVhEvent().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(livePreviewAutoEnterTrigger, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), BuildConfig.VERSION_CODE));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        livePreviewAutoEnterTrigger.LJ.add(disposableSubscribe);
        Disposable disposableSubscribe2 = livePreviewAutoEnterTrigger.LIZ.ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(livePreviewAutoEnterTrigger, 512), BuildConfig.VERSION_CODE));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        livePreviewAutoEnterTrigger.LJ.add(disposableSubscribe2);
        InterfaceC920480Zx5 interfaceC920480Zx5 = livePreviewAutoEnterTrigger.LIZLLL;
        if (interfaceC920480Zx5 != null) {
            interfaceC920480Zx5.LIZIZ(new ALambdaS853S0100000_22(livePreviewAutoEnterTrigger, 728));
        }
        EventBusWrapper.register(livePreviewAutoEnterTrigger);
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger2 = this.q;
        if (livePreviewAutoEnterTrigger2 != null) {
            Aweme aweme2 = this.s;
            livePreviewAutoEnterTrigger2.LJIIIIZZ = aweme2;
            AutoEnterFrequencyController autoEnterFrequencyController = livePreviewAutoEnterTrigger2.LJI;
            autoEnterFrequencyController.LJFF = aweme2;
            autoEnterFrequencyController.LIZJ = 0L;
            autoEnterFrequencyController.LIZLLL = false;
            livePreviewAutoEnterTrigger2.LIZJ(true);
        }
        InterfaceC920450Zx2 interfaceC920450Zx24 = this.r;
        if (interfaceC920450Zx24 != null) {
            List<String> list2 = LiveAutoEnterUtils.LIZ;
            interfaceC920450Zx24.LJFF(LiveAutoEnterUtils.LIZ(Eh(), this.s));
        }
        String strLIZ = C920540ZxB.LIZ(Eh(), this.s);
        if (strLIZ != null && (interfaceC920450Zx22 = this.r) != null) {
            interfaceC920450Zx22.setGuideText(strLIZ);
        }
        if (room != null && (previewExposeData = room.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && (icon = previewGuide.getIcon()) != null && (urls = icon.getUrls()) != null && urls.size() > 0 && (str = urls.get(0)) != null && str.length() > 0 && (interfaceC920450Zx2 = this.r) != null) {
            interfaceC920450Zx2.setGuideIconUrl(str);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        InterfaceC920450Zx2 interfaceC920450Zx25 = this.r;
        if (interfaceC920450Zx25 != null) {
            interfaceC920450Zx25.LJI();
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        List<String> list = LiveAutoEnterUtils.LIZ;
        Aweme aweme = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        }
        return LiveAutoEnterUtils.LIZLLL(vHPreviewContext, aweme);
    }
}
