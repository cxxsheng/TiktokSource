package com.bytedance.avframework.live;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class VeLiveVideoFrame {
    public final long LIZ = System.currentTimeMillis() * 1000;
    public final AtomicInteger LIZIZ = new AtomicInteger(1);
    public String LIZJ;

    public final String toString() {
        if (this.LIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VeLiveVideoFrame: size(");
            sb.append(0);
            sb.append("x");
            sb.append(0);
            sb.append("), pts(");
            sb.append(this.LIZ);
            sb.append(") ");
            this.LIZJ = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append("type(");
            sb2.append((Object) null);
            sb2.append(") ");
            this.LIZJ = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZJ);
            sb3.append("fmt(");
            sb3.append((Object) null);
            sb3.append(") ");
            this.LIZJ = StringBuilderCache.release(sb3);
            if (VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeTexture == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LIZJ);
                sb4.append("tex(");
                sb4.append(0);
                sb4.append(") ");
                this.LIZJ = StringBuilderCache.release(sb4);
            } else if (VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeByteBuffer == null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LIZJ);
                sb5.append("buf(");
                sb5.append("null");
                sb5.append(") ");
                this.LIZJ = StringBuilderCache.release(sb5);
            } else if (VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeByteArray == null) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LIZJ);
                sb6.append("data(");
                sb6.append(0);
                sb6.append(") ");
                this.LIZJ = StringBuilderCache.release(sb6);
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(this.LIZJ);
        sb7.append("refCount(");
        sb7.append(this.LIZIZ.get());
        sb7.append(")");
        return StringBuilderCache.release(sb7);
    }
}
