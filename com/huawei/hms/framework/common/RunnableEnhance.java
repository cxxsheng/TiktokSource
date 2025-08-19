package com.huawei.hms.framework.common;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class RunnableEnhance implements Runnable {
    public CallbackRunnable _d_p;
    public String parentName = Thread.currentThread().getName();
    public Runnable proxy;

    public String getParentName() {
        return this.parentName;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.proxy.run();
    }

    public RunnableEnhance(Runnable runnable) {
        this.proxy = runnable;
    }
}
