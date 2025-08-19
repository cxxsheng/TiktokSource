package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMDebugUtils extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public final boolean isDebug() {
        return getDebugConfigUtils().isDebug();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDebugUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!isDebug()) {
        } else {
            throw new RuntimeException(message);
        }
    }
}
