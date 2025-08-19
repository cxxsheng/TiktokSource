package com.bytedance.im.core.exp;

import com.bytedance.im.core.abtest.UnusedUnencryptedDbClearConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkUnusedUnencryptedDbClearAB {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImSdkUnusedUnencryptedDbClearAB();
    }

    @JvmStatic
    public static final UnusedUnencryptedDbClearConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            return new UnusedUnencryptedDbClearConfig(false, TimeUnit.SECONDS.toMillis(30L));
        }
        return new UnusedUnencryptedDbClearConfig(true, TimeUnit.SECONDS.toMillis(30L));
    }
}
