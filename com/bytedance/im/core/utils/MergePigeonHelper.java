package com.bytedance.im.core.utils;

import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MergePigeonHelper {
    static {
        new MergePigeonHelper();
    }

    @JvmStatic
    public static final void LIZ(MultiInstanceBaseObject multiInstanceBaseObject, Runnable block) {
        Intrinsics.checkNotNullParameter(multiInstanceBaseObject, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (multiInstanceBaseObject.imSdkContext.LIZ.getBid() == InitConfig.Bid.PIGEON) {
            block.run();
        }
    }
}
