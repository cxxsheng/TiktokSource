package com.bytedance.vmsdk.jsbridge.utils;

/* loaded from: classes26.dex */
public class NativeHostObjectTest implements NativeHostObject {
    public native long nativeGetHostObject(long j);

    @Override // com.bytedance.vmsdk.jsbridge.utils.NativeHostObject
    public long getPtr(long j) {
        return nativeGetHostObject(j);
    }
}
