package com.bytedance.android.shopping.anchorv4.dto.business;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class GallerySliceVisibilityConfig implements Serializable {

    @SerializedName("anim_type")
    public final int animType;

    @SerializedName("hide")
    public final List<Integer> hide;

    @SerializedName("show")
    public final List<Integer> show;

    public final int getAnimType() {
        return this.animType;
    }

    public final List<Integer> getHide() {
        return this.hide;
    }

    public final List<Integer> getShow() {
        return this.show;
    }

    public GallerySliceVisibilityConfig() {
        this(null, null, 1);
    }

    public GallerySliceVisibilityConfig(List<Integer> list, List<Integer> list2, int i) {
        this.hide = list;
        this.show = list2;
        this.animType = i;
    }
}
