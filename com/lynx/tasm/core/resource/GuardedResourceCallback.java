package com.lynx.tasm.core.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;

/* loaded from: classes26.dex */
public abstract class GuardedResourceCallback {
    public volatile boolean mInvoked;
    public final String mUrl;

    public boolean EnsureInvokedOnce() {
        synchronized (this) {
            if (this.mInvoked) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal callback invocation from native. The loaded callback can only be invoked once! The url is ");
                sb.append(this.mUrl);
                LLog.e("LynxResourceLoader", StringBuilderCache.release(sb));
                return false;
            }
            this.mInvoked = true;
            return true;
        }
    }

    public GuardedResourceCallback(String str) {
        this.mUrl = str;
    }
}
