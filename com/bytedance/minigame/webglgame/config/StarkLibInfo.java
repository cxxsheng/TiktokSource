package com.bytedance.minigame.webglgame.config;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StarkLibInfo implements Serializable {

    @SerializedName("isSystemLib")
    public boolean isSystemLib;

    @SerializedName("name")
    public String name = "";

    public final String getName() {
        return this.name;
    }

    public final boolean isSystemLib() {
        return this.isSystemLib;
    }

    public final void setSystemLib(boolean z) {
        this.isSystemLib = z;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
