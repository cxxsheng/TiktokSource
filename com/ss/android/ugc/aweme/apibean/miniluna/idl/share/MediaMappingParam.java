package com.ss.android.ugc.aweme.apibean.miniluna.idl.share;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MediaMappingParam {

    @SerializedName("src_media")
    public final List<NetMedia> mediaList;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    private Object[] getObjects() {
        return new Object[]{this.mediaList, this.scene};
    }

    public final MediaMappingParam copy(List<NetMedia> mediaList, String scene) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new MediaMappingParam(mediaList, scene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMappingParam) {
            return CheckNpe.checkEqual(((MediaMappingParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaMappingParam:%s,%s", getObjects());
    }

    public final List<NetMedia> getMediaList() {
        return this.mediaList;
    }

    public final String getScene() {
        return this.scene;
    }

    public MediaMappingParam(List<NetMedia> mediaList, String scene) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.mediaList = mediaList;
        this.scene = scene;
    }
}
