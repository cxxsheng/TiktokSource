package com.ss.android.ugc.aweme.localize.service.storage;

import X.InterfaceC378420Elp;
import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes54.dex */
public final class LocalizeRunnable<V> implements InterfaceC378420Elp<V> {
    public final Function0<V> LIZ;

    @Override // X.InterfaceC378420Elp
    public final V commit() {
        return this.LIZ.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocalizeRunnable(Function0<? extends V> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = block;
    }

    @Override // X.InterfaceC378420Elp
    public final Object LIZIZ(Continuation<? super V> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeRunnable$commitSuspend$2(this, null), continuation);
    }
}
