package com.facebook.imagepipeline.memory;

import X.C1889660zAH;
import X.C1889700zAL;
import X.C1889710zAM;
import X.C1889720zAN;
import X.C1889730zAO;
import X.C1889740zAP;
import X.C2399681Iq3;
import X.InterfaceC1889020z9F;
import X.InterfaceC1890790zC6;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;

/* loaded from: classes32.dex */
public class PoolConfig {
    public final int mBitmapPoolMaxBitmapSize;
    public final int mBitmapPoolMaxPoolSize;
    public final C1889730zAO mBitmapPoolParams;
    public final InterfaceC1890790zC6 mBitmapPoolStatsTracker;
    public final String mBitmapPoolType;
    public final C1889730zAO mFlexByteArrayPoolParams;
    public final C1889730zAO mMemoryChunkPoolParams;
    public final InterfaceC1890790zC6 mMemoryChunkPoolStatsTracker;
    public final InterfaceC1889020z9F mMemoryTrimmableRegistry;
    public final C1889730zAO mSmallByteArrayPoolParams;
    public final InterfaceC1890790zC6 mSmallByteArrayPoolStatsTracker;

    public int getBitmapPoolMaxBitmapSize() {
        return this.mBitmapPoolMaxBitmapSize;
    }

    public int getBitmapPoolMaxPoolSize() {
        return this.mBitmapPoolMaxPoolSize;
    }

    public C1889730zAO getBitmapPoolParams() {
        return this.mBitmapPoolParams;
    }

    public InterfaceC1890790zC6 getBitmapPoolStatsTracker() {
        return this.mBitmapPoolStatsTracker;
    }

    public String getBitmapPoolType() {
        return this.mBitmapPoolType;
    }

    public C1889730zAO getFlexByteArrayPoolParams() {
        return this.mFlexByteArrayPoolParams;
    }

    public C1889730zAO getMemoryChunkPoolParams() {
        return this.mMemoryChunkPoolParams;
    }

    public InterfaceC1890790zC6 getMemoryChunkPoolStatsTracker() {
        return this.mMemoryChunkPoolStatsTracker;
    }

    public InterfaceC1889020z9F getMemoryTrimmableRegistry() {
        return this.mMemoryTrimmableRegistry;
    }

    public C1889730zAO getSmallByteArrayPoolParams() {
        return this.mSmallByteArrayPoolParams;
    }

    public InterfaceC1890790zC6 getSmallByteArrayPoolStatsTracker() {
        return this.mSmallByteArrayPoolStatsTracker;
    }

    public static class Builder {
        public int mBitmapPoolMaxBitmapSize;
        public int mBitmapPoolMaxPoolSize;
        public C1889730zAO mBitmapPoolParams;
        public InterfaceC1890790zC6 mBitmapPoolStatsTracker;
        public String mBitmapPoolType;
        public C1889730zAO mFlexByteArrayPoolParams;
        public C1889730zAO mMemoryChunkPoolParams;
        public InterfaceC1890790zC6 mMemoryChunkPoolStatsTracker;
        public InterfaceC1889020z9F mMemoryTrimmableRegistry;
        public C1889730zAO mSmallByteArrayPoolParams;
        public InterfaceC1890790zC6 mSmallByteArrayPoolStatsTracker;

        public Builder() {
        }

        public PoolConfig build() {
            return new PoolConfig(this);
        }

        public Builder setBitmapPoolMaxBitmapSize(int i) {
            this.mBitmapPoolMaxBitmapSize = i;
            return this;
        }

        public Builder setBitmapPoolMaxPoolSize(int i) {
            this.mBitmapPoolMaxPoolSize = i;
            return this;
        }

        public Builder setBitmapPoolType(String str) {
            this.mBitmapPoolType = str;
            return this;
        }

        public Builder setFlexByteArrayPoolParams(C1889730zAO c1889730zAO) {
            this.mFlexByteArrayPoolParams = c1889730zAO;
            return this;
        }

        public Builder setMemoryTrimmableRegistry(InterfaceC1889020z9F interfaceC1889020z9F) {
            this.mMemoryTrimmableRegistry = interfaceC1889020z9F;
            return this;
        }

