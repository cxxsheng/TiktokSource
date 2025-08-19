package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TabPopGuideConfigStruct implements Serializable {

    @SerializedName("arrow_img_url")
    public final ImageUrlStruct ArrowImgUrl;

    @SerializedName("id")
    public final String id;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int scene;

    @SerializedName("target_img_url")
    public final ImageUrlStruct targetImgUrl;

    public final TabPopGuideConfigStruct copy(String str, int i, ImageUrlStruct imageUrlStruct, ImageUrlStruct imageUrlStruct2) {
        return new TabPopGuideConfigStruct(str, i, imageUrlStruct, imageUrlStruct2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabPopGuideConfigStruct)) {
            return false;
        }
        TabPopGuideConfigStruct tabPopGuideConfigStruct = (TabPopGuideConfigStruct) obj;
        return Intrinsics.areEqual(this.id, tabPopGuideConfigStruct.id) && this.scene == tabPopGuideConfigStruct.scene && Intrinsics.areEqual(this.targetImgUrl, tabPopGuideConfigStruct.targetImgUrl) && Intrinsics.areEqual(this.ArrowImgUrl, tabPopGuideConfigStruct.ArrowImgUrl);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.scene) * 31;
        ImageUrlStruct imageUrlStruct = this.targetImgUrl;
        int iHashCode2 = (iHashCode + (imageUrlStruct == null ? 0 : imageUrlStruct.hashCode())) * 31;
        ImageUrlStruct imageUrlStruct2 = this.ArrowImgUrl;
        return iHashCode2 + (imageUrlStruct2 != null ? imageUrlStruct2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabPopGuideConfigStruct(id=");
        sb.append(this.id);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", targetImgUrl=");
        sb.append(this.targetImgUrl);
        sb.append(", ArrowImgUrl=");
        sb.append(this.ArrowImgUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageUrlStruct getArrowImgUrl() {
        return this.ArrowImgUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final int getScene() {
        return this.scene;
    }

    public final ImageUrlStruct getTargetImgUrl() {
        return this.targetImgUrl;
    }

    public TabPopGuideConfigStruct() {
        this(null, -1, null, null);
    }

    public TabPopGuideConfigStruct(String str, int i, ImageUrlStruct imageUrlStruct, ImageUrlStruct imageUrlStruct2) {
        this.id = str;
        this.scene = i;
        this.targetImgUrl = imageUrlStruct;
        this.ArrowImgUrl = imageUrlStruct2;
    }
}
