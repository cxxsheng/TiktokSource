package com.ss.android.ugc.aweme.collect.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LocationConfig {

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    public final LocationConfig copy(Boolean bool, String str) {
        return new LocationConfig(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationConfig)) {
            return false;
        }
        LocationConfig locationConfig = (LocationConfig) obj;
        return Intrinsics.areEqual(this.enable, locationConfig.enable) && Intrinsics.areEqual(this.scene, locationConfig.scene);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.scene;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationConfig(enable=");
        sb.append(this.enable);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getScene() {
        return this.scene;
    }

    public LocationConfig() {
        this(Boolean.TRUE, "scene_shopping");
    }

    public LocationConfig(Boolean bool, String str) {
        this.enable = bool;
        this.scene = str;
    }
}
