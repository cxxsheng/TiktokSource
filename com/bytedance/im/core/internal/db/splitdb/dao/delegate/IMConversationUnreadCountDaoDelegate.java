package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20412514nI;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationUnreadCountDaoDelegate extends BaseDaoDelegate implements InterfaceC20412514nI {
    @Override // X.InterfaceC20412514nI
    public final boolean clearTableData() {
        return ((IIMConversationUnreadCountDao) this.o.getValue()).clearTableData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationUnreadCountDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20412514nI
    public final boolean LJJJJIZL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return ((IIMConversationUnreadCountDao) this.o.getValue()).LJJJJIZL(conversation);
    }
}
