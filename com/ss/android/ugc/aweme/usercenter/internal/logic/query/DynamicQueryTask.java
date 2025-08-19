package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.InterfaceC378990Emk;
import Y.AOSubscribeS761S0100000_8;
import com.GlobalProxyLancet;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class DynamicQueryTask<V> implements InterfaceC378990Emk<V> {
    public final Function0<V> LIZ;

    @Override // X.InterfaceC378990Emk
    public final V get() {
        return this.LIZ.invoke();
    }

    @Override // X.InterfaceC378990Emk
    public final Observable<V> LIZ() {
        Observable<V> observableSubscribeOn = Observable.create(new AOSubscribeS761S0100000_8(this, 3)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicQueryTask(Function0<? extends V> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
    }

    @Override // X.InterfaceC378990Emk
    public final Object LIZIZ(Continuation<? super V> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DynamicQueryTask$getSuspend$2(this, null), continuation);
    }
}
