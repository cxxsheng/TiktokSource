package com.bytedance.im.core.exp;

import X.InterfaceC20435314qy;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkLoadOlderMsgWithLeakAB {
    static {
        new ImSdkLoadOlderMsgWithLeakAB();
    }

    @JvmStatic
    public static final boolean LIZ(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        boolean zLIZ = ABSettingsManager.LIZ(context, "im_sdk_load_older_with_leak_fix", false, false);
        InterfaceC20435314qy iMLogInternal = context.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSdkLoadOlderMsgWithLeakAB value=");
        sb.append(zLIZ);
        iMLogInternal.i(StringBuilderCache.release(sb));
        return zLIZ;
    }
}
