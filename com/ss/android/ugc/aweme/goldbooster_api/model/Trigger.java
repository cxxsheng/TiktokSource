package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Trigger {

    @SerializedName("event")
    public final List<String> event;

    @SerializedName("id")
    public final String id;

    @SerializedName("interval")
    public final int interval;

    public final List<String> getEvent() {
        return this.event;
    }

    public final String getId() {
        return this.id;
    }

    public final int getInterval() {
        return this.interval;
    }

    public Trigger() {
        this("", null, 1);
    }

    public Trigger(String id, List<String> list, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.event = list;
        this.interval = i;
    }
}
