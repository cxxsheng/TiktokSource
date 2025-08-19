package com.ss.android.ugc.aweme.specact.pendant.view;

import X.C1149970fvE;
import X.C1743760vMx;
import X.C1FOZ;
import X.C1FPG;
import X.C1FPN;
import X.C1FPS;
import X.C1FPV;
import X.C1FPX;
import X.C2273141DrR;
import X.C512410JwS;
import X.InterfaceC21406918jI;
import X.InterfaceC2310391FOw;
import Y.AOSubscribeS362S0200000_12;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.view.AlphaVideoPendant;
import com.ss.android.ugc.aweme.specact.pendant.view.FixOnlyLottieRevert;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class AlphaVideoPendant extends C1FPS implements C1FPN {
    public final AlphaVideoView B;
    public final AlphaVideoView C;
    public int D;
    public volatile boolean E;
    public volatile boolean F;
    public boolean G;
    public final C1FOZ H;

    @Override // X.C1FPS
    public final void LIZIZ() {
    }

    @Override // X.C1FPN
    public final boolean getTimeLimitState() {
        return false;
    }

    @Override // X.C1FPN
    public final void setTimeLimitState(boolean z) {
    }

    @Override // X.C1FPS
    public final boolean LJIIJ() {
        if (this.G) {
            return false;
        }
        return super.LJIIJ();
    }

    @Override // X.C1FPS
    public final boolean LJI() {
        super.LJI();
        this.B.setVisibility(8);
        this.C.setVisibility(8);
        return true;
    }

    @Override // X.C1FPS
    public final void LJIIIIZZ(int i) {
        super.LJIIIIZZ(i);
        this.B.setVisibility(i);
    }

    @Override // X.C1FPS
    public final void LJIIIZ(int i) {
        super.LJIIIZ(i);
        this.C.setVisibility(i);
    }

    @Override // X.C1FPS
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        if (!this.F) {
            TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.1FPA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.setVisibility(8);
                }
            });
        }
    }

    @Override // X.C1FPS
    public final void LJFF(Function0<Unit> function0) {
        super.LJFF(function0);
        if (!this.E) {
            TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.1FPB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.setVisibility(8);
                }
            });
        }
    }

    public final void LJIILJJIL(C1FPV c1fpv, RelativeLayout relativeLayout) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCapsuleVisible() called with: capsule = [");
        sb.append(relativeLayout);
        sb.append("] visible = ");
        Integer value = c1fpv.h.getValue();
        if ((value == null || value.intValue() != 0) && Intrinsics.areEqual(c1fpv.i.getValue(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        Integer value2 = c1fpv.h.getValue();
        if ((value2 == null || value2.intValue() != 0) && Intrinsics.areEqual(c1fpv.i.getValue(), Boolean.TRUE)) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // X.C1FPM
    public final void LJ(final C1FPG resourceConfigure, final InterfaceC2310391FOw interfaceC2310391FOw) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(resourceConfigure, "resourceConfigure");
        this.G = false;
        this.E = false;
        this.F = false;
        this.e.setVisibility(8);
        this.c.setClickable(false);
        this.d.setClickable(false);
        Integer num = resourceConfigure.LJIILJJIL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.D = iIntValue;
        C1743760vMx c1743760vMx = resourceConfigure.LJIIL;
        C1743760vMx c1743760vMx2 = resourceConfigure.LJIIJJI;
        if (resourceConfigure.LJIILIIL != null && resourceConfigure.LIZIZ) {
            CampaignLogger.INSTANCE.i("newpendant", "AlphaVideoPendant loadResource() 开始准备展示进场动效");
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("newpendant", "AlphaVideoPendant loadResource() 开始准备展示普通动画");
        campaignLogger.d("newpendant", "开始加载AlphaVideo资源");
        Observable observableCreate = Observable.create(new AOSubscribeS362S0200000_12(this, c1743760vMx2, 13));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS362S0200000_12(this, c1743760vMx, 14));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        final AFLambdaS462S0000000_48 aFLambdaS462S0000000_48 = AFLambdaS462S0000000_48.get$arr$(10);
        Observable.zip(observableCreate, observableCreate2, new BiFunction(aFLambdaS462S0000000_48) { // from class: X.0K44
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS462S0000000_48, "function");
                this.LIZ = aFLambdaS462S0000000_48;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribe(new Observer<Pair<? extends DataSource, ? extends DataSource>>() { // from class: X.1FOv
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlphaVideoPendant 展示失败：");
                sb.append(e);
                campaignLogger2.e("newpendant", StringBuilderCache.release(sb));
                CrashlyticsWrapper.logException(e);
                Reason reason = C1108560eqR.LIZ;
                C1108560eqR.LIZ(Reason.ALPHA_VIDEO_DS_NULL);
                Function0<Unit> function0 = this.a.g.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(Pair<? extends DataSource, ? extends DataSource> pair) {
                Pair<? extends DataSource, ? extends DataSource> t2 = pair;
                Intrinsics.checkNotNullParameter(t2, "t");
                final DataSource first = t2.getFirst();
                DataSource second = t2.getSecond();
                final AlphaVideoPendant alphaVideoPendant = this.a;
                AlphaVideoView alphaVideoView = alphaVideoPendant.B;
                final C1FPG c1fpg = resourceConfigure;
                final InterfaceC2310391FOw interfaceC2310391FOw2 = interfaceC2310391FOw;
                alphaVideoView.setAlphaListener(new AbstractC2310311FOo() { // from class: X.1FOn
                    @Override // X.AbstractC2310311FOo, X.InterfaceC21407118jK
                    public final void LIZLLL() {
                        CampaignLogger.INSTANCE.i("newpendant", "AlphaVideoPendant [转场]展开态素材开始展示动画");
                        if (first.getLoop()) {
                            alphaVideoPendant.B.setAlphaListener(null);
                        }
                    }

                    @Override // X.AbstractC2310311FOo, X.InterfaceC21407118jK
                    public final void LIZ() {
                        Integer num2;
                        CampaignLogger.INSTANCE.i("newpendant", "AlphaVideoPendant [转场]展开态素材播放完动画");
                        if (!first.getLoop()) {
                            if (((Boolean) FixOnlyLottieRevert.LIZ.getValue()).booleanValue() || ((num2 = c1fpg.LJIILJJIL) != null && num2.intValue() == 0)) {
                                InterfaceC2310391FOw interfaceC2310391FOw3 = interfaceC2310391FOw2;
                                if (interfaceC2310391FOw3 != null) {
                                    interfaceC2310391FOw3.LIZIZ();
                                }
                                alphaVideoPendant.B.setAlphaListener(null);
                            }
                        }
                    }
                });
                final Ref.LongRef longRef = new Ref.LongRef();
                final Ref.LongRef longRef2 = new Ref.LongRef();
                final AlphaVideoPendant alphaVideoPendant2 = this.a;
                AlphaVideoView alphaVideoView2 = alphaVideoPendant2.B;
                final InterfaceC2310391FOw interfaceC2310391FOw3 = interfaceC2310391FOw;
                alphaVideoView2.setFirstFrameListener(new InterfaceC21398518hw() { // from class: X.1FP2
                    @Override // X.InterfaceC21398518hw
                    public final void LIZJ() {
                        final AlphaVideoPendant alphaVideoPendant3;
                        View view;
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        campaignLogger2.d("newpendant", "big AlphaVideoPendant onFirstGLFrame() called");
                        View view2 = alphaVideoPendant2.e;
                        if (view2 != null && view2.getVisibility() == 8 && (view = (alphaVideoPendant3 = alphaVideoPendant2).e) != null) {
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1FP4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view3 = alphaVideoPendant3.e;
                                    if (view3 != null) {
                                        view3.setVisibility(0);
                                    }
                                }
                            });
                        }
                        final AlphaVideoPendant alphaVideoPendant4 = alphaVideoPendant2;
                        C1149970fvE.LJI(new Runnable() { // from class: X.1FP5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                alphaVideoPendant4.c.setClickable(true);
                            }
                        });
                        if (!alphaVideoPendant2.E) {
                            longRef2.element = System.nanoTime();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("big AlphaVideoPendant 首帧耗时nanoTime=");
                            sb.append(longRef2.element - longRef.element);
                            campaignLogger2.d("newpendant", StringBuilderCache.release(sb));
                            alphaVideoPendant2.E = true;
                            AlphaVideoPendant alphaVideoPendant5 = alphaVideoPendant2;
                            int i = alphaVideoPendant5.D;
                            final InterfaceC2310391FOw interfaceC2310391FOw4 = interfaceC2310391FOw3;
                            alphaVideoPendant5.getClass();
                            campaignLogger2.d("newpendant", "AlphaVideoPendant doFirstVisible() called");
                            alphaVideoPendant5.n.h.postValue(Integer.valueOf(i));
                            if (i != 0) {
                                C1149970fvE.LJI(new Runnable() { // from class: X.1FP1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC2310391FOw interfaceC2310391FOw5 = interfaceC2310391FOw4;
                                        if (interfaceC2310391FOw5 != null) {
                                            interfaceC2310391FOw5.LIZ();
                                        }
                                    }
                                });
                            }
                        }
                    }
                });
                final AlphaVideoPendant alphaVideoPendant3 = this.a;
                alphaVideoPendant3.C.setFirstFrameListener(new InterfaceC21398518hw() { // from class: X.1FOy
                    @Override // X.InterfaceC21398518hw
                    public final void LIZJ() {
                        final AlphaVideoPendant alphaVideoPendant4;
                        View view;
                        CampaignLogger.INSTANCE.d("newpendant", "small AlphaVideoPendant onFirstGLFrame() called");
                        alphaVideoPendant3.F = true;
                        View view2 = alphaVideoPendant3.e;
                        if (view2 != null && view2.getVisibility() == 8 && (view = (alphaVideoPendant4 = alphaVideoPendant3).e) != null) {
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1FOz
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view3 = alphaVideoPendant4.e;
                                    if (view3 != null) {
                                        view3.setVisibility(0);
                                    }
                                }
                            });
                        }
                        final AlphaVideoPendant alphaVideoPendant5 = alphaVideoPendant3;
                        C1149970fvE.LJI(new Runnable() { // from class: X.1FP0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                alphaVideoPendant5.d.setClickable(true);
                            }
                        });
                    }
                });
                AlphaVideoPendant alphaVideoPendant4 = this.a;
                alphaVideoPendant4.B.setMonitor(alphaVideoPendant4.H);
                AlphaVideoPendant alphaVideoPendant5 = this.a;
                alphaVideoPendant5.C.setMonitor(alphaVideoPendant5.H);
                boolean zLIZLLL = this.a.B.LIZLLL(first);
                boolean zLIZLLL2 = this.a.C.LIZLLL(second);
                if (zLIZLLL && zLIZLLL2) {
                    longRef.element = System.nanoTime();
                    AlphaVideoPendant alphaVideoPendant6 = this.a;
                    InterfaceC2310391FOw interfaceC2310391FOw4 = interfaceC2310391FOw;
                    if (interfaceC2310391FOw4 != null) {
                        if (alphaVideoPendant6.p) {
                            interfaceC2310391FOw4.LIZJ();
                        } else {
                            alphaVideoPendant6.p = true;
                            Function0<Unit> function0 = alphaVideoPendant6.g.LIZLLL;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            interfaceC2310391FOw4.LIZLLL();
                        }
                    } else {
                        alphaVideoPendant6.p = true;
                        Function0<Unit> function02 = alphaVideoPendant6.g.LIZLLL;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                    Reason reason = C1108560eqR.LIZ;
                    C1108560eqR.LIZ(Reason.DO_ALPHA_SHOW);
                    return;
                }
                Reason reason2 = C1108560eqR.LIZ;
                C1108560eqR.LIZ(Reason.ALPHA_VIDEO_CONTROLLER_NULL);
            }
        });
        if (this.D != 0) {
            return;
        }
        this.n.d.setValue(Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FOZ] */
    public AlphaVideoPendant(Context context, FragmentActivity fragmentActivity, View content, AlphaVideoView bigAlphaVideoView, AlphaVideoView smallAlphaVideoView, View closeBtn, RelativeLayout capsule, C1FPX configure) {
        super(context, content, bigAlphaVideoView, smallAlphaVideoView, closeBtn, capsule, configure);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(bigAlphaVideoView, "bigAlphaVideoView");
        Intrinsics.checkNotNullParameter(smallAlphaVideoView, "smallAlphaVideoView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Intrinsics.checkNotNullParameter(capsule, "capsule");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.B = bigAlphaVideoView;
        this.C = smallAlphaVideoView;
        this.D = -1;
        this.H = new InterfaceC21406918jI() { // from class: X.1FOZ
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlphaVideoPendant monitorInit() called with: player=");
                sb.append(str);
                sb.append(", e=");
                sb.append(exc);
                campaignLogger.i("newpendant", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlphaVideoPendant monitor() called with: state = ");
                sb.append(z);
                sb.append(", playType = ");
                sb.append(str);
                sb.append(", what = ");
                sb.append(i);
                sb.append(", extra = ");
                sb.append(i2);
                sb.append(", errorInfo = ");
                sb.append(str2);
                campaignLogger.i("newpendant", StringBuilderCache.release(sb));
                if (!z) {
                    final AlphaVideoPendant alphaVideoPendant = this.LIZ;
                    alphaVideoPendant.G = true;
                    C1149970fvE.LJI(new Runnable() { // from class: X.1FOa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            alphaVideoPendant.LJI();
                        }
                    });
                }
            }
        };
        bigAlphaVideoView.LIZIZ(this.a, fragmentActivity);
        smallAlphaVideoView.LIZIZ(this.a, fragmentActivity);
        content.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1FP3
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CampaignLogger.INSTANCE.i("newpendant", "AlphaVideoPendant onViewDetachedFromWindow() called 资源释放");
                C1FPV c1fpv = this.a.n;
                c1fpv.h.setValue(-1);
                c1fpv.i.setValue(Boolean.FALSE);
                this.a.B.LIZJ();
                this.a.C.LIZJ();
            }
        });
        Keva keva = C1149970fvE.LIZ;
        C2273141DrR c2273141DrR = new C2273141DrR(content);
        C1FPV c1fpv = this.n;
        c1fpv.h.observe(c2273141DrR, new C512410JwS(new ALambdaS272S0300000_50(this, c1fpv, capsule, 16)));
        c1fpv.i.observe(c2273141DrR, new C512410JwS(new ALambdaS272S0300000_50(this, c1fpv, capsule, 17)));
    }
}
