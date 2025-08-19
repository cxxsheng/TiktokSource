package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC580950Mji;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMCopyShareMergeListDaoDelegate extends BaseDaoDelegate implements InterfaceC580950Mji {
    @Override // X.InterfaceC580950Mji
    public final int LIZIZ() {
        return q3().LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCopyShareMergeListDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC580950Mji
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return q3().insertOrUpdate(model);
    }

    @Override // X.InterfaceC580950Mji
    public final boolean LJJJIL(Message message, long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        return q3().LJJJIL(message, j);
    }

    @Override // X.InterfaceC580950Mji
    public final List<ShareMergeMsgDbModel> LJ(long j, String conversationId, List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        return q3().LJ(j, conversationId, msgServerIdList);
    }
}
