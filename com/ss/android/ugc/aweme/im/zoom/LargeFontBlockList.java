package com.ss.android.ugc.aweme.im.zoom;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes29.dex */
public final class LargeFontBlockList implements Serializable {

    @SerializedName("block_entry")
    public final List<String> blockEntry = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("hook_inflate")
    public final boolean hookInflater = true;

    @SerializedName("optimize_avatar")
    public final boolean optimizeAvatar = true;

    public final List<String> getBlockEntry() {
        return this.blockEntry;
    }

    public final boolean getHookInflater() {
        return this.hookInflater;
    }

    public final boolean getOptimizeAvatar() {
        return this.optimizeAvatar;
    }
}
