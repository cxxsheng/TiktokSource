package com.bytedance.unisus.uniservice.tracker;

import com.bytedance.unisus.uniservice.IUnisusService;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class UnisusTrackerService implements IUnisusService {
    private final native void initTrackerNative();

    public abstract void trackerEvent(String str, Map<String, String> map);

    public UnisusTrackerService() {
        initTrackerNative();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void flush(java.nio.ByteBuffer r17) {
        /*
            r16 = this;
            com.bytedance.unisus.proto.Deserializer r10 = new com.bytedance.unisus.proto.Deserializer
            r0 = r17
            r10.<init>(r0)
            java.nio.ByteBuffer r9 = r10.getBuffer()
            int r8 = r9.limit()
            int r5 = r9.position()
        L13:
            if (r5 >= r8) goto Lde
            int r0 = r10.readId()
            int r3 = r9.position()
            r1 = r0 & 7
            java.lang.String r7 = "An operation is not implemented: "
            java.lang.String r6 = "unreachable"
            r0 = 5
            r15 = 2
            r2 = 1
            if (r1 == 0) goto Lb2
            if (r1 == r2) goto Laf
            if (r1 == r15) goto L99
            if (r1 != r0) goto Lca
            int r5 = r3 + 4
        L31:
            r3 = r9
        L32:
            com.bytedance.unisus.proto.tracker.TrackerEvent r13 = new com.bytedance.unisus.proto.tracker.TrackerEvent
            java.lang.String r1 = ""
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r13.<init>(r1, r0)
            com.bytedance.unisus.proto.Deserializer r14 = new com.bytedance.unisus.proto.Deserializer
            r14.<init>(r3)
            java.nio.ByteBuffer r12 = r14.getBuffer()
            int r11 = r12.limit()
            int r3 = r12.position()
        L4e:
            if (r3 >= r11) goto L8b
            int r4 = r14.readId()
            int r3 = r12.position()
            r1 = r4 & 7
            if (r1 == 0) goto L88
            if (r1 == r2) goto L85
            if (r1 == r15) goto L6f
            r0 = 5
            if (r1 != r0) goto Lb6
            int r3 = r3 + 4
        L65:
            r2 = r12
        L66:
            r13._parse(r4, r2)
            r12.position(r3)
            r15 = 2
            r2 = 1
            goto L4e
        L6f:
            int r1 = r14.readVarLen()
            int r3 = r12.position()
            int r3 = r3 + r1
            java.nio.ByteBuffer r2 = r12.slice()
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2.order(r0)
            r2.limit(r1)
            goto L66
        L85:
            int r3 = r3 + 8
            goto L65
        L88:
            int r3 = r3 + 1
            goto L65
        L8b:
            java.lang.String r1 = r13.name
            java.util.Map<java.lang.String, java.lang.String> r0 = r13.params
            r2 = r16
            r2.trackerEvent(r1, r0)
            r9.position(r5)
            goto L13
        L99:
            int r1 = r10.readVarLen()
            int r5 = r9.position()
            int r5 = r5 + r1
            java.nio.ByteBuffer r3 = r9.slice()
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r3.order(r0)
            r3.limit(r1)
            goto L32
        Laf:
            int r5 = r3 + 8
            goto L31
        Lb2:
            int r5 = r3 + 1
            goto L31
        Lb6:
            kotlin.NotImplementedError r1 = new kotlin.NotImplementedError
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        Lca:
            kotlin.NotImplementedError r1 = new kotlin.NotImplementedError
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unisus.uniservice.tracker.UnisusTrackerService.flush(java.nio.ByteBuffer):void");
    }
}
