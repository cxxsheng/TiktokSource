package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetMediaResource {

    @SerializedName("entity")
    public NetMediaEntity entity;

    @SerializedName("id")
    public String id;

    @SerializedName("type")
    public String type;

    public final NetMediaEntity getEntity() {
        return this.entity;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final void setEntity(NetMediaEntity netMediaEntity) {
        this.entity = netMediaEntity;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
