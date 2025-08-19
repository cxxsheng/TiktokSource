package com.bytedance.im.core.model;

import X.InterfaceC580710MjK;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CopyShareMergeOperatorModel extends MultiInstanceBaseObject implements InterfaceC580710MjK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyShareMergeOperatorModel(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC580710MjK
    public final void insertOrUpdate(final ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        DbType dbType = DbType.MSG;
        if (controlDbWrite(dbType)) {
            executeWrite("CopyShareMergeOperator.insertOrUpdate", dbType, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.CopyShareMergeOperatorModel.insertOrUpdate.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(CopyShareMergeOperatorModel.this.getIMCopyShareMergeListDaoDelegate().insertOrUpdate(model));
                }
            });
        } else {
            getIMCopyShareMergeListDaoDelegate().insertOrUpdate(model);
        }
    }

    @Override // X.InterfaceC580710MjK
    public final List<ShareMergeMsgDbModel> LJ(final long j, final String conversationId, final List<Long> msgServerIdList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgServerIdList, "msgServerIdList");
        return (List) executeReadBlock("CopyShareMergeOperator.query", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.model.CopyShareMergeOperatorModel$query$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMCopyShareMergeListDaoDelegate().LJ(j, conversationId, msgServerIdList);
            }
        });
    }
}
