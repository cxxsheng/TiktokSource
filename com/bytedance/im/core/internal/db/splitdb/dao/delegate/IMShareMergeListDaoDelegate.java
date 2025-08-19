package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC582150Mle;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMShareMergeListDaoDelegate extends BaseDaoDelegate implements InterfaceC582150Mle {
    @Override // X.InterfaceC582150Mle
    public final int LIZIZ() {
        return v3().LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMergeListDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC582150Mle
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return v3().insertOrUpdate(model);
    }

    @Override // X.InterfaceC582150Mle
    public final boolean updateMsg(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return v3().updateMsg(message);
    }

    @Override // X.InterfaceC582150Mle
    public final List<ShareMergeMsgDbModel> query(String conversationId, List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        return v3().query(conversationId, msgServerIdList);
    }
}
