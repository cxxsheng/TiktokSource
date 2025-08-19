package com.bytedance.im.core.search;

import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class QueryConversationByMsgResultBuilder extends SingleDaoProvider {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryConversationByMsgResultBuilder(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
