package com.bytedance.geckox;

import X.C1293000jdv;
import X.C1540660q5N;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import java.util.concurrent.Executor;

/* loaded from: classes26.dex */
public class BaseGeckoConfig {
    public Long mAppId;
    public String mAppVersion;
    public final Context mContext;
    public String mDeviceId;
    public String mHost;
    public INetWork mNetWork;
    public final IStatisticMonitor mStatisticMonitor;
    public final boolean mUseMMap;

    public String getRegion() {
        return "";
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getHost() {
        return this.mHost;
    }

    public INetWork getNetWork() {
        return this.mNetWork;
    }

    public IStatisticMonitor getStatisticMonitor() {
        return this.mStatisticMonitor;
    }

    public boolean isUseMMap() {
        return this.mUseMMap;
    }

    public long getAppId() {
        return this.mAppId.longValue();
    }

    public static class BaseGeckoConfigBuilder<T extends BaseGeckoConfigBuilder> {
        public Long appId;
        public String appVersion;
        public Context context;
        public String deviceId;
        public String host;
        public INetWork netWork;
        public IStatisticMonitor statisticMonitor;
        public boolean useMMap = true;

        public T checkUpdateExecutor(Executor executor) {
            return this;
        }

        public T region(String str) {
            return this;
        }

        public T updateExecutor(Executor executor) {
            return this;
        }

        public T appVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public T deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public T host(String str) {
            this.host = str;
            return this;
        }

        public T netStack(INetWork iNetWork) {
            this.netWork = iNetWork;
            return this;
        }

        public T statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            this.statisticMonitor = iStatisticMonitor;
            return this;
        }

        public T useMMap(boolean z) {
            this.useMMap = z;
            return this;
        }

        public T appId(long j) {
            this.appId = Long.valueOf(j);
            return this;
        }

        public BaseGeckoConfigBuilder(Context context) {
            this.context = context;
        }
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setHost(String str) {
        this.mHost = str;
    }

    public void setNetWork(INetWork iNetWork) {
        this.mNetWork = iNetWork;
    }

    public void setAppId(long j) {
        this.mAppId = Long.valueOf(j);
    }

    public BaseGeckoConfig(BaseGeckoConfigBuilder baseGeckoConfigBuilder) {
        Context context = baseGeckoConfigBuilder.context;
        this.mContext = context;
        if (context != null) {
            this.mAppId = baseGeckoConfigBuilder.appId;
            if (TextUtils.isEmpty(baseGeckoConfigBuilder.appVersion)) {
                this.mAppVersion = C1540660q5N.LIZ(context);
            } else {
                this.mAppVersion = baseGeckoConfigBuilder.appVersion;
            }
            this.mDeviceId = baseGeckoConfigBuilder.deviceId;
            String str = baseGeckoConfigBuilder.host;
            this.mHost = str;
            if (!TextUtils.isEmpty(str)) {
                if (this.mAppId != null) {
                    if (!TextUtils.isEmpty(this.mDeviceId)) {
                        INetWork iNetWork = baseGeckoConfigBuilder.netWork;
                        if (iNetWork == null) {
                            this.mNetWork = new C1293000jdv();
                        } else {
                            this.mNetWork = iNetWork;
                        }
                        this.mUseMMap = baseGeckoConfigBuilder.useMMap;
                        this.mStatisticMonitor = baseGeckoConfigBuilder.statisticMonitor;
                        return;
                    }
                    throw new IllegalArgumentException("deviceId key empty");
                }
                throw new IllegalArgumentException("appId is null");
            }
            throw new IllegalArgumentException("host is null");
        }
        throw new IllegalArgumentException("context == null");
    }
}
