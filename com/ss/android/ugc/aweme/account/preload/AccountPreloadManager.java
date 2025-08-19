package com.ss.android.ugc.aweme.account.preload;

import X.C0V6E;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class AccountPreloadManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(315));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(316));

    public static Map LIZJ() {
        return (Map) LIZIZ.getValue();
    }

    public static Object LIZIZ() {
        Object obj;
        synchronized (LIZJ()) {
            Preloader preloader = (Preloader) LIZJ().get(2);
            if (preloader != null) {
                obj = preloader.LIZ;
            } else {
                obj = null;
            }
        }
        return obj;
    }

    public static void LIZ(LifecycleOwner lifecycleOwner, int[] loaders, Function1 completeCallback) {
        Intrinsics.checkNotNullParameter(loaders, "loaders");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        LifecycleHelpersKt.LIZ(lifecycleOwner, (C0V6E) LIZ.getValue());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AccountPreloadManager$batchLoad$1(loaders, lifecycleOwner, completeCallback, null), 2, null);
    }
}
