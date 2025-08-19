package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImStrangeGarbageListAB {
    static {
        new ImStrangeGarbageListAB();
    }

    @JvmStatic
    public static final boolean enable(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_strange_garbage_list", 0, false) == 0) {
            return false;
        }
        return true;
    }
}
