package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class SoloKtvSchemaModel extends BaseSchemaModel {

    @SerializedName("top_song_id")
    public Long songId;

    @SerializedName("source")
    public String source;

    @SerializedName("source_params")
    public String sourceParams;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_enter_solo_ktv";
    }

    public final Long getSongId() {
        return this.songId;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public final void setSongId(Long l) {
        this.songId = l;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setSourceParams(String str) {
        this.sourceParams = str;
    }
}
