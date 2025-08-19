package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C2245431Cnq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* loaded from: classes44.dex */
public final class ScenarioSayHelloContent extends BannerInfo {
    public static final C2245431Cnq Companion = new C2245431Cnq();
    public transient InnerPushMessage c;

    @SerializedName("is_online")
    public int isActive;

    @SerializedName("greet_type")
    public int type;

    @SerializedName("sec_uid")
    public String fromSecUid = "";

    @SerializedName("image_url")
    public String imageUrl = "";
    public transient String a = "";
    public transient String b = "";

    public final String getContent() {
        return this.b;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.c;
    }

    public final String getTitle() {
        return this.a;
    }

    public final int getType() {
        return this.type;
    }

    public final int isActive() {
        return this.isActive;
    }

    public final void setActive(int i) {
        this.isActive = i;
    }

    public final void setContent(String str) {
        this.b = str;
    }

    public final void setFromSecUid(String str) {
        this.fromSecUid = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.c = innerPushMessage;
    }

    public final void setTitle(String str) {
        this.a = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
