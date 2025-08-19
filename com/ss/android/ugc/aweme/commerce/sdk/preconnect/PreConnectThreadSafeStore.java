package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import com.GlobalProxyLancet;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public abstract class PreConnectThreadSafeStore {
    public final Mutex a = MutexKt.Mutex$default(false, 1, null);
    public final HashMap<String, C0GBZ> b = new HashMap<>();

    public final Object LIZJ(Function2<? super HashMap<String, C0GBZ>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PreConnectThreadSafeStore$withStore$2(this, function2, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
