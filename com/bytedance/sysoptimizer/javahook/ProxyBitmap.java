package com.bytedance.sysoptimizer.javahook;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;

/* loaded from: classes21.dex */
public class ProxyBitmap {
    public void recycle() throws Throwable {
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recycle() called ");
        sb.append(this);
        callback.d("ProxyBitmap", StringBuilderCache.release(sb));
        AHook.callOrigin("android.graphics.Bitmap.recycle()V", this, new Object[0]);
    }
}
