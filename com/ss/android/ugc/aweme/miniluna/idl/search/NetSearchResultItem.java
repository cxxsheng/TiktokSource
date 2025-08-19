package com.ss.android.ugc.aweme.miniluna.idl.search;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetSearchResultItem {

    @SerializedName("entity")
    public NetSearchEntity entity;

    public final NetSearchEntity getEntity() {
        return this.entity;
    }

    public NetSearchResultItem() {
        this(null);
    }

    public final void setEntity(NetSearchEntity netSearchEntity) {
        this.entity = netSearchEntity;
    }

    public NetSearchResultItem(NetSearchEntity netSearchEntity) {
        this.entity = netSearchEntity;
    }
}
