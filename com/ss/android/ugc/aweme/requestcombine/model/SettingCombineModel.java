package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes21.dex */
public final class SettingCombineModel extends BaseResponse {

    @SerializedName("data")
    public SettingCombineDataModel data;
    public transient String logId;

    public final SettingCombineDataModel getData() {
        return this.data;
    }

    public final String getLogId() {
        return this.logId;
    }

    public SettingCombineModel() {
        this(null);
    }

    public final void setData(SettingCombineDataModel settingCombineDataModel) {
        this.data = settingCombineDataModel;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public SettingCombineModel(SettingCombineDataModel settingCombineDataModel) {
        this.data = settingCombineDataModel;
    }
}
