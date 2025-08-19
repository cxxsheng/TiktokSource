package com.bytedance.im.core.model;

import X.InterfaceC580720MjL;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ShareMergeOperatorModel extends MultiInstanceBaseObject implements InterfaceC580720MjL {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeOperatorModel(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC580720MjL
    public final void insertOrUpdate(final ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        DbType dbType = DbType.MSG;
        if (controlDbWrite(dbType)) {
            executeWrite("ShareMergeOperator.insertOrUpdate", dbType, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.ShareMergeOperatorModel.insertOrUpdate.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(ShareMergeOperatorModel.this.getIMShareMergeListDaoDelegate().insertOrUpdate(model));
                }
            });
        } else {
            getIMShareMergeListDaoDelegate().insertOrUpdate(model);
        }
    }

    @Override // X.InterfaceC580720MjL
    public final List<ShareMergeMsgDbModel> query(final String conversationId, final List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        return (List) executeReadBlock("ShareMergeOperator.query", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.model.ShareMergeOperatorModel.query.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return ShareMergeOperatorModel.this.getIMShareMergeListDaoDelegate().query(conversationId, msgServerIdList);
            }
        });
    }
}
