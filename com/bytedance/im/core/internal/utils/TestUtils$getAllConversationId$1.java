package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.internal.task.ITaskRunnable;

/* loaded from: classes37.dex */
public final class TestUtils$getAllConversationId$1<T> implements ITaskRunnable {
    public final /* synthetic */ TestUtils a;

    public TestUtils$getAllConversationId$1(TestUtils testUtils) {
        this.a = testUtils;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        return this.a.getIMConversationDaoDelegate().getAllConversationId();
    }
}
