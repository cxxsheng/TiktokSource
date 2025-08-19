package com.bytedance.im.core.ext;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class SafeTask<T> extends MultiInstanceBaseObject {
    public final long a;

    public final void g3() {
        getIMDebugUtils().g3("mRealTask not found, must call wrap()");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeTask(long j, IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = j;
    }
}
