package com.ss.android.ugc.aweme.mvp;

import com.GlobalProxyLancet;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes45.dex */
public final class PreCreator<T> implements CoroutineScope {
    public volatile T a;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
    }

    public final T LIZ(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "default");
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = function0.invoke();
                }
            }
        }
        T t2 = this.a;
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    public final void LIZIZ(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new PreCreator$preCreate$1(this, creator, null), 3, null);
    }
}
