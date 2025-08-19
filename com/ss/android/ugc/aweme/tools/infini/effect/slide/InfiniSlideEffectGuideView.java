package com.ss.android.ugc.aweme.tools.infini.effect.slide;

import X.C1375310lmg;
import X.HandlerC285110Azi;
import X.InterfaceC1375400lmp;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS370S0200000_29;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.AutoPlayLottieView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniSlideEffectGuideView {
    public final C1375310lmg LIZ;
    public final LifecycleOwner LIZIZ;
    public final View LIZJ;
    public AutoPlayLottieView LIZLLL;
    public View LJ;
    public Disposable LJFF;
    public LottieComposition LJI;
    public final HandlerC285110Azi LJII;
    public final Lazy LJIIIIZZ;
    public InterfaceC1375400lmp LJIIIZ;

    public final void LIZ() {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ.setVisibility(8);
        AutoPlayLottieView autoPlayLottieView = this.LIZLLL;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.setVisibility(8);
        }
        InterfaceC1375400lmp interfaceC1375400lmp = this.LJIIIZ;
        if (interfaceC1375400lmp != null) {
            interfaceC1375400lmp.hide();
        }
    }

    public final void LIZIZ() {
        AutoPlayLottieView autoPlayLottieView;
        AutoPlayLottieView autoPlayLottieView2 = this.LIZLLL;
        if ((autoPlayLottieView2 == null || autoPlayLottieView2.getVisibility() != 0) && (autoPlayLottieView = this.LIZLLL) != null) {
            Disposable disposable = this.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableDoOnSubscribe = Observable.create(new AOSubscribeS370S0200000_29(this, autoPlayLottieView, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 750), 128));
            Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
            this.LJFF = SubscribersKt.LIZ(observableDoOnSubscribe, new ALambdaS913S0100000_29(this, 751), AFLambdaS327S0000000_29.get$arr$(651), new ALambdaS502S0200000_29(this, autoPlayLottieView, 154));
            autoPlayLottieView.loop(true);
        }
    }

    public InfiniSlideEffectGuideView(C1375310lmg slideEffectGuideUIConfig, LifecycleOwner lifecycleOwner, View root) {
        Intrinsics.checkNotNullParameter(slideEffectGuideUIConfig, "slideEffectGuideUIConfig");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = slideEffectGuideUIConfig;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = root;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "InfiniSlideEffectGuideView_<init>_autoHideViewHandler");
        this.LJII = handlerC285110Azi;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 903));
    }
}