        public Builder setBitmapPoolParams(C1889730zAO c1889730zAO) {
            Preconditions.checkNotNull(c1889730zAO);
            this.mBitmapPoolParams = c1889730zAO;
            return this;
        }

        public Builder setBitmapPoolStatsTracker(InterfaceC1890790zC6 interfaceC1890790zC6) {
            Preconditions.checkNotNull(interfaceC1890790zC6);
            this.mBitmapPoolStatsTracker = interfaceC1890790zC6;
            return this;
        }

        public Builder setNativeMemoryChunkPoolParams(C1889730zAO c1889730zAO) {
            Preconditions.checkNotNull(c1889730zAO);
            this.mMemoryChunkPoolParams = c1889730zAO;
            return this;
        }

        public Builder setNativeMemoryChunkPoolStatsTracker(InterfaceC1890790zC6 interfaceC1890790zC6) {
            Preconditions.checkNotNull(interfaceC1890790zC6);
            this.mMemoryChunkPoolStatsTracker = interfaceC1890790zC6;
            return this;
        }

        public Builder setSmallByteArrayPoolParams(C1889730zAO c1889730zAO) {
            Preconditions.checkNotNull(c1889730zAO);
            this.mSmallByteArrayPoolParams = c1889730zAO;
            return this;
        }

        public Builder setSmallByteArrayPoolStatsTracker(InterfaceC1890790zC6 interfaceC1890790zC6) {
            Preconditions.checkNotNull(interfaceC1890790zC6);
            this.mSmallByteArrayPoolStatsTracker = interfaceC1890790zC6;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public PoolConfig(Builder builder) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("PoolConfig()");
        }
        C1889730zAO c1889730zAO = builder.mBitmapPoolParams;
        this.mBitmapPoolParams = c1889730zAO == null ? C1889700zAL.get() : c1889730zAO;
        InterfaceC1890790zC6 interfaceC1890790zC6 = builder.mBitmapPoolStatsTracker;
        this.mBitmapPoolStatsTracker = interfaceC1890790zC6 == null ? C1889660zAH.getInstance() : interfaceC1890790zC6;
        C1889730zAO c1889730zAO2 = builder.mFlexByteArrayPoolParams;
        this.mFlexByteArrayPoolParams = c1889730zAO2 == null ? C1889720zAN.get() : c1889730zAO2;
        InterfaceC1889020z9F interfaceC1889020z9F = builder.mMemoryTrimmableRegistry;
        this.mMemoryTrimmableRegistry = interfaceC1889020z9F == null ? NoOpMemoryTrimmableRegistry.getInstance() : interfaceC1889020z9F;
        C1889730zAO c1889730zAO3 = builder.mMemoryChunkPoolParams;
        this.mMemoryChunkPoolParams = c1889730zAO3 == null ? C1889710zAM.get() : c1889730zAO3;
        InterfaceC1890790zC6 interfaceC1890790zC62 = builder.mMemoryChunkPoolStatsTracker;
        this.mMemoryChunkPoolStatsTracker = interfaceC1890790zC62 == null ? C1889660zAH.getInstance() : interfaceC1890790zC62;
        C1889730zAO c1889730zAO4 = builder.mSmallByteArrayPoolParams;
        this.mSmallByteArrayPoolParams = c1889730zAO4 == null ? C1889740zAP.get() : c1889730zAO4;
        InterfaceC1890790zC6 interfaceC1890790zC63 = builder.mSmallByteArrayPoolStatsTracker;
        this.mSmallByteArrayPoolStatsTracker = interfaceC1890790zC63 == null ? C1889660zAH.getInstance() : interfaceC1890790zC63;
        String str = builder.mBitmapPoolType;
        this.mBitmapPoolType = str == null ? "legacy" : str;
        this.mBitmapPoolMaxPoolSize = builder.mBitmapPoolMaxPoolSize;
        int i = builder.mBitmapPoolMaxBitmapSize;
        this.mBitmapPoolMaxBitmapSize = i <= 0 ? 4194304 : i;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }
}
