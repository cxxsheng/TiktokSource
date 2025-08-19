package com.ss.android.ugc.aweme.im.group.impl.business.collect.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class GroupCollectConfig implements Serializable {

    @SerializedName("preview_media_style")
    public Integer previewMediaStyle;

    public final Integer getPreviewMediaStyle() {
        return this.previewMediaStyle;
    }

    public final void setPreviewMediaStyle(Integer num) {
        this.previewMediaStyle = num;
    }
}
