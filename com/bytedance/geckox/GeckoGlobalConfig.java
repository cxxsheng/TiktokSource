package com.bytedance.geckox;

import android.content.Context;
import android.util.Pair;
import com.bytedance.geckox.BaseGeckoConfig;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes26.dex */
public class GeckoGlobalConfig extends BaseGeckoConfig {
    public final String mAppChannel;
    public final long mAppColdStartTime;
    public final ENVType mEnv;
    public final IMonitorConfig mMonitorConfig;
    public final IRequestTagHeaderProvider mRequestTagHeaderProvider;

    public interface IMonitorConfig {
        String getChannel();

        Map<String, String> getCommonParams();

        String getMonitorHost();

        String getPackageId();

        String getUpdateVersionCode();

        boolean isOversea();
    }

    public interface IRequestTagHeaderProvider {
        Pair<String, String> getRequestTagHeader(boolean z);
    }

    public enum ENVType {
        BOE(1),
        DEV(1),
        PROD(2);

        public int val;

        public int getVal() {
            return this.val;
        }

        ENVType(int i) {
            this.val = i;
        }
    }

    public String getAppChannel() {
        return this.mAppChannel;
    }

    public long getAppColdStartTime() {
        return this.mAppColdStartTime;
    }

    public ENVType getEnv() {
        return this.mEnv;
    }

    public IMonitorConfig getMonitorConfig() {
        return this.mMonitorConfig;
    }

    public IRequestTagHeaderProvider getRequestTagHeaderProvider() {
        return this.mRequestTagHeaderProvider;
    }

    public static class Builder extends BaseGeckoConfig.BaseGeckoConfigBuilder<Builder> {
        public String appChannel;
        public long appColdStartTime;
        public ENVType env;
        public IMonitorConfig monitorConfig;
        public IRequestTagHeaderProvider requestTagHeaderProvider;

        public GeckoGlobalConfig build() {
            return new GeckoGlobalConfig(this);
        }

        public Builder appChannel(String str) {
            this.appChannel = str;
            return this;
        }

        public Builder appColdStartTime(long j) {
            this.appColdStartTime = j;
            return this;
        }

        public Builder env(ENVType eNVType) {
            this.env = eNVType;
            return this;
        }

        public Builder monitorConfig(IMonitorConfig iMonitorConfig) {
            this.monitorConfig = iMonitorConfig;
            return this;
        }

        public Builder requestTagHeaderProvider(IRequestTagHeaderProvider iRequestTagHeaderProvider) {
            this.requestTagHeaderProvider = iRequestTagHeaderProvider;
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

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder appId(long j) {
            super.appId(j);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder appVersion(String str) {
            super.appVersion(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder checkUpdateExecutor(Executor executor) {
            super.checkUpdateExecutor(executor);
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

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder netStack(INetWork iNetWork) {
            super.netStack(iNetWork);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder region(String str) {
            super.region(str);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            super.statisticMonitor(iStatisticMonitor);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder updateExecutor(Executor executor) {
            super.updateExecutor(executor);
            return this;
        }

        @Override // com.bytedance.geckox.BaseGeckoConfig.BaseGeckoConfigBuilder
        public Builder useMMap(boolean z) {
            super.useMMap(z);
            return this;
        }
    }

    @Override // com.bytedance.geckox.BaseGeckoConfig
    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    @Override // com.bytedance.geckox.BaseGeckoConfig
    public void setHost(String str) {
        this.mHost = str;
    }

    public GeckoGlobalConfig(Builder builder) {
        super(builder);
        ENVType eNVType = builder.env;
        this.mEnv = eNVType;
        if (eNVType != null) {
            this.mRequestTagHeaderProvider = builder.requestTagHeaderProvider;
            this.mMonitorConfig = builder.monitorConfig;
            this.mAppChannel = builder.appChannel;
            long j = builder.appColdStartTime;
            if (j == 0) {
                this.mAppColdStartTime = System.currentTimeMillis();
                return;
            } else {
                this.mAppColdStartTime = j;
                return;
            }
        }
        throw new IllegalArgumentException("env is required");
    }
}
