package com.facebook.cache.disk;

import X.C1884100z1J;
import X.C1890600zBn;
import X.C1890850zCC;
import X.C1890860zCD;
import X.InterfaceC1890640zBr;
import X.InterfaceC1890890zCG;
import Y.AComparatorS88S0000000_37;
import android.content.Context;
import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import java.io.File;

/* loaded from: classes32.dex */
public class DiskCacheConfig {
    public final String mBaseDirectoryName;
    public final Supplier<File> mBaseDirectoryPathSupplier;
    public final CacheErrorLogger mCacheErrorLogger;
    public final CacheEventListener mCacheEventListener;
    public String mConfigBaseDirectoryName;
    public Supplier<File> mConfigBaseDirectoryPathSupplier;
    public final Context mContext;
    public final long mDefaultSizeLimit;
    public final InterfaceC1890640zBr mDiskTrimmableRegistry;
    public final InterfaceC1890890zCG mEntryEvictionComparatorSupplier;
    public final float mEvictRatio;
    public final boolean mIndexPopulateAtStartupEnabled;
    public final long mLowDiskSpaceSizeLimit;
    public final long mMinimumSizeLimit;
    public final boolean mNeedEncrypt;
    public final boolean mNeedMD5;
    public final int mVersion;

    public String getBaseDirectoryName() {
        return this.mBaseDirectoryName;
    }

    public Supplier<File> getBaseDirectoryPathSupplier() {
        return this.mBaseDirectoryPathSupplier;
    }

    public CacheErrorLogger getCacheErrorLogger() {
        return this.mCacheErrorLogger;
    }

    public CacheEventListener getCacheEventListener() {
        return this.mCacheEventListener;
    }

    public String getConfigBaseDirectoryName() {
        return this.mConfigBaseDirectoryName;
    }

    public Supplier<File> getConfigBaseDirectoryPathSupplier() {
        return this.mConfigBaseDirectoryPathSupplier;
    }

    public Context getContext() {
        return this.mContext;
    }

    public long getDefaultSizeLimit() {
        return this.mDefaultSizeLimit;
    }

    public InterfaceC1890640zBr getDiskTrimmableRegistry() {
        return this.mDiskTrimmableRegistry;
    }

    public InterfaceC1890890zCG getEntryEvictionComparatorSupplier() {
        return this.mEntryEvictionComparatorSupplier;
    }

    public float getEvictRatio() {
        return this.mEvictRatio;
    }

    public boolean getIndexPopulateAtStartupEnabled() {
        return this.mIndexPopulateAtStartupEnabled;
    }

    public long getLowDiskSpaceSizeLimit() {
        return this.mLowDiskSpaceSizeLimit;
    }

    public long getMinimumSizeLimit() {
        return this.mMinimumSizeLimit;
    }

    public boolean getNeedEncrypt() {
        return this.mNeedEncrypt;
    }

