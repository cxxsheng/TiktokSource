package com.ss.android.ugc.push.permission_dialog.modelview;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes3.dex */
public final class PushNoticeAction implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String pushTitle = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String pushContent = "";

    @SerializedName("image_url")
    public String imageUrl = "";

    @SerializedName("object_id")
    public String objectId = "";

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final String getPushContent() {
        return this.pushContent;
    }

    public final String getPushTitle() {
        return this.pushTitle;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setObjectId(String str) {
        this.objectId = str;
    }

    public final void setPushContent(String str) {
        this.pushContent = str;
    }

    public final void setPushTitle(String str) {
        this.pushTitle = str;
    }
}
