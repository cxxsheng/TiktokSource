package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes25.dex */
public final class OpenDanmuGameSchemaModel extends BaseSchemaModel {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName(Constants.APP_ID)
    public final String appId;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_danmu_game";
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAppId() {
        return this.appId;
    }

    public OpenDanmuGameSchemaModel() {
        this("", null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenDanmuGameSchemaModel(actionType=");
        sb.append(this.actionType);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public OpenDanmuGameSchemaModel(String str, String str2) {
        this.actionType = str;
        this.appId = str2;
    }
}
