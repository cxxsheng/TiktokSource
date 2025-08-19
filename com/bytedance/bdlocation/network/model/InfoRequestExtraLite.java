package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes12.dex */
public class InfoRequestExtraLite {

    @SerializedName("scene_permission_enable")
    public final boolean scenePermissionEnable;

    @SerializedName("scenes")
    public final Map<String, Boolean> scenes;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scenePermissionEnable: ");
        sb.append(this.scenePermissionEnable);
        sb.append(", scenes: ");
        sb.append(this.scenes);
        return StringBuilderCache.release(sb);
    }

    public InfoRequestExtraLite(boolean z, Map<String, Boolean> map) {
        this.scenePermissionEnable = z;
        this.scenes = map;
    }
}
