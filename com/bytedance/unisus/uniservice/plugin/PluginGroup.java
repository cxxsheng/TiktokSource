package com.bytedance.unisus.uniservice.plugin;

import com.bytedance.unisus.proto.Serializer;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.proto.plugin.PrefetchResult;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.uniservice.ErrorCodeException;
import java.nio.ByteBuffer;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS536S0200000_11;

/* loaded from: classes4.dex */
public final class PluginGroup implements AutoCloseable {
    public final long ptr;

    public enum State {
        OK,
        NotLoaded,
        Pending,
        NoPluginInfo,
        FileNotFound,
        IOError,
        Unavailable
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        PluginManager.nativeClosePluginGroup(this.ptr);
    }

    public final boolean checkIndustryPluginVersion(String str) {
        return PluginManager.nativeCheckIndustryPluginVersion(this.ptr, str);
    }

    public final State getPackageState(String str) {
        return State.values()[PluginManager.nativeGetPkgState(this.ptr, str)];
    }

    public final PluginInfo open(String str) {
        Object objNativeOpenFromGroup = PluginManager.nativeOpenFromGroup(this.ptr, str);
        if (objNativeOpenFromGroup != null) {
            return (PluginInfo) objNativeOpenFromGroup;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.unisus.uniservice.plugin.PluginInfo");
    }

    public final void useRemotePlugin(String str, String str2) {
        PluginManager.nativeUseRemotePlugin(this.ptr, str, str2);
    }

    public final State getFileState(String str, String str2) {
        return State.values()[PluginManager.nativeGetFileState(this.ptr, str, str2)];
    }

    public final void prefetchPlugins(String[] strArr, final Function1<? super PrefetchResult[], Unit> function1) {
        if (strArr.length == 0) {
            function1.invoke(new PrefetchResult[0]);
        } else {
            PluginManager.nativePrefetchPlugins(this.ptr, strArr, new Function1<ByteBuffer, Unit>() { // from class: com.bytedance.unisus.uniservice.plugin.PluginGroup.prefetchPlugins.1
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[SYNTHETIC] */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.nio.ByteBuffer r18) {
                    /*
                        r17 = this;
                        r1 = r18
                        java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
                        r0 = 0
                        com.bytedance.unisus.proto.plugin.PrefetchResult[] r12 = new com.bytedance.unisus.proto.plugin.PrefetchResult[r0]
                        com.bytedance.unisus.proto.Deserializer r13 = new com.bytedance.unisus.proto.Deserializer
                        r13.<init>(r1)
                        java.nio.ByteBuffer r11 = r13.getBuffer()
                        int r10 = r11.limit()
                        int r1 = r11.position()
                    L18:
                        if (r1 >= r10) goto Ldf
                        int r4 = r13.readId()
                        int r2 = r11.position()
                        r1 = r4 & 7
                        java.lang.String r9 = "An operation is not implemented: "
                        java.lang.String r8 = "unreachable"
                        r0 = 5
                        r14 = 2
                        r7 = 1
                        if (r1 == 0) goto Lb4
                        if (r1 == r7) goto Lb1
                        if (r1 == r14) goto L9b
                        if (r1 != r0) goto Lcb
                        int r1 = r2 + 4
                    L36:
                        r3 = r11
                    L37:
                        r0 = 10
                        if (r4 != r0) goto L96
                        com.bytedance.unisus.proto.plugin.PrefetchResult r15 = new com.bytedance.unisus.proto.plugin.PrefetchResult
                        r4 = 0
                        r2 = 0
                        java.lang.String r0 = ""
                        r15.<init>(r0, r2, r2, r4)
                        com.bytedance.unisus.proto.Deserializer r6 = new com.bytedance.unisus.proto.Deserializer
                        r6.<init>(r3)
                        java.nio.ByteBuffer r5 = r6.getBuffer()
                        int r4 = r5.limit()
                        int r2 = r5.position()
                    L55:
                        if (r2 >= r4) goto L92
                        int r3 = r6.readId()
                        int r16 = r5.position()
                        r2 = r3 & 7
                        if (r2 == 0) goto L8f
                        if (r2 == r7) goto L8c
                        if (r2 == r14) goto L76
                        r0 = 5
                        if (r2 != r0) goto Lb7
                        int r2 = r16 + 4
                    L6c:
                        r14 = r5
                    L6d:
                        r15._parse(r3, r14)
                        r5.position(r2)
                        r14 = 2
                        r7 = 1
                        goto L55
                    L76:
                        int r7 = r6.readVarLen()
                        int r2 = r5.position()
                        int r2 = r2 + r7
                        java.nio.ByteBuffer r14 = r5.slice()
                        java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
                        r14.order(r0)
                        r14.limit(r7)
                        goto L6d
                    L8c:
                        int r2 = r16 + 8
                        goto L6c
                    L8f:
                        int r2 = r16 + 1
                        goto L6c
                    L92:
                        java.lang.Object[] r12 = kotlin.collections.ArraysKt.plus(r12, r15)
                    L96:
                        r11.position(r1)
                        goto L18
                    L9b:
                        int r2 = r13.readVarLen()
                        int r1 = r11.position()
                        int r1 = r1 + r2
                        java.nio.ByteBuffer r3 = r11.slice()
                        java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
                        r3.order(r0)
                        r3.limit(r2)
                        goto L37
                    Lb1:
                        int r1 = r2 + 8
                        goto L36
                    Lb4:
                        int r1 = r2 + 1
                        goto L36
                    Lb7:
                        kotlin.NotImplementedError r1 = new kotlin.NotImplementedError
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0.append(r9)
                        r0.append(r8)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        r1.<init>(r0)
                        throw r1
                    Lcb:
                        kotlin.NotImplementedError r1 = new kotlin.NotImplementedError
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0.append(r9)
                        r0.append(r8)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        r1.<init>(r0)
                        throw r1
                    Ldf:
                        r0 = r17
                        kotlin.jvm.functions.Function1 r0 = r2
                        r0.invoke(r12)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unisus.uniservice.plugin.PluginGroup.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    public PluginGroup(String str, PackageInfo[] packageInfoArr) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        Serializer serializer = new Serializer(byteBufferAlloc);
        serializer.invoke(1, str);
        for (PackageInfo packageInfo : packageInfoArr) {
            serializer.invoke(2, (Function0<Unit>) new ALambdaS536S0200000_11(serializer, packageInfo, 70));
        }
        this.ptr = PluginManager.nativeCreatePluginGroup(serializer.crop());
        BufferPool.release(byteBufferAlloc);
    }

    public final void waitForFile(String str, String str2, Function1<? super ErrorCodeException, Unit> function1) {
        PluginManager.nativeWaitForFile(this.ptr, str, str2, function1);
    }
}
