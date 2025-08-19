package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.internal.task.ITaskRunnable;

/* loaded from: classes37.dex */
public final class TestUtils$getLastShowMsg$1<T> implements ITaskRunnable {
    public final /* synthetic */ TestUtils a;
    public final /* synthetic */ String b;

    public TestUtils$getLastShowMsg$1(TestUtils testUtils, String str) {
        this.a = testUtils;
        this.b = str;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        return this.a.getIMMsgDaoDelegate().getLastShowMsg(this.b);
    }
}
