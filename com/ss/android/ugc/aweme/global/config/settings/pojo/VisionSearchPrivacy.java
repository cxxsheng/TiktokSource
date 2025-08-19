package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class VisionSearchPrivacy {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("links")
    public List<VisionSearchPrivacyLink> links = new ArrayList();

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public List<VisionSearchPrivacyLink> getLinks() {
        return this.links;
    }

    public String getContent() throws NullValueException {
        String str = this.content;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitle() throws NullValueException {
        String str = this.title;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
