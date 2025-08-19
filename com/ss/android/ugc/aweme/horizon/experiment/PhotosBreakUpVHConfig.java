package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhotosBreakUpVHConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("support_scene")
    public final List<Integer> scenes;

    @SerializedName("window_focus_opt")
    public final boolean windowFocusOpt;

    public final PhotosBreakUpVHConfig copy(boolean z, List<Integer> list, boolean z2) {
        return new PhotosBreakUpVHConfig(z, list, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotosBreakUpVHConfig)) {
            return false;
        }
        PhotosBreakUpVHConfig photosBreakUpVHConfig = (PhotosBreakUpVHConfig) obj;
        return this.enable == photosBreakUpVHConfig.enable && Intrinsics.areEqual(this.scenes, photosBreakUpVHConfig.scenes) && this.windowFocusOpt == photosBreakUpVHConfig.windowFocusOpt;
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<Integer> list = this.scenes;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.windowFocusOpt ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotosBreakUpVHConfig(enable=");
        sb.append(this.enable);
        sb.append(", scenes=");
        sb.append(this.scenes);
        sb.append(", windowFocusOpt=");
        sb.append(this.windowFocusOpt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<Integer> getScenes() {
        return this.scenes;
    }

    public final boolean getWindowFocusOpt() {
        return this.windowFocusOpt;
    }

    public PhotosBreakUpVHConfig() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public PhotosBreakUpVHConfig(boolean z, List<Integer> list, boolean z2) {
        this.enable = z;
        this.scenes = list;
        this.windowFocusOpt = z2;
    }
}
