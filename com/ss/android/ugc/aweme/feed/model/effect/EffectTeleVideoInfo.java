package com.ss.android.ugc.aweme.feed.model.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EffectTeleVideoInfo implements Serializable {

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("open_time")
    public final Integer openTime;

    @SerializedName("transfer_start_frame")
    public final Integer transferStartFrame;

    @SerializedName("transition_image_url")
    public final UrlModel transitionImageUrl;

    @SerializedName("web_icon_url")
    public final UrlModel webIconUrl;

    public final EffectTeleVideoInfo copy(Integer num, Integer num2, UrlModel urlModel, UrlModel urlModel2, String str) {
        return new EffectTeleVideoInfo(num, num2, urlModel, urlModel2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectTeleVideoInfo)) {
            return false;
        }
        EffectTeleVideoInfo effectTeleVideoInfo = (EffectTeleVideoInfo) obj;
        return Intrinsics.areEqual(this.openTime, effectTeleVideoInfo.openTime) && Intrinsics.areEqual(this.transferStartFrame, effectTeleVideoInfo.transferStartFrame) && Intrinsics.areEqual(this.transitionImageUrl, effectTeleVideoInfo.transitionImageUrl) && Intrinsics.areEqual(this.webIconUrl, effectTeleVideoInfo.webIconUrl) && Intrinsics.areEqual(this.effectId, effectTeleVideoInfo.effectId);
    }

    public int hashCode() {
        Integer num = this.openTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.transferStartFrame;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        UrlModel urlModel = this.transitionImageUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.webIconUrl;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str = this.effectId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectTeleVideoInfo(openTime=");
        sb.append(this.openTime);
        sb.append(", transferStartFrame=");
        sb.append(this.transferStartFrame);
        sb.append(", transitionImageUrl=");
        sb.append(this.transitionImageUrl);
        sb.append(", webIconUrl=");
        sb.append(this.webIconUrl);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Integer getOpenTime() {
        return this.openTime;
    }

    public final Integer getTransferStartFrame() {
        return this.transferStartFrame;
    }

    public final UrlModel getTransitionImageUrl() {
        return this.transitionImageUrl;
    }

    public final UrlModel getWebIconUrl() {
        return this.webIconUrl;
    }

    public EffectTeleVideoInfo() {
        this(null, null, null, null, null);
    }

    public EffectTeleVideoInfo(Integer num, Integer num2, UrlModel urlModel, UrlModel urlModel2, String str) {
        this.openTime = num;
        this.transferStartFrame = num2;
        this.transitionImageUrl = urlModel;
        this.webIconUrl = urlModel2;
        this.effectId = str;
    }
}
