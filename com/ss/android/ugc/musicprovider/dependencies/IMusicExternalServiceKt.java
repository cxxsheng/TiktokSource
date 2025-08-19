package com.ss.android.ugc.musicprovider.dependencies;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class IMusicExternalServiceKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(562));

    public static final IMusicExternalService LIZ() {
        if (IExternalService.Companion.getOrNull() != null) {
            return (IMusicExternalService) ServiceManagerExt.LIZIZ(IMusicExternalService.class);
        }
        return (IMusicExternalService) LIZ.getValue();
    }
}
