package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20374414h9;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSubInfoDaoDelegate extends BaseDaoDelegate implements InterfaceC20374414h9 {
    @Override // X.InterfaceC20374414h9
    public final void deleteClosedSubConv() {
        ((IIMConversationSubInfoDao) this.d.getValue()).deleteClosedSubConv();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSubInfoDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20374414h9
    public final ConversationSubInfo get(long j) {
        return ((IIMConversationSubInfoDao) this.d.getValue()).get(j);
    }

    @Override // X.InterfaceC20374414h9
    public final boolean insertOrUpdate(ConversationSubInfo conversationSubInfo) {
        Intrinsics.checkNotNullParameter(conversationSubInfo, "conversationSubInfo");
        return ((IIMConversationSubInfoDao) this.d.getValue()).insertOrUpdate(conversationSubInfo);
    }
}
