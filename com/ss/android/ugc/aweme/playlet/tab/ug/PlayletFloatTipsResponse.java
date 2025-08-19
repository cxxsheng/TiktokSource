package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PlayletFloatTipsResponse implements Serializable {

    @SerializedName("data")
    public FeDataParamsDrawData data;

    @SerializedName("err_no")
    public int errNo = -1;

    @SerializedName("err_tips")
    public String errTips;

    public final FeDataParamsDrawData getData() {
        return this.data;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final String toJson() {
        FeData feData = new FeData();
        FeDataParams params = feData.getParams();
        FeDataParamsDrawData feDataParamsDrawData = this.data;
        if (feDataParamsDrawData == null) {
            feDataParamsDrawData = new FeDataParamsDrawData();
        }
        params.setDrawerData(feDataParamsDrawData);
        String json = GsonProtectorUtils.toJson(new Gson(), feData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setData(FeDataParamsDrawData feDataParamsDrawData) {
        this.data = feDataParamsDrawData;
    }

    public final void setErrNo(int i) {
        this.errNo = i;
    }

    public final void setErrTips(String str) {
        this.errTips = str;
    }
}
