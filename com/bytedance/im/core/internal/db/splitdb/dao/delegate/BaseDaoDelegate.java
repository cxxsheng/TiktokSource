package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseDaoDelegate extends SingleDaoProvider {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
