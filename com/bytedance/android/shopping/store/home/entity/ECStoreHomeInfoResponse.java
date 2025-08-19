package com.bytedance.android.shopping.store.home.entity;

import X.C600670NaQ;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreHomeInfoResponse extends CommerceBaseResponse {

    @SerializedName("home_base_info")
    public ECStoreHeaderBaseInfoVO baseInfo;

    @SerializedName("home_config_info")
    public ECStoreHeaderConfigInfoVO configInfo;

    @SerializedName("home_style_info")
    public ECStoreHomeStyleInfoVO homeStyleInfo;

    @SerializedName("live_info")
    public C600670NaQ liveInfo;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    public final ECStoreHeaderBaseInfoVO getBaseInfo() {
        return this.baseInfo;
    }

    public final ECStoreHeaderConfigInfoVO getConfigInfo() {
        return this.configInfo;
    }

    public final ECStoreHomeStyleInfoVO getHomeStyleInfo() {
        return this.homeStyleInfo;
    }

    public final C600670NaQ getLiveInfo() {
        return this.liveInfo;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final void setBaseInfo(ECStoreHeaderBaseInfoVO eCStoreHeaderBaseInfoVO) {
        this.baseInfo = eCStoreHeaderBaseInfoVO;
    }

    public final void setConfigInfo(ECStoreHeaderConfigInfoVO eCStoreHeaderConfigInfoVO) {
        this.configInfo = eCStoreHeaderConfigInfoVO;
    }

    public final void setHomeStyleInfo(ECStoreHomeStyleInfoVO eCStoreHomeStyleInfoVO) {
        this.homeStyleInfo = eCStoreHomeStyleInfoVO;
    }

    public final void setLiveInfo(C600670NaQ c600670NaQ) {
        this.liveInfo = c600670NaQ;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }
}
