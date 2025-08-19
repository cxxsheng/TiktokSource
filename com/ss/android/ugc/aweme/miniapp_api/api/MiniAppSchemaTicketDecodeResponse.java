package com.ss.android.ugc.aweme.miniapp_api.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class MiniAppSchemaTicketDecodeResponse extends BaseResponse {

    @SerializedName("data")
    public SchemaDecodeData data;

    @SerializedName("err_no")
    public Integer errNo;

    @SerializedName("err_tips")
    public String errTips;

    public final SchemaDecodeData getData() {
        return this.data;
    }

    public final Integer getErrNo() {
        return this.errNo;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final void setData(SchemaDecodeData schemaDecodeData) {
        this.data = schemaDecodeData;
    }

    public final void setErrNo(Integer num) {
        this.errNo = num;
    }

    public final void setErrTips(String str) {
        this.errTips = str;
    }
}
