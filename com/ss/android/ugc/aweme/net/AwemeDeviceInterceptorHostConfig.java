package com.ss.android.ugc.aweme.net;

import com.bytedance.ttnet.config.AppConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AwemeDeviceInterceptorHostConfig {
    public static final AwemeDeviceInterceptorHostConfig LIZ = new AwemeDeviceInterceptorHostConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1306));

    public final boolean LIZ(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        List<String> listLIZJ = ((AppConfig) LIZIZ.getValue()).LIZJ(host);
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            return false;
        }
        return true;
    }
}
