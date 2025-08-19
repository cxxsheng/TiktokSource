package com.ss.optimizer.live.sdk.base;

import android.util.Pair;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class LiveSDKConfig {
    public final String apiHost;
    public final List<Pair<String, String>> commonParams;
    public final IHttpExecutor httpExecutor;
    public final ThreadPoolExecutor mCustomThreadPool;
    public final boolean mEnableTfoPreconnect;
    public final Map<String, Integer> mRequestRetryConfig;
    public long mRequestRetryInterval;
    public int mRequestRetryMaxTimes;
    public final String projectKey;

    public static class Builder {
        public String apiHost;
        public ThreadPoolExecutor customThreadPool;
        public String deviceId;
        public boolean enableTfoPreconnect;
        public IHttpExecutor httpExecutor;
        public String projectKey;
        public Map<String, Integer> requestRetryConfig;
        public int updateVersionCode;

        public LiveSDKConfig build() {
            return new LiveSDKConfig(this);
        }

        public Builder setApiHost(String str) {
            this.apiHost = str;
            return this;
        }

        public Builder setCustomThreadPool(ThreadPoolExecutor threadPoolExecutor) {
            this.customThreadPool = threadPoolExecutor;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setEnableTfoPreconnect(boolean z) {
            this.enableTfoPreconnect = z;
            return this;
        }

        public Builder setHttpExecutor(IHttpExecutor iHttpExecutor) {
            this.httpExecutor = iHttpExecutor;
            return this;
        }

        public Builder setProjectKey(String str) {
            this.projectKey = str;
            return this;
        }

        public Builder setRequestRetryConfig(Map<String, Integer> map) {
            this.requestRetryConfig = map;
            return this;
        }

        public Builder setUpdateVersionCode(int i) {
            this.updateVersionCode = i;
            return this;
        }
    }

    public LiveSDKConfig(Builder builder) {
        this.mRequestRetryInterval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.mRequestRetryMaxTimes = 5;
        String str = builder.projectKey;
        this.projectKey = str;
        this.apiHost = builder.apiHost;
        IHttpExecutor iHttpExecutor = builder.httpExecutor;
        if (iHttpExecutor == null) {
            this.httpExecutor = new IHttpExecutor() { // from class: X.0H1K
                @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                public final String executeGet(String str2) {
                    throw new RuntimeException("no implementation");
                }

                @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                public final String executePost(String str2, byte[] bArr, String str3, String str4) {
                    throw new RuntimeException("no implementation");
                }
            };
        } else {
            this.httpExecutor = iHttpExecutor;
        }
        ArrayList arrayList = new ArrayList();
        this.commonParams = arrayList;
        if (str != null) {
            arrayList.add(Pair.create("ProjectKey", str));
        }
        String str2 = builder.deviceId;
        if (str2 != null) {
            arrayList.add(Pair.create("DeviceId", str2));
        }
        this.mCustomThreadPool = builder.customThreadPool;
        this.mEnableTfoPreconnect = builder.enableTfoPreconnect;
        Map<String, Integer> map = builder.requestRetryConfig;
        this.mRequestRetryConfig = map;
        if (map != null) {
            if (map.containsKey("request_retry_interval")) {
                this.mRequestRetryInterval = map.get("request_retry_interval").intValue();
            }
            if (map.containsKey("request_max_retry_times")) {
                this.mRequestRetryMaxTimes = map.get("request_max_retry_times").intValue();
            }
        }
    }
}
