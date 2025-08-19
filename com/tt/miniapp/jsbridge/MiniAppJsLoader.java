package com.tt.miniapp.jsbridge;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MiniAppJsLoader extends JscLoader {
    public final JsRuntime jsRuntime;

    public final JsRuntime getJsRuntime() {
        return this.jsRuntime;
    }

    @Override // com.tt.miniapp.jsbridge.JscLoader
    public void keyJsLoaded(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.jsRuntime.keyJsLoaded(path);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0093 A[LOOP:0: B:5:0x003c->B:12:0x0093, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009d A[SYNTHETIC] */
    @Override // com.bytedance.unisus.bridge.UniBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSample(java.nio.ByteBuffer r28) {
        /*
            r27 = this;
            java.lang.String r0 = "buf"
            r1 = r28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = r27
            com.tt.miniapp.jsbridge.JsRuntime r7 = r0.jsRuntime
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r0)
            java.nio.CharBuffer r4 = r1.asCharBuffer()
            java.lang.String r0 = "buffer.asCharBuffer()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            r0 = 128(0x80, float:1.794E-43)
            char[] r5 = new char[r0]
            int r0 = r1.capacity()
            r3 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r3, r0)
            r0 = 304(0x130, float:4.26E-43)
            kotlin.ranges.IntProgression r6 = kotlin.ranges.RangesKt.step(r2, r0)
            int r0 = r6.getFirst()
            int r2 = r6.getLast()
            int r10 = r6.getStep()
            if (r10 < 0) goto L9a
            if (r0 > r2) goto L9d
        L3c:
            int r9 = r1.getInt(r0)
            int r6 = r0 >> 1
            int r6 = r6 + 2
            r4.position(r6)
            r4.get(r5, r3, r9)
            int r6 = r0 + 300
            int r8 = r1.getInt(r6)
            java.lang.String r12 = new java.lang.String
            r12.<init>(r5, r3, r9)
            int r6 = r0 + 256
            long r13 = r1.getLong(r6)
            int r6 = r0 + 264
            long r15 = r1.getLong(r6)
            int r6 = r0 + 272
            long r17 = r1.getLong(r6)
            int r6 = r0 + 280
            long r19 = r1.getLong(r6)
            int r6 = r0 + 288
            long r21 = r1.getLong(r6)
            int r6 = r0 + 296
            int r23 = r1.getInt(r6)
            r6 = 268435455(0xfffffff, float:2.5243547E-29)
            r24 = r8 & r6
            if (r8 == 0) goto L95
            r25 = 1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r8 & r6
            if (r8 == 0) goto L97
            r26 = 0
        L89:
            com.bytedance.unisus.unicorn.LoadScriptSample r11 = new com.bytedance.unisus.unicorn.LoadScriptSample
            r11.<init>(r12, r13, r15, r17, r19, r21, r23, r24, r25, r26)
            r7.onJsLoaded(r11)
            if (r0 == r2) goto L9d
            int r0 = r0 + r10
            goto L3c
        L95:
            r25 = 0
        L97:
            r26 = 1
            goto L89
        L9a:
            if (r0 < r2) goto L9d
            goto L3c
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.jsbridge.MiniAppJsLoader.onSample(java.nio.ByteBuffer):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppJsLoader(Context context, JsRuntime jsRuntime) {
        super(context, jsRuntime.baseBundle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        this.jsRuntime = jsRuntime;
    }

    @Override // com.bytedance.unisus.bridge.UniBridge
    public void publish(int i, String event, String data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length() > 524288) {
            JsRuntime jsRuntime = this.jsRuntime;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#publish appId=");
            sb.append(getMiniFileDao().metaInfo.appId);
            sb.append(" event=");
            sb.append(event);
            sb.append(" length=");
            sb.append(data.length());
            jsRuntime.logError("JsRuntime", StringBuilderCache.release(sb));
        }
        this.jsRuntime.publish(event, data, i);
    }
}
