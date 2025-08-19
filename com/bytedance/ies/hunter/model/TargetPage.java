package com.bytedance.ies.hunter.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes42.dex */
public final class TargetPage implements Serializable {

    @SerializedName("bundle")
    public final String bundle;

    @SerializedName("bundles")
    public final List<String> bundles;

    @SerializedName("channel")
    public final String channel;

    @SerializedName("redirect")
    public final Redirect redirect;

    @SerializedName("unique_key")
    public final String uniqueKey;

    public final String getBundle() {
        return this.bundle;
    }

    public final List<String> getBundles() {
        return this.bundles;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final Redirect getRedirect() {
        return this.redirect;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }
}
