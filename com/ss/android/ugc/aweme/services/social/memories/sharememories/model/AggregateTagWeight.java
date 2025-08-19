package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AggregateTagWeight implements Serializable {

    @SerializedName("tag_id")
    public String id;

    @SerializedName("type")
    public Integer type;

    @SerializedName("weight")
    public Float weight;

    public final String getId() {
        return this.id;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Float getWeight() {
        return this.weight;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setWeight(Float f) {
        this.weight = f;
    }

    public AggregateTagWeight(int i, String id, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.type = Integer.valueOf(i);
        this.id = id;
        this.weight = Float.valueOf(f);
    }
}
