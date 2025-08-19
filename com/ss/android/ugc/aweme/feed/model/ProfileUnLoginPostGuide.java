package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ProfileUnLoginPostGuide implements Serializable {

    @SerializedName("guide_login_tip_cover_url")
    public final UrlModel coverUrlModel;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("guide_login_tip_style")
    public final int guideLoginStyle;

    @SerializedName("guide_login_tip_exist")
    public final boolean guideLoginTipExist;

    public final ProfileUnLoginPostGuide copy(boolean z, int i, UrlModel urlModel, String str) {
        return new ProfileUnLoginPostGuide(z, i, urlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileUnLoginPostGuide)) {
            return false;
        }
        ProfileUnLoginPostGuide profileUnLoginPostGuide = (ProfileUnLoginPostGuide) obj;
        return this.guideLoginTipExist == profileUnLoginPostGuide.guideLoginTipExist && this.guideLoginStyle == profileUnLoginPostGuide.guideLoginStyle && Intrinsics.areEqual(this.coverUrlModel, profileUnLoginPostGuide.coverUrlModel) && Intrinsics.areEqual(this.extra, profileUnLoginPostGuide.extra);
    }

    public int hashCode() {
        int i = (((this.guideLoginTipExist ? 1231 : 1237) * 31) + this.guideLoginStyle) * 31;
        UrlModel urlModel = this.coverUrlModel;
        int iHashCode = (i + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.extra;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileUnLoginPostGuide(guideLoginTipExist=");
        sb.append(this.guideLoginTipExist);
        sb.append(", guideLoginStyle=");
        sb.append(this.guideLoginStyle);
        sb.append(", coverUrlModel=");
        sb.append(this.coverUrlModel);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getGuideLoginStyle() {
        return this.guideLoginStyle;
    }

    public final boolean getGuideLoginTipExist() {
        return this.guideLoginTipExist;
    }

    public ProfileUnLoginPostGuide() {
        this(false, -1, null, null);
    }

    public ProfileUnLoginPostGuide(boolean z, int i, UrlModel urlModel, String str) {
        this.guideLoginTipExist = z;
        this.guideLoginStyle = i;
        this.coverUrlModel = urlModel;
        this.extra = str;
    }
}
