package com.bytedance.im.core.internal.db.splitdb.transaction;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MultiDBTransactionOperateManager extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDBTransactionOperateManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
