package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExtraInfo> CREATOR = new C445510HSg(ExtraInfo.class);

    @SerializedName("background_color_code")
    public final int backgroundColorCode;

    @SerializedName("background_img_url")
    public final String backgroundImgUrl;

    @SerializedName("background_lynx_url")
    public final String backgroundLynxUrl;

    @SerializedName("enhance_recommend_reason")
    public final boolean enhanceRecommendReason;

    @SerializedName("frequency_control_params")
    public final OfflineCardFrequencyControl frequencyControl;

    @SerializedName("show_more_text")
    public final String showMoreText;

    public final ExtraInfo copy(boolean z, int i, String str, String str2, String str3, OfflineCardFrequencyControl offlineCardFrequencyControl) {
        return new ExtraInfo(z, i, str, str2, str3, offlineCardFrequencyControl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraInfo)) {
            return false;
        }
        ExtraInfo extraInfo = (ExtraInfo) obj;
        return this.enhanceRecommendReason == extraInfo.enhanceRecommendReason && this.backgroundColorCode == extraInfo.backgroundColorCode && Intrinsics.areEqual(this.backgroundImgUrl, extraInfo.backgroundImgUrl) && Intrinsics.areEqual(this.backgroundLynxUrl, extraInfo.backgroundLynxUrl) && Intrinsics.areEqual(this.showMoreText, extraInfo.showMoreText) && Intrinsics.areEqual(this.frequencyControl, extraInfo.frequencyControl);
    }

    public int hashCode() {
        int i = (((this.enhanceRecommendReason ? 1231 : 1237) * 31) + this.backgroundColorCode) * 31;
        String str = this.backgroundImgUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundLynxUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showMoreText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OfflineCardFrequencyControl offlineCardFrequencyControl = this.frequencyControl;
        return iHashCode3 + (offlineCardFrequencyControl != null ? offlineCardFrequencyControl.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(enhanceRecommendReason=");
        sb.append(this.enhanceRecommendReason);
        sb.append(", backgroundColorCode=");
        sb.append(this.backgroundColorCode);
        sb.append(", backgroundImgUrl=");
        sb.append(this.backgroundImgUrl);
        sb.append(", backgroundLynxUrl=");
        sb.append(this.backgroundLynxUrl);
        sb.append(", showMoreText=");
        sb.append(this.showMoreText);
        sb.append(", frequencyControl=");
        sb.append(this.frequencyControl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enhanceRecommendReason ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.backgroundColorCode);
        parcel.writeString(this.backgroundImgUrl);
        parcel.writeString(this.backgroundLynxUrl);
        parcel.writeString(this.showMoreText);
        parcel.writeParcelable(this.frequencyControl, i);
    }

    public final int getBackgroundColorCode() {
        return this.backgroundColorCode;
    }

    public final String getBackgroundImgUrl() {
        return this.backgroundImgUrl;
    }

    public final String getBackgroundLynxUrl() {
        return this.backgroundLynxUrl;
    }

    public final boolean getEnhanceRecommendReason() {
        return this.enhanceRecommendReason;
    }

    public final OfflineCardFrequencyControl getFrequencyControl() {
        return this.frequencyControl;
    }

    public final String getShowMoreText() {
        return this.showMoreText;
    }

    public ExtraInfo() {
        this(false, MallCardColorStyle.COLOR_ORANGE.getCode(), null, null, null, null);
    }

    public ExtraInfo(Parcel parcel) {
        boolean z;
        this(false, MallCardColorStyle.COLOR_ORANGE.getCode(), null, null, null, null);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enhanceRecommendReason = z;
        this.backgroundColorCode = parcel.readInt();
        this.backgroundImgUrl = parcel.readString();
        this.backgroundLynxUrl = parcel.readString();
        this.showMoreText = parcel.readString();
        this.frequencyControl = (OfflineCardFrequencyControl) parcel.readParcelable(OfflineCardFrequencyControl.class.getClassLoader());
    }

    public ExtraInfo(boolean z, int i, String str, String str2, String str3, OfflineCardFrequencyControl offlineCardFrequencyControl) {
        this.enhanceRecommendReason = z;
        this.backgroundColorCode = i;
        this.backgroundImgUrl = str;
        this.backgroundLynxUrl = str2;
        this.showMoreText = str3;
        this.frequencyControl = offlineCardFrequencyControl;
    }
}
