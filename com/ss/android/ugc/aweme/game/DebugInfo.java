package com.ss.android.ugc.aweme.game;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class DebugInfo {

    @SerializedName("is_debug_visible")
    public final boolean isDebugVisible;

    public final boolean isDebugVisible() {
        return this.isDebugVisible;
    }

    public DebugInfo() {
        this(false);
    }

    public DebugInfo(boolean z) {
        this.isDebugVisible = z;
    }
}
