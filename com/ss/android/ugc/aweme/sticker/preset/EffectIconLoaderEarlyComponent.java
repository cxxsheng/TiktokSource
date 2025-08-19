package com.ss.android.ugc.aweme.sticker.preset;

import X.C0GDR;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681720Qhr;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.observables.ConnectableObservable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectIconLoaderEarlyComponent extends LogicComponent<InterfaceC681720Qhr> implements InterfaceC680210QfQ, InterfaceC681720Qhr {
    public final ObjectContainer a;
    public final EffectIconLoaderEarlyComponent b;
    public final CompositeDisposable c;
    public final MutableLiveData<Effect> d;
    public Observable<PanelInfoModel> e;
    public volatile Effect f;

    @Override // X.InterfaceC681720Qhr
    public final MutableLiveData EP0() {
        return this.d;
    }

    @Override // X.InterfaceC681720Qhr
    public final Observable<PanelInfoModel> Kj1() {
        return this.e;
    }

    @Override // X.InterfaceC681720Qhr
    public final Effect Yj1() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        this.c.dispose();
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        boolean z;
        super.onCreate();
        ConnectableObservable connectableObservable = EffectIconLoaderEarlyManager.LIZ;
        EffectIconLoaderEarlyManager.LIZ = null;
        this.e = connectableObservable;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectIconLoaderEarlyComponent onCreate isUsePreload:");
        if (this.e != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (this.e == null) {
            this.e = EffectIconLoaderEarlyManager.LIZ((C0GDR) this.a.LJII(null, C0GDR.class));
        }
        CompositeDisposable compositeDisposable = this.c;
        Observable<PanelInfoModel> observable = this.e;
        Intrinsics.checkNotNull(observable);
        compositeDisposable.add(observable.map(new AFunctionS449S0100000_16((Function1) AFLambdaS362S0000000_9.get$arr$(407), 10)).onErrorReturn(new AFunctionS449S0100000_16((Function1) AFLambdaS362S0000000_9.get$arr$(408), 10)).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 848), 55)));
    }

    public EffectIconLoaderEarlyComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new CompositeDisposable();
        this.d = new MutableLiveData<>();
    }
}
