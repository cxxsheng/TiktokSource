package com.bytedance.sysoptimizer.javahook;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class ProxyFrameData {
    public Object update(long j, Object obj) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update() called with: frameTimeNanos = [");
        sb.append(j);
        sb.append("], vsyncEventData = [");
        sb.append(obj);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        Object objCallOrigin = AHook.callOrigin("android.view.Choreographer$FrameData.update(JLandroid/view/DisplayEventReceiver$VsyncEventData;)Landroid/view/Choreographer$FrameTimeline;", this, Long.valueOf(j), obj);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", o = [");
        sb2.append(objCallOrigin);
        sb2.append("]");
        AHook.getCallback().e("ProxyFrameData", StringBuilderCache.release(sb2), new Throwable());
        return objCallOrigin;
    }
}
