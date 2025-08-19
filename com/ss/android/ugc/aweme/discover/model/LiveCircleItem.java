package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class LiveCircleItem implements Serializable {

    @SerializedName("cover_img")
    public LiveImageModel circleCover;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String circleDesc;

    @SerializedName("id")
    public long circleId;

    @SerializedName("name")
    public String circleName;

    public int hashCode() {
        return (int) this.circleId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof LiveCircleItem) && ((LiveCircleItem) obj).circleId == this.circleId) {
            return true;
        }
        return false;
    }
}
