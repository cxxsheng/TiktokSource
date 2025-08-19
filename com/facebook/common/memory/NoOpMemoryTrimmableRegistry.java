package com.facebook.common.memory;

import X.InterfaceC1889020z9F;

/* loaded from: classes32.dex */
public class NoOpMemoryTrimmableRegistry implements InterfaceC1889020z9F {
    public static NoOpMemoryTrimmableRegistry sInstance;

    @Override // X.InterfaceC1889020z9F
    public void registerMemoryTrimmable(MemoryTrimmable memoryTrimmable) {
    }

    public void unregisterMemoryTrimmable(MemoryTrimmable memoryTrimmable) {
    }

    public static synchronized NoOpMemoryTrimmableRegistry getInstance() {
        if (sInstance == null) {
            sInstance = new NoOpMemoryTrimmableRegistry();
        }
        return sInstance;
    }
}
