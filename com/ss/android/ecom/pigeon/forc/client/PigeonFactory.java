package com.ss.android.ecom.pigeon.forc.client;

import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonFactory {
    static {
        new PigeonFactory();
    }

    @JvmStatic
    public static final PigeonOptions createPigeonOption() {
        return new PigeonOptions() { // from class: X.0edK
            @Override // com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions
            public final void LIZIZ() {
            }
        };
    }

    @JvmStatic
    public static final PigeonSDKClient createClient(IMProxyClient proxyClient) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        return new PigeonSDKClient(proxyClient);
    }
}
