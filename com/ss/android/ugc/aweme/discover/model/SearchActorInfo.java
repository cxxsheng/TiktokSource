package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes16.dex */
public final class SearchActorInfo implements Serializable {

    @SerializedName("actor")
    public List<SearchMediumActor> mediumActor;

    @SerializedName("name")
    public String name;

    public final List<SearchMediumActor> getMediumActor() {
        return this.mediumActor;
    }

    public final String getName() {
        return this.name;
    }

    public final void setMediumActor(List<SearchMediumActor> list) {
        this.mediumActor = list;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
