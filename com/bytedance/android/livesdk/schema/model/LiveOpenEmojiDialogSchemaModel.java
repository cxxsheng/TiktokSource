package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class LiveOpenEmojiDialogSchemaModel extends BaseSchemaModel {

    @SerializedName("request_page")
    public final String requestPage;

    @SerializedName("user_id")
    public final long userId;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_open_emoji_dialog";
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final long getUserId() {
        return this.userId;
    }

    public LiveOpenEmojiDialogSchemaModel() {
        this(0L, "");
    }

    public LiveOpenEmojiDialogSchemaModel(long j, String str) {
        this.userId = j;
        this.requestPage = str;
    }
}
