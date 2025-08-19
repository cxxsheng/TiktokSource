package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C612140Nsv;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInfoAreaBubblePlugin extends ECWindowJsbPlugin {
    public final LifecycleOwner b;
    public final ECWindowViewModel c;
    public final Function1<Boolean, Unit> d;
    public Disposable e;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZ() {
        super.LIZ();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.coupon.component_close", new ECWindowInfoAreaBubblePlugin$createJsbActions$1(this)));
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZJ() {
        super.LIZJ();
        this.c.f.observe(this.b, new AObjectS152S0100000_14(this, 320));
    }

    public final void LJII() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 444), 92), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(219), 92));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECWindowInfoAreaBubblePlugin(LifecycleOwner lifecycleOwner, ECWindowViewModel viewModel, Function1<? super Boolean, Unit> viewVisibilitySwitch) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(viewVisibilitySwitch, "viewVisibilitySwitch");
        this.b = lifecycleOwner;
        this.c = viewModel;
        this.d = viewVisibilitySwitch;
    }
}
