package com.ss.ugc.android.cachalot.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class BusinessDataItem {
    public final String TAG = "BusinessDataItem";

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("data")
    public Object data;

    @SerializedName("data_id")
    public String dataId;

    @SerializedName("log")
    public JsonObject log;
    public transient FeedModel model;

    @SerializedName("type")
    public Integer type;

    public final String getCardId() {
        return this.cardId;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final JsonObject getLog() {
        return this.log;
    }

    public final FeedModel getModel() {
        return this.model;
    }

    public final Integer getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusinessDataItem(dataId=");
        sb.append(this.dataId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", log=");
        sb.append(this.log);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setData(Object obj) {
        this.data = obj;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setLog(JsonObject jsonObject) {
        this.log = jsonObject;
    }

    public final void setModel(FeedModel feedModel) {
        this.model = feedModel;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
