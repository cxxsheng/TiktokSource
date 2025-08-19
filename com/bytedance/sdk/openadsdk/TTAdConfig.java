package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.live.ITTLiveTokenInjectionAuth;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class TTAdConfig implements AdConfig {
    public boolean aq;
    public String b;
    public boolean c;
    public int dz;
    public String fo;
    public boolean i;
    public boolean o;
    public boolean q;
    public ITTLiveTokenInjectionAuth qp;
    public Map<String, Object> qu;
    public String rh;
    public int rr;

    /* renamed from: t, reason: collision with root package name */
    public TTCustomController f8115t;
    public int[] xu;
    public int yb;
    public String yv;
    public boolean z;

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String[] getNeedClearTaskReset() {
        return new String[0];
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isAsyncInit() {
        return true;
    }

    public void setAsyncInit(boolean z) {
    }

    public void setNeedClearTaskReset(String... strArr) {
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppId() {
        return this.yv;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppName() {
        return this.fo;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public TTCustomController getCustomController() {
        return this.f8115t;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getData() {
        return this.rh;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int[] getDirectDownloadNetworkType() {
        return this.xu;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public ITTLiveTokenInjectionAuth getInjectionAuth() {
        return this.qp;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getKeywords() {
        return this.b;
    }

    public int getThemeStatus() {
        return this.yb;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getTitleBarTheme() {
        return this.dz;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isAllowShowNotify() {
        return this.q;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isAllowShowPageWhenScreenLock() {
        return this.c;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isDebug() {
        return this.aq;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isPaid() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isSupportMultiProcess() {
        return this.o;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isUseTextureView() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public AdConfig.SdkInfo getSdkInfo() {
        return new AdConfig.SdkInfo() { // from class: com.bytedance.sdk.openadsdk.TTAdConfig.1
            @Override // com.bytedance.sdk.openadsdk.AdConfig.SdkInfo
            public boolean isPlugin() {
                return true;
            }

            @Override // com.bytedance.sdk.openadsdk.AdConfig.SdkInfo
            public String pluginName() {
                return "com.byted.pangle";
            }

            @Override // com.bytedance.sdk.openadsdk.AdConfig.SdkInfo
            public int sdkVersionCode() {
                return BuildConfig.VERSION_CODE;
            }

            @Override // com.bytedance.sdk.openadsdk.AdConfig.SdkInfo
            public String sdkVersionName() {
                return BuildConfig.VERSION_NAME;
            }
        };
    }

    public TTAdConfig() {
        this.q = true;
        this.i = true;
        HashMap map = new HashMap();
        this.qu = map;
        map.put("_sdk_is_p_", Boolean.TRUE);
        this.qu.put("_sdk_v_c_", Integer.valueOf(BuildConfig.VERSION_CODE));
        this.qu.put("_sdk_v_n_", BuildConfig.VERSION_NAME);
        this.qu.put("_sdk_p_n_", "com.byted.pangle");
    }

    public static class Builder {
        public boolean aq;
        public String b;
        public boolean c;
        public int dz;
        public String fo;
        public ITTLiveTokenInjectionAuth jd;
        public boolean o;
        public int pj;
        public boolean qu;
        public String rh;
        public String[] rr;

        /* renamed from: t, reason: collision with root package name */
        public TTCustomController f8116t;
        public int[] xu;
        public int yb;
        public String yv;
        public boolean z;
        public boolean q = true;
        public boolean i = true;
        public int qp = 2;
        public String sm = "";

        public TTAdConfig build() {
            if (!TextUtils.isEmpty(this.sm)) {
                Zeus.setSpName(this.sm);
            }
            TTAdConfig tTAdConfig = new TTAdConfig();
            tTAdConfig.setAppId(this.yv);
            tTAdConfig.setAppName(this.fo);
            tTAdConfig.setPaid(this.z);
            tTAdConfig.setKeywords(this.b);
            tTAdConfig.setData(this.rh);
            tTAdConfig.setTitleBarTheme(this.dz);
            tTAdConfig.setAllowShowNotify(this.q);
            tTAdConfig.setDebug(this.aq);
            tTAdConfig.setAllowShowPageWhenScreenLock(this.c);
            tTAdConfig.setDirectDownloadNetworkType(this.xu);
            tTAdConfig.setUseTextureView(this.i);
            tTAdConfig.setSupportMultiProcess(this.o);
            tTAdConfig.setNeedClearTaskReset(this.rr);
            tTAdConfig.setAsyncInit(this.qu);
            tTAdConfig.setCustomController(this.f8116t);
            tTAdConfig.setThemeStatus(this.yb);
            tTAdConfig.setExtra("plugin_update_conf", Integer.valueOf(this.qp));
            tTAdConfig.setExtra("age_group", Integer.valueOf(this.pj));
            tTAdConfig.setInjectionAuth(this.jd);
            return tTAdConfig;
        }

        public Builder allowShowNotify(boolean z) {
            this.q = z;
            return this;
        }

        public Builder allowShowPageWhenScreenLock(boolean z) {
            this.c = z;
            return this;
        }

        public Builder appId(String str) {
            this.yv = str;
            return this;
        }

        public Builder appName(String str) {
            this.fo = str;
            return this;
        }

        public Builder asyncInit(boolean z) {
            this.qu = z;
            return this;
        }

        public Builder customController(TTCustomController tTCustomController) {
            this.f8116t = tTCustomController;
            return this;
        }

        public Builder data(String str) {
            this.rh = str;
            return this;
        }

        public Builder debug(boolean z) {
            this.aq = z;
            return this;
        }

        public Builder directDownloadNetworkType(int... iArr) {
            this.xu = iArr;
            return this;
        }

        public Builder injectionAuth(ITTLiveTokenInjectionAuth iTTLiveTokenInjectionAuth) {
            this.jd = iTTLiveTokenInjectionAuth;
            return this;
        }

        public Builder keywords(String str) {
            this.b = str;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.rr = strArr;
            return this;
        }

        public Builder paid(boolean z) {
            this.z = z;
            return this;
        }

        public Builder setAgeGroup(int i) {
            this.pj = i;
            return this;
        }

        public Builder setPluginUpdateConfig(int i) {
            this.qp = i;
            return this;
        }

        public Builder setZeusSpName(String str) {
            this.sm = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.o = z;
            return this;
        }

        public Builder themeStatus(int i) {
            this.yb = i;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.dz = i;
            return this;
        }

        public Builder useTextureView(boolean z) {
            this.i = z;
            return this;
        }
    }

    public void setAllowShowNotify(boolean z) {
        this.q = z;
    }

    public void setAllowShowPageWhenScreenLock(boolean z) {
        this.c = z;
    }

    public void setAppId(String str) {
        this.yv = str;
    }

    public void setAppName(String str) {
        this.fo = str;
    }

    public void setCustomController(TTCustomController tTCustomController) {
        this.f8115t = tTCustomController;
    }

    public void setData(String str) {
        this.rh = str;
    }

    public void setDebug(boolean z) {
        this.aq = z;
    }

    public void setDirectDownloadNetworkType(int... iArr) {
        this.xu = iArr;
    }

    public void setInjectionAuth(ITTLiveTokenInjectionAuth iTTLiveTokenInjectionAuth) {
        this.qp = iTTLiveTokenInjectionAuth;
    }

    public void setKeywords(String str) {
        this.b = str;
    }

    public void setPaid(boolean z) {
        this.z = z;
    }

    public void setSupportMultiProcess(boolean z) {
        this.o = z;
    }

    public void setThemeStatus(int i) {
        this.yb = i;
    }

    public void setTitleBarTheme(int i) {
        this.dz = i;
    }

    public void setUseTextureView(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Object getExtra(String str) {
        return this.qu.get(str);
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Object removeExtra(String str) {
        return this.qu.remove(str);
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public void setAgeGroup(int i) {
        this.qu.put("age_group", Integer.valueOf(i));
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public void setExtra(String str, Object obj) {
        this.qu.put(str, obj);
    }
}