    public boolean getNeedMD5() {
        return this.mNeedMD5;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public static class Builder {
        public String mBaseDirectoryName;
        public Supplier<File> mBaseDirectoryPathSupplier;
        public CacheErrorLogger mCacheErrorLogger;
        public CacheEventListener mCacheEventListener;
        public String mConfigBaseDirectoryName;
        public Supplier<File> mConfigBaseDirectoryPathSupplier;
        public final Context mContext;
        public InterfaceC1890640zBr mDiskTrimmableRegistry;
        public InterfaceC1890890zCG mEntryEvictionComparatorSupplier;
        public float mEvictRatio;
        public boolean mIndexPopulateAtStartupEnabled;
        public long mMaxCacheSize;
        public long mMaxCacheSizeOnLowDiskSpace;
        public long mMaxCacheSizeOnVeryLowDiskSpace;
        public boolean mNeedEncrypt;
        public boolean mNeedMD5;
        public int mVersion;

        public DiskCacheConfig build() {
            boolean z;
            if (this.mBaseDirectoryPathSupplier == null && this.mContext == null) {
                z = false;
            } else {
                z = true;
            }
            Preconditions.checkState(z, "Either a non-null context or a base directory path or supplier must be provided.");
            if (this.mBaseDirectoryPathSupplier == null && this.mContext != null) {
                this.mBaseDirectoryPathSupplier = new Supplier<File>() { // from class: X.0zCA
                    @Override // com.facebook.common.internal.Supplier
                    public final File get() {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ.mContext.getApplicationContext());
                    }
                };
            }
            if (this.mConfigBaseDirectoryPathSupplier == null && this.mContext != null) {
                this.mConfigBaseDirectoryPathSupplier = this.mBaseDirectoryPathSupplier;
            }
            return new DiskCacheConfig(this);
        }

        public Builder setBaseDirectoryName(String str) {
            this.mBaseDirectoryName = str;
            return this;
        }

        public Builder setBaseDirectoryPathSupplier(Supplier<File> supplier) {
            this.mBaseDirectoryPathSupplier = supplier;
            return this;
        }

        public Builder setCacheErrorLogger(CacheErrorLogger cacheErrorLogger) {
            this.mCacheErrorLogger = cacheErrorLogger;
            return this;
        }

        public Builder setCacheEventListener(CacheEventListener cacheEventListener) {
            this.mCacheEventListener = cacheEventListener;
            return this;
        }

        public Builder setConfigBaseDirectoryName(String str) {
            this.mConfigBaseDirectoryName = str;
            return this;
        }

        public Builder setConfigBaseDirectoryPathSupplier(Supplier<File> supplier) {
            this.mConfigBaseDirectoryPathSupplier = supplier;
            return this;
        }

        public Builder setDiskTrimmableRegistry(InterfaceC1890640zBr interfaceC1890640zBr) {
            this.mDiskTrimmableRegistry = interfaceC1890640zBr;
            return this;
        }

        public Builder setEntryEvictionComparatorSupplier(InterfaceC1890890zCG interfaceC1890890zCG) {
            this.mEntryEvictionComparatorSupplier = interfaceC1890890zCG;
            return this;
        }

        public Builder setIndexPopulateAtStartupEnabled(boolean z) {
            this.mIndexPopulateAtStartupEnabled = z;
            return this;
        }

        public Builder setMaxCacheSize(long j) {
            this.mMaxCacheSize = j;
            return this;
        }

        public Builder setMaxCacheSizeOnLowDiskSpace(long j) {
            this.mMaxCacheSizeOnLowDiskSpace = j;
            return this;
        }

        public Builder setMaxCacheSizeOnVeryLowDiskSpace(long j) {
            this.mMaxCacheSizeOnVeryLowDiskSpace = j;
            return this;
        }

        public Builder setNeedEncrypt(boolean z) {
            this.mNeedEncrypt = z;
            return this;
        }

        public Builder setNeedMD5(boolean z) {
            this.mNeedMD5 = z;
            return this;
        }

        public Builder setVersion(int i) {
            this.mVersion = i;
            return this;
        }

        public Builder setBaseDirectoryPath(File file) {
            this.mBaseDirectoryPathSupplier = new C1884100z1J(file);
            return this;
        }

        public Builder setConfigBaseDirectoryPath(File file) {
            this.mConfigBaseDirectoryPathSupplier = new C1884100z1J(file);
            return this;
        }

        public Builder setEvictRatio(float f) {
            if (f > 1.0f) {
                this.mEvictRatio = 1.0f;
                return this;
            }
            if (f < 0.0f) {
                this.mEvictRatio = 0.0f;
                return this;
            }
            this.mEvictRatio = f;
            return this;
        }

        public Builder(Context context) {
            this.mVersion = 1;
            this.mBaseDirectoryName = "image_cache";
            this.mMaxCacheSize = 41943040L;
            this.mEvictRatio = 0.1f;
            this.mMaxCacheSizeOnLowDiskSpace = 10485760L;
            this.mMaxCacheSizeOnVeryLowDiskSpace = 2097152L;
            this.mEntryEvictionComparatorSupplier = new InterfaceC1890890zCG() { // from class: X.0zCE
                @Override // X.InterfaceC1890890zCG
                public final AComparatorS88S0000000_37 get() {
                    return new AComparatorS88S0000000_37(1);
                }
            };
            this.mConfigBaseDirectoryName = "image_config";
            this.mContext = context;
        }
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    public DiskCacheConfig(Builder builder) {
        this.mVersion = builder.mVersion;
        String str = builder.mBaseDirectoryName;
        Preconditions.checkNotNull(str);
        this.mBaseDirectoryName = str;
        Supplier<File> supplier = builder.mBaseDirectoryPathSupplier;
        Preconditions.checkNotNull(supplier);
        this.mBaseDirectoryPathSupplier = supplier;
        this.mDefaultSizeLimit = builder.mMaxCacheSize;
        this.mLowDiskSpaceSizeLimit = builder.mMaxCacheSizeOnLowDiskSpace;
        this.mMinimumSizeLimit = builder.mMaxCacheSizeOnVeryLowDiskSpace;
        this.mEvictRatio = builder.mEvictRatio;
        InterfaceC1890890zCG interfaceC1890890zCG = builder.mEntryEvictionComparatorSupplier;
        Preconditions.checkNotNull(interfaceC1890890zCG);
        this.mEntryEvictionComparatorSupplier = interfaceC1890890zCG;
        CacheErrorLogger cacheErrorLogger = builder.mCacheErrorLogger;
        if (cacheErrorLogger == null) {
            synchronized (C1890850zCC.class) {
                if (C1890850zCC.LIZ == null) {
                    C1890850zCC.LIZ = new C1890850zCC();
                }
                cacheErrorLogger = C1890850zCC.LIZ;
            }
        }
        this.mCacheErrorLogger = cacheErrorLogger;
        CacheEventListener cacheEventListener = builder.mCacheEventListener;
        this.mCacheEventListener = cacheEventListener == null ? C1890860zCD.LIZ() : cacheEventListener;
        InterfaceC1890640zBr interfaceC1890640zBr = builder.mDiskTrimmableRegistry;
        this.mDiskTrimmableRegistry = interfaceC1890640zBr == null ? C1890600zBn.LIZ() : interfaceC1890640zBr;
        this.mContext = builder.mContext;
        this.mIndexPopulateAtStartupEnabled = builder.mIndexPopulateAtStartupEnabled;
        this.mNeedMD5 = builder.mNeedMD5;
        this.mNeedEncrypt = builder.mNeedEncrypt;
        this.mConfigBaseDirectoryName = builder.mConfigBaseDirectoryName;
        this.mConfigBaseDirectoryPathSupplier = builder.mConfigBaseDirectoryPathSupplier;
    }
}
