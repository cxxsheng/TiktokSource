package com.ss.android.ugc.aweme.opt;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DetailMemoryOptUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DetailMemoryOptUtils$executors$2) new Function0<ExecutorService>() { // from class: com.ss.android.ugc.aweme.opt.DetailMemoryOptUtils$executors$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
        }
    });
}
