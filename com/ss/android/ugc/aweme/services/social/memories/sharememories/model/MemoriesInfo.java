package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class MemoriesInfo implements Serializable {

    @SerializedName("type")
    public Integer type;

    @SerializedName("version")
    public Long version;

    public final Integer getType() {
        return this.type;
    }

    public final Long getVersion() {
        return this.version;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setVersion(Long l) {
        this.version = l;
    }
}
