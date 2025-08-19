package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public final class InteractiveTitleStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String baseStr;

    @SerializedName("interactive_title_params")
    public List<InteractiveTitleParamStruct> interactiveTitleParamsList;

    public final String getBaseStr() {
        return this.baseStr;
    }

    public final List<InteractiveTitleParamStruct> getInteractiveTitleParamsList() {
        return this.interactiveTitleParamsList;
    }

    public final void setBaseStr(String str) {
        this.baseStr = str;
    }

    public final void setInteractiveTitleParamsList(List<InteractiveTitleParamStruct> list) {
        this.interactiveTitleParamsList = list;
    }
}
