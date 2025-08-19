package com.bytedance.im.core.utils;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MarkAllConversationReadHelper extends MultiInstanceBaseObject {
    public final void markAllConversationRead() {
        executeDB(new DbTaskParams("markAllConversationRead", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.utils.MarkAllConversationReadHelper$markAllConversationRead$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.getStrangerManager().b(true, new IRequestListener<Boolean>() { // from class: com.bytedance.im.core.utils.MarkAllConversationReadHelper$markAllConversationRead$task$1.1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                    }
                });
                List<String> allConversationId = this.a.getIMConversationDaoDelegate().getAllConversationId();
                if (!allConversationId.isEmpty()) {
                    MarkAllConversationReadHelper markAllConversationReadHelper = this.a;
                    Iterator<T> it = allConversationId.iterator();
                    while (it.hasNext()) {
                        markAllConversationReadHelper.getConversationListModel().markConversationRead((String) it.next());
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkAllConversationReadHelper(IMSdkContext sdkContext) {
        super(sdkContext);
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
    }
}
