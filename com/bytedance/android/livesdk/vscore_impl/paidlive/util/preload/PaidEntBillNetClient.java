package com.bytedance.android.livesdk.vscore_impl.paidlive.util.preload;

import X.C1479140oU9;
import com.bytedance.android.live.IRetrofitProvider;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class PaidEntBillNetClient {
    public static final Lazy<PaidEntBillNetClient> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(64));
    public final IRetrofitProvider LIZ;
    public final ConcurrentHashMap<Class<?>, Object> LIZIZ = new ConcurrentHashMap<>();

    public PaidEntBillNetClient(C1479140oU9 c1479140oU9) {
        this.LIZ = c1479140oU9;
    }
}
