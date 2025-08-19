package com.bytedance.android.ug.legacy.bargain.view;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class GameItemData {

    @SerializedName("id")
    public final String gameId = "";

    @SerializedName("icon")
    public final String gameIconUrl = "";

    @SerializedName("name")
    public final String gameName = "";

    @SerializedName("schema")
    public final String gameSchema = "snssdk1128://feed";

    public final String getGameIconUrl() {
        String str = this.gameIconUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getGameId() {
        String str = this.gameId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getGameName() {
        String str = this.gameName;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getGameSchema() {
        String str = this.gameSchema;
        if (str == null) {
            return "snssdk1128://feed";
        }
        return str;
    }
}
