package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.client.IMEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes37.dex */
public final class TestUtils$rebuildData$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TestUtils a;

    public TestUtils$rebuildData$1(TestUtils testUtils) {
        this.a = testUtils;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getContext() != null) {
            this.a.getIMClient().logout("rebuildData");
            this.a.getSPUtils().i3(null);
            this.a.getIMClient().login("rebuildData", IMEnum.LoginSdkSource.INTERNAL);
        }
    }
}
