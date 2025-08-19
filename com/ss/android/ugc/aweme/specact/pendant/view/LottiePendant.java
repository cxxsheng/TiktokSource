package com.ss.android.ugc.aweme.specact.pendant.view;

import O.O;
import X.C1108560eqR;
import X.C1141030fgo;
import X.C1141070fgs;
import X.C1149970fvE;
import X.C1FP7;
import X.C1FPG;
import X.C1FPN;
import X.C1FPS;
import X.C1FPV;
import X.C1FPX;
import X.C2273141DrR;
import X.C512420JwT;
import X.InterfaceC2310391FOw;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.revert.DisableCollapseWhenTrans;
import com.ss.android.ugc.aweme.specact.pendant.revert.OptimizePendantLottie;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.BiFunction;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS483S0200000_10;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LottiePendant extends C1FPS implements C1FPN {
    public final LottieAnimationView B;
    public final LottieAnimationView C;
    public int D;
    public String E;
    public boolean F;
    public C1FPG G;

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
        boolean zLJIIJ = super.LJIIJ();
        if (this.p) {
            if (this.B.getVisibility() == 0 && !this.B.isAnimating() && this.F) {
                this.B.playAnimation();
            }
            if (this.C.getVisibility() == 0 && !this.C.isAnimating() && this.F) {
                this.C.playAnimation();
            }
        }
        return zLJIIJ;
    }

    @Override // X.C1FPS
    public final void LIZLLL(boolean z) {
        if (this.p && this.B.getRepeatCount() == 0 && this.B.isAnimating()) {
            Lazy lazy = DisableCollapseWhenTrans.LIZ;
            if (((Boolean) DisableCollapseWhenTrans.LIZ.getValue()).booleanValue()) {
                return;
            }
        }
        super.LIZLLL(z);
    }

    public final void LJIIZILJ(InterfaceC2310391FOw interfaceC2310391FOw) {
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.DO_SHOW);
        if (interfaceC2310391FOw != null) {
            if (this.p) {
                interfaceC2310391FOw.LIZJ();
                return;
            }
            this.p = true;
            Function0<Unit> function0 = this.g.LIZLLL;
            if (function0 != null) {
                function0.invoke();
            }
            interfaceC2310391FOw.LIZLLL();
            return;
        }
        this.p = true;
        Function0<Unit> function02 = this.g.LIZLLL;
        if (function02 == null) {
            return;
        }
        function02.invoke();
    }

    @Override // X.C1FPS
    public final void LJII(boolean z) {
        C1FPG c1fpg;
        if (!PendantCanDrag.LIZLLL && (c1fpg = this.G) != null) {
            InputStream inputStream = c1fpg.LJ;
            if (inputStream == null || !(!z)) {
                inputStream = c1fpg.LIZLLL;
            }
            String str = c1fpg.LJI;
            if (inputStream != null && str != null) {
                Observable observableCreate = Observable.create(new C1141070fgs(this, new C1141030fgo(str, this), inputStream, str, z));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS909S0100000_25(this, 189), 47), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(542), 47));
            }
        }
    }

    public final String LJIILL(String str, boolean z) {
        String str2;
        new StringBuilder();
        String str3 = this.E;
        if (z) {
            str2 = "attach_left";
        } else {
            str2 = "right";
        }
        return O.C(str3, str, "_small", str2);
    }

    public static void LJIJ(LottieAnimationView lottieAnimationView, LottieComposition lottieComposition) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLottieComposition, lottieView:");
        sb.append(lottieAnimationView);
        sb.append(", composition.startFrame=");
        sb.append(lottieComposition.getStartFrame());
        sb.append(", composition.endFrame=");
        sb.append(lottieComposition.getEndFrame());
        campaignLogger.d("KProjectBasePendant", StringBuilderCache.release(sb));
        lottieAnimationView.setComposition(lottieComposition);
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
    public final void LJ(final C1FPG resConfigure, final InterfaceC2310391FOw interfaceC2310391FOw) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(resConfigure, "resConfigure");
        this.G = resConfigure;
        Integer num = resConfigure.LJIILJJIL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.D = iIntValue;
        this.E = "";
        this.F = true;
        final InputStream inputStream = resConfigure.LIZJ;
        final boolean z = this.z;
        final InputStream inputStream2 = resConfigure.LJ;
        if (inputStream2 == null || !(!z)) {
            inputStream2 = resConfigure.LIZLLL;
        }
        final String str = resConfigure.LJI;
        if (resConfigure.LJFF != null && resConfigure.LIZIZ) {
            final LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStream, null);
            lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0fKW
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("big loadResource() called ");
                    sb.append(obj);
                    campaignLogger.d("why", StringBuilderCache.release(sb));
                }
            });
            LottieCompositionFactory.fromJsonInputStream(inputStream2, LJIILL(str, this.z)).addListener(new LottieListener() { // from class: X.0fKV
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("small loadResource() called ");
                    sb.append(obj);
                    campaignLogger.d("why", StringBuilderCache.release(sb));
                }
            });
            final InputStream inputStream3 = resConfigure.LJFF;
            Runnable runnable = new Runnable() { // from class: X.1FP9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.n.c.setValue(Boolean.TRUE);
                    this.a.LJIILLIIL(resConfigure, inputStream, inputStream2, str, interfaceC2310391FOw, z, lottieTaskFromJsonInputStream);
                }
            };
            final C1141030fgo c1141030fgo = new C1141030fgo(str, this);
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0fgp
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<String> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    final LottiePendant lottiePendant = this.LIZ;
                    final LottieAnimationView lottieAnimationView = lottiePendant.B;
                    C1141030fgo c1141030fgo2 = c1141030fgo;
                    InputStream inputStream4 = inputStream3;
                    lottieAnimationView.setImageAssetDelegate(c1141030fgo2);
                    LottieTask<LottieComposition> lottieTaskFromJsonInputStream2 = LottieCompositionFactory.fromJsonInputStream(inputStream4, null);
                    lottieTaskFromJsonInputStream2.addListener(new LottieListener() { // from class: X.0fgq
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            LottiePendant lottiePendant2 = lottiePendant;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            Intrinsics.checkNotNull(lottieComposition);
                            lottiePendant2.getClass();
                            LottiePendant.LJIJ(lottieAnimationView2, lottieComposition);
                            emitter.onNext("0");
                        }
                    });
                    lottieTaskFromJsonInputStream2.addFailureListener(new LottieListener() { // from class: X.0L5D
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            emitter.tryOnError((Throwable) obj);
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS272S0300000_50(this, interfaceC2310391FOw, runnable, 20), 47), new AConsumerS137S0100000_50((Function1) new ALambdaS483S0200000_10(inputStream3, runnable, 5), 47));
            return;
        }
        LJIILLIIL(resConfigure, inputStream, inputStream2, str, interfaceC2310391FOw, z, null);
        if (this.D != 0) {
            return;
        }
        this.n.d.setValue(Boolean.TRUE);
    }

    public final void LJIILLIIL(C1FPG c1fpg, final InputStream inputStream, InputStream inputStream2, String str, InterfaceC2310391FOw interfaceC2310391FOw, boolean z, final LottieTask<LottieComposition> lottieTask) {
        Observable observableCreate;
        if ((inputStream != null || inputStream2 != null) && !TextUtils.isEmpty(str)) {
            CampaignLogger.INSTANCE.d("newpendant", "View开始加载Lottie资源");
            final C1141030fgo c1141030fgo = new C1141030fgo(str, this);
            Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0fgt
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<String> emitter) {
                    LottieTask<LottieComposition> lottieTaskFromJsonInputStream;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    final LottiePendant lottiePendant = this.LIZ;
                    final LottieAnimationView lottieAnimationView = lottiePendant.B;
                    C1141030fgo c1141030fgo2 = c1141030fgo;
                    final LottieTask<LottieComposition> lottieTask2 = lottieTask;
                    InputStream inputStream3 = inputStream;
                    lottieAnimationView.setRepeatCount(lottiePendant.D);
                    lottieAnimationView.setRepeatMode(1);
                    lottieAnimationView.setImageAssetDelegate(c1141030fgo2);
                    if (lottieTask2 == null) {
                        lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStream3, null);
                    } else {
                        lottieTaskFromJsonInputStream = lottieTask2;
                    }
                    lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0fgu
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            if (lottieTask2 != null && ((Boolean) OptimizePendantLottie.LIZ.getValue()).booleanValue()) {
                                lottiePendant.B.disableOptInit();
                            }
                            LottiePendant lottiePendant2 = lottiePendant;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            Intrinsics.checkNotNull(lottieComposition);
                            lottiePendant2.getClass();
                            LottiePendant.LJIJ(lottieAnimationView2, lottieComposition);
                            emitter.onNext("0");
                        }
                    });
                    lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0L5B
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            emitter.tryOnError((Throwable) obj);
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            if (inputStream2 == null) {
                observableCreate = Observable.fromCallable(new Callable() { // from class: X.08Ck
                    @Override // java.util.concurrent.Callable
                    public final /* bridge */ /* synthetic */ Object call() {
                        return "小挂件没有数据";
                    }
                });
                Intrinsics.checkNotNull(observableCreate);
            } else {
                observableCreate = Observable.create(new C1141070fgs(this, c1141030fgo, inputStream2, str, z));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            }
            final AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(53);
            Observable.zip(observableCreate2, observableCreate, new BiFunction(aFLambdaS426S0000000_13) { // from class: X.0K45
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_13, "function");
                    this.LIZ = aFLambdaS426S0000000_13;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).subscribe(new C1FP7(this, interfaceC2310391FOw, inputStream2, inputStream, c1fpg));
            return;
        }
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.LOTTIE_FILE_LOAD_EXCEPTION);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePendant(Context context, View content, OptimizedLottieAnimationView bigLottieView, OptimizedLottieAnimationView smallLottieView, View closeBtn, RelativeLayout capsule, C1FPX configure) {
        super(context, content, bigLottieView, smallLottieView, closeBtn, capsule, configure);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(bigLottieView, "bigLottieView");
        Intrinsics.checkNotNullParameter(smallLottieView, "smallLottieView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Intrinsics.checkNotNullParameter(capsule, "capsule");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.B = bigLottieView;
        this.C = smallLottieView;
        this.D = -1;
        this.E = "";
        this.F = true;
        List<Integer> list = configure.LJFF;
        if (list != null && list.size() == 4) {
            List<Integer> list2 = configure.LJFF;
            int iMax = Math.max(list2.get(0).intValue(), 0);
            int iMax2 = Math.max(list2.get(1).intValue() - 1, iMax);
            int iMax3 = Math.max(list2.get(1).intValue(), 0);
            int iMax4 = Math.max(list2.get(2).intValue() - 1, iMax3);
            int iMax5 = Math.max(list2.get(2).intValue(), 0);
            int iMax6 = Math.max(list2.get(3).intValue(), iMax5);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bigNormalStartFrame=");
            sb.append(iMax);
            sb.append(", bigNormalEndFrame=");
            sb.append(iMax2);
            sb.append(", bigTwinkleStartFrame=");
            sb.append(iMax3);
            sb.append(", bigTwinkleEndFrame=");
            sb.append(iMax4);
            sb.append(", bigTimeLimitedAcStartFrame=");
            sb.append(iMax5);
            sb.append(", bigTimeLimitedAcEndFrame=");
            sb.append(iMax6);
            campaignLogger.i("KProjectBasePendant", StringBuilderCache.release(sb));
        }
        List<Integer> list3 = configure.LJI;
        if (list3 != null && list3.size() == 3) {
            List<Integer> list4 = configure.LJI;
            int iMax7 = Math.max(list4.get(0).intValue(), 0);
            int iMax8 = Math.max(list4.get(1).intValue() - 1, iMax7);
            int iMax9 = Math.max(list4.get(1).intValue(), 0);
            int iMax10 = Math.max(list4.get(2).intValue(), iMax9);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("smallNormalStartFrame=");
            sb2.append(iMax7);
            sb2.append(", smallNormalEndFrame=");
            sb2.append(iMax8);
            sb2.append(", smallTwinkleStartFrame=");
            sb2.append(iMax7);
            sb2.append(", smallTwinkleEndFrame=");
            sb2.append(iMax8);
            sb2.append(", smallTimeLimitedAcStartFrame=");
            sb2.append(iMax9);
            sb2.append(", smallTimeLimitedAcEndFrame=");
            sb2.append(iMax10);
            campaignLogger2.i("KProjectBasePendant", StringBuilderCache.release(sb2));
        }
        content.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1FP8
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1FPV c1fpv = this.a.n;
                c1fpv.h.setValue(-1);
                c1fpv.i.setValue(Boolean.FALSE);
            }
        });
        Keva keva = C1149970fvE.LIZ;
        C2273141DrR c2273141DrR = new C2273141DrR(content);
        C1FPV c1fpv = this.n;
        c1fpv.h.observe(c2273141DrR, new C512420JwT(new ALambdaS272S0300000_50(this, c1fpv, capsule, 18)));
        c1fpv.i.observe(c2273141DrR, new C512420JwT(new ALambdaS272S0300000_50(this, c1fpv, capsule, 19)));
    }
}
