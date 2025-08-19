package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes6.dex */
public final class MsgCardContentConfigModel implements Serializable {

    @SerializedName("button_title_has_join_config")
    public Map<String, String> btnTextHasJoinConfigMap;

    @SerializedName("button_title_not_join_config")
    public Map<String, String> btnTextNotJoinConfigMap;

    @SerializedName("title_config")
    public Map<String, String> titleConfigMap;

    public final Map<String, String> getBtnTextHasJoinConfigMap() {
        return this.btnTextHasJoinConfigMap;
    }

    public final Map<String, String> getBtnTextNotJoinConfigMap() {
        return this.btnTextNotJoinConfigMap;
    }

    public final Map<String, String> getTitleConfigMap() {
        return this.titleConfigMap;
    }

    public final void setBtnTextHasJoinConfigMap(Map<String, String> map) {
        this.btnTextHasJoinConfigMap = map;
    }

    public final void setBtnTextNotJoinConfigMap(Map<String, String> map) {
        this.btnTextNotJoinConfigMap = map;
    }

    public final void setTitleConfigMap(Map<String, String> map) {
        this.titleConfigMap = map;
    }
}
