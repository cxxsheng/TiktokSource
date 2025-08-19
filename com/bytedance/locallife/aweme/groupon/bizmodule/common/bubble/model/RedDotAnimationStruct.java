package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RedDotAnimationStruct {

    @SerializedName("image")
    public final UrlModel image;

    @SerializedName("live_seconds")
    public final int liveSeconds;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final RedDotAnimationStruct copy(UrlModel urlModel, String str, int i) {
        return new RedDotAnimationStruct(urlModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedDotAnimationStruct)) {
            return false;
        }
        RedDotAnimationStruct redDotAnimationStruct = (RedDotAnimationStruct) obj;
        return Intrinsics.areEqual(this.image, redDotAnimationStruct.image) && Intrinsics.areEqual(this.title, redDotAnimationStruct.title) && this.liveSeconds == redDotAnimationStruct.liveSeconds;
    }

    public int hashCode() {
        UrlModel urlModel = this.image;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.liveSeconds;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedDotAnimationStruct(image=");
        sb.append(this.image);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", liveSeconds=");
        sb.append(this.liveSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getImage() {
        return this.image;
    }

    public final int getLiveSeconds() {
        return this.liveSeconds;
    }

    public final String getTitle() {
        return this.title;
    }

    public RedDotAnimationStruct() {
        this(null, "", 0);
    }

    public RedDotAnimationStruct(UrlModel urlModel, String str, int i) {
        this.image = urlModel;
        this.title = str;
        this.liveSeconds = i;
    }
}
