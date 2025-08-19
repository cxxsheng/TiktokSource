package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class AiStreamCommandArgs {

    @SerializedName("location")
    public Location location;

    @SerializedName("next_key")
    public String nextKey;

    @SerializedName("update_id")
    public String update_id;

    public final Location getLocation() {
        return this.location;
    }

    public final String getNextKey() {
        return this.nextKey;
    }

    public final String getUpdate_id() {
        return this.update_id;
    }

    public final void setLocation(Location location) {
        this.location = location;
    }

    public final void setNextKey(String str) {
        this.nextKey = str;
    }

    public final void setUpdate_id(String str) {
        this.update_id = str;
    }
}
