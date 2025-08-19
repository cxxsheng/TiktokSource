package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import com.bytedance.im.core.internal.db.splitdb.SplitDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseSplitDaoDelegate extends SplitDaoProvider {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSplitDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
