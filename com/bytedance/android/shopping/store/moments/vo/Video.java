package com.bytedance.android.shopping.store.moments.vo;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class Video implements Serializable {

    @SerializedName("origin_cover")
    public final ECUrlModel originCover;

    public final ECUrlModel getOriginCover() {
        return this.originCover;
    }
}
