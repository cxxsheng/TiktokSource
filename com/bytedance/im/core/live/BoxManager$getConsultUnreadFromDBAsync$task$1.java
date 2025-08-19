package com.bytedance.im.core.live;

import com.bytedance.im.core.internal.task.ITaskRunnable;

/* loaded from: classes37.dex */
public final class BoxManager$getConsultUnreadFromDBAsync$task$1<T> implements ITaskRunnable {
    public final /* synthetic */ BoxManager a;
    public final /* synthetic */ String b;

    public BoxManager$getConsultUnreadFromDBAsync$task$1(BoxManager boxManager, String str) {
        this.a = boxManager;
        this.b = str;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        return Long.valueOf(this.a.getIMConversationDaoDelegate().getConversationUnreadCount(this.a.getIMConversationCoreDaoDelegate().getConsultConversationId(this.b)));
    }
}
