package com.oplus.pantanal.seedling.util;

import X.ThreadFactoryC437010Gy8;
import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class e {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(a.a);

    public static final class a extends Lambda implements Function0<ExecutorService> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2, new ThreadFactoryC437010Gy8("SeedlingSupportFixedExecutor"));
        }
    }
}
