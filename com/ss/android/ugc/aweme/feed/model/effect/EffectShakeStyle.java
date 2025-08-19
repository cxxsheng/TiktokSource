package com.ss.android.ugc.aweme.feed.model.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class EffectShakeStyle implements Serializable {

    @SerializedName("hint_text")
    public final String hint;

    @SerializedName("shake_image_url")
    public final UrlModel shakeImageUrl;

    @SerializedName("tips_text")
    public final String tips;

    @SerializedName("total_time")
    public final Integer totalTime;

    @SerializedName("transfer_end_frame")
    public final Integer transferEndFrame;

    @SerializedName("transfer_start_frame")
    public final Integer transferStartFrame;

    @SerializedName("open_time")
    public final Integer transferTime;

    @SerializedName("transition_image_url")
    public final UrlModel transitionImage;

    public final EffectShakeStyle copy(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, UrlModel urlModel, UrlModel urlModel2) {
        return new EffectShakeStyle(str, str2, num, num2, num3, num4, urlModel, urlModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectShakeStyle)) {
            return false;
        }
        EffectShakeStyle effectShakeStyle = (EffectShakeStyle) obj;
        return Intrinsics.areEqual(this.tips, effectShakeStyle.tips) && Intrinsics.areEqual(this.hint, effectShakeStyle.hint) && Intrinsics.areEqual(this.transferTime, effectShakeStyle.transferTime) && Intrinsics.areEqual(this.totalTime, effectShakeStyle.totalTime) && Intrinsics.areEqual(this.transferStartFrame, effectShakeStyle.transferStartFrame) && Intrinsics.areEqual(this.transferEndFrame, effectShakeStyle.transferEndFrame) && Intrinsics.areEqual(this.transitionImage, effectShakeStyle.transitionImage) && Intrinsics.areEqual(this.shakeImageUrl, effectShakeStyle.shakeImageUrl);
    }

    public int hashCode() {
        String str = this.tips;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.transferTime;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalTime;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.transferStartFrame;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.transferEndFrame;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        UrlModel urlModel = this.transitionImage;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.shakeImageUrl;
        return iHashCode7 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectShakeStyle(tips=");
        sb.append(this.tips);
        sb.append(", hint=");
        sb.append(this.hint);
        sb.append(", transferTime=");
        sb.append(this.transferTime);
        sb.append(", totalTime=");
        sb.append(this.totalTime);
        sb.append(", transferStartFrame=");
        sb.append(this.transferStartFrame);
        sb.append(", transferEndFrame=");
        sb.append(this.transferEndFrame);
        sb.append(", transitionImage=");
        sb.append(this.transitionImage);
        sb.append(", shakeImageUrl=");
        sb.append(this.shakeImageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHint() {
        return this.hint;
    }

    public final UrlModel getShakeImageUrl() {
        return this.shakeImageUrl;
    }

    public final String getTips() {
        return this.tips;
    }

    public final Integer getTotalTime() {
        return this.totalTime;
    }

    public final Integer getTransferEndFrame() {
        return this.transferEndFrame;
    }

    public final Integer getTransferStartFrame() {
        return this.transferStartFrame;
    }

    public final Integer getTransferTime() {
        return this.transferTime;
    }

    public final UrlModel getTransitionImage() {
        return this.transitionImage;
    }

    public EffectShakeStyle() {
        this(null, null, null, null, null, null, null, null);
    }

    public EffectShakeStyle(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, UrlModel urlModel, UrlModel urlModel2) {
        this.tips = str;
        this.hint = str2;
        this.transferTime = num;
        this.totalTime = num2;
        this.transferStartFrame = num3;
        this.transferEndFrame = num4;
        this.transitionImage = urlModel;
        this.shakeImageUrl = urlModel2;
    }
}
