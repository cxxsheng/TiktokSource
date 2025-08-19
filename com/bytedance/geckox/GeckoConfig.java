package com.bytedance.geckox;

import X.C1560090qai;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.BaseGeckoConfig;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes26.dex */
public class GeckoConfig extends BaseGeckoConfig {
    public final List<String> mAccessKeys;
    public final C1560090qai mCacheConfig;
    public final File resRootDir;

    public List<String> getAccessKeys() {
        return this.mAccessKeys;
    }

    public C1560090qai getCacheConfig() {
        return this.mCacheConfig;
    }

    public File getResRootDir() {
        return this.resRootDir;
    }

    public static class Builder extends BaseGeckoConfig.BaseGeckoConfigBuilder<Builder> {
        public List<String> mAccessKeys;
        public C1560090qai mCacheConfig;
        public File resRootDir;

        public Builder allLocalAccessKeys(String... strArr) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder appVersion(String str) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder checkUpdateExecutor(Executor executor) {
            return this;
        }

        public Builder isLoopCheck(boolean z) {
            return this;
        }

        public Builder needServerMonitor(boolean z) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder netStack(INetWork iNetWork) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder region(String str) {
            return this;
        }

        public Builder setEnableSync(boolean z) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            return this;
        }

        public Builder uid(String str) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder updateExecutor(Executor executor) {
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder useMMap(boolean z) {
            return this;
        }

        public GeckoConfig build() {
            return new GeckoConfig(this);
        }

        public Builder cacheConfig(C1560090qai c1560090qai) {
            this.mCacheConfig = c1560090qai;
            return this;
        }

        public Builder resRootDir(File file) {
            this.resRootDir = file;
            return this;
        }

        public Builder(Context context) {
            super(context.getApplicationContext());
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder appId(long j) {
            appId(j);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder appVersion(String str) {
            appVersion(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder checkUpdateExecutor(Executor executor) {
            checkUpdateExecutor(executor);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder deviceId(String str) {
            deviceId(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder host(String str) {
            host(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder netStack(INetWork iNetWork) {
            netStack(iNetWork);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder region(String str) {
            region(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            statisticMonitor(iStatisticMonitor);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder updateExecutor(Executor executor) {
            updateExecutor(executor);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public /* bridge */ /* synthetic */ BaseGeckoConfig.BaseGeckoConfigBuilder useMMap(boolean z) {
            useMMap(z);
            return this;
        }

        public Builder accessKey(String... strArr) {
            if (strArr != null && strArr.length >= 1) {
                this.mAccessKeys = Arrays.asList(strArr);
            }
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder appId(long j) {
            super.appId(j);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder deviceId(String str) {
            super.deviceId(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder host(String str) {
            super.host(str);
            return this;
        }
    }

    public String getAccessKey() {
        return this.mAccessKeys.get(0);
    }

    public GeckoConfig(Builder builder) {
        super(builder);
        List<String> list = builder.mAccessKeys;
        this.mAccessKeys = list;
        this.mCacheConfig = builder.mCacheConfig;
        File file = builder.resRootDir;
        if (file == null) {
            this.resRootDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(getContext()), "gecko_offline_res_x");
        } else {
            this.resRootDir = file;
        }
        if (list != null && !list.isEmpty()) {
        } else {
            throw new IllegalArgumentException("accessKey is empty");
        }
    }
}
