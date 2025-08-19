package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class DetailMoreInfo implements Serializable {

    @SerializedName("origin_image")
    public final ECUrlModel originImage;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ECUrlModel getOriginImage() {
        return this.originImage;
    }

    public final String getTitle() {
        return this.title;
    }
}
