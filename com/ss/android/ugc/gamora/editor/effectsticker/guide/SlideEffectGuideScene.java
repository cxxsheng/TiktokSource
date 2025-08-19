package com.ss.android.ugc.gamora.editor.effectsticker.guide;

import X.C1375310lmg;
import X.InterfaceC1375330lmi;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS370S0200000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.AutoPlayLottieView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SlideEffectGuideScene extends Scene {
    public final C1375310lmg a;
    public AutoPlayLottieView b;
    public View c;
    public Disposable d;
    public View e;
    public LottieComposition f;
    public final Lazy g;
    public final Lazy h;
    public InterfaceC1375330lmi i;
    public boolean j;

    public SlideEffectGuideScene() {
        this(new C1375310lmg(0));
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LLJJIJIIJIL() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        AutoPlayLottieView autoPlayLottieView = this.b;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.setVisibility(8);
        }
        InterfaceC1375330lmi interfaceC1375330lmi = this.i;
        if (interfaceC1375330lmi != null) {
            interfaceC1375330lmi.hide();
        }
    }

    public final void LLJJIJIL() {
        AutoPlayLottieView autoPlayLottieView = this.b;
        if ((autoPlayLottieView != null && autoPlayLottieView.getVisibility() == 0) || this.j) {
            return;
        }
        this.j = true;
        AutoPlayLottieView autoPlayLottieView2 = this.b;
        if (autoPlayLottieView2 == null) {
            return;
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDoOnSubscribe = Observable.create(new AOSubscribeS370S0200000_29(this, autoPlayLottieView2, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1143), 144));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        this.d = SubscribersKt.LIZ(observableDoOnSubscribe, new ALambdaS913S0100000_29(this, 1144), new ALambdaS860S0100000_29(this, 1187), new ALambdaS502S0200000_29(this, autoPlayLottieView2, 180));
        autoPlayLottieView2.setRepeatCount(2);
    }

    public SlideEffectGuideScene(C1375310lmg slideEffectGuideUIConfig) {
        Intrinsics.checkNotNullParameter(slideEffectGuideUIConfig, "slideEffectGuideUIConfig");
        this.a = slideEffectGuideUIConfig;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1138));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1186));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        AutoPlayLottieView autoPlayLottieView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view2 != null) {
            autoPlayLottieView = (AutoPlayLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yi__res_0x7f0aa03e);
        } else {
            autoPlayLottieView = null;
        }
        this.b = autoPlayLottieView;
        View view3 = this.e;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1l8_res_0x7f0ab3ab);
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.a.LIZ) {
            LLJJIJIL();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d028d, container, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
