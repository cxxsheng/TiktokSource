package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedShopCardExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedShopCardExtraInfo> CREATOR = new C445510HSg(FeedShopCardExtraInfo.class);

    @SerializedName("feed_shop_card_style")
    public final String cardStyle;

    @SerializedName("frequency_control_params")
    public final OfflineCardFrequencyControl frequencyControl;

    @SerializedName("feed_shop_show_struct_module")
    public final String structModule;

    public final FeedShopCardExtraInfo copy(String str, String str2, OfflineCardFrequencyControl offlineCardFrequencyControl) {
        return new FeedShopCardExtraInfo(str, str2, offlineCardFrequencyControl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedShopCardExtraInfo)) {
            return false;
        }
        FeedShopCardExtraInfo feedShopCardExtraInfo = (FeedShopCardExtraInfo) obj;
        return Intrinsics.areEqual(this.structModule, feedShopCardExtraInfo.structModule) && Intrinsics.areEqual(this.cardStyle, feedShopCardExtraInfo.cardStyle) && Intrinsics.areEqual(this.frequencyControl, feedShopCardExtraInfo.frequencyControl);
    }

    public int hashCode() {
        String str = this.structModule;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardStyle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfflineCardFrequencyControl offlineCardFrequencyControl = this.frequencyControl;
        return iHashCode2 + (offlineCardFrequencyControl != null ? offlineCardFrequencyControl.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedShopCardExtraInfo(structModule=");
        sb.append(this.structModule);
        sb.append(", cardStyle=");
        sb.append(this.cardStyle);
        sb.append(", frequencyControl=");
        sb.append(this.frequencyControl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.structModule);
        parcel.writeString(this.cardStyle);
        parcel.writeParcelable(this.frequencyControl, i);
    }

    public final String getCardStyle() {
        return this.cardStyle;
    }

    public final OfflineCardFrequencyControl getFrequencyControl() {
        return this.frequencyControl;
    }

    public final String getStructModule() {
        return this.structModule;
    }

    public FeedShopCardExtraInfo() {
        this("", null, null);
    }

    public FeedShopCardExtraInfo(Parcel parcel) {
        this("", null, null);
        this.structModule = parcel.readString();
        this.cardStyle = parcel.readString();
        this.frequencyControl = (OfflineCardFrequencyControl) parcel.readParcelable(OfflineCardFrequencyControl.class.getClassLoader());
    }

    public FeedShopCardExtraInfo(String str, String str2, OfflineCardFrequencyControl offlineCardFrequencyControl) {
        this.structModule = str;
        this.cardStyle = str2;
        this.frequencyControl = offlineCardFrequencyControl;
    }
}
