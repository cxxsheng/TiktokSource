package com.ss.android.ugc.aweme.homepage.api.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleFrequencyBean implements Parcelable {
    public static final Parcelable.Creator<NearbyGeneralBubbleFrequencyBean> CREATOR = new C445510HSg(NearbyGeneralBubbleFrequencyBean.class);

    @SerializedName("freq_count_x")
    public int freqCountX;

    @SerializedName("freq_key")
    public String freqKey;

    @SerializedName("freq_option")
    public int freqOption;

    @SerializedName("freq_time_y")
    public int freqTimeY;

    public final NearbyGeneralBubbleFrequencyBean copy(String str, int i, int i2, int i3) {
        return new NearbyGeneralBubbleFrequencyBean(str, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyGeneralBubbleFrequencyBean)) {
            return false;
        }
        NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean = (NearbyGeneralBubbleFrequencyBean) obj;
        return Intrinsics.areEqual(this.freqKey, nearbyGeneralBubbleFrequencyBean.freqKey) && this.freqCountX == nearbyGeneralBubbleFrequencyBean.freqCountX && this.freqTimeY == nearbyGeneralBubbleFrequencyBean.freqTimeY && this.freqOption == nearbyGeneralBubbleFrequencyBean.freqOption;
    }

    public int hashCode() {
        String str = this.freqKey;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.freqCountX) * 31) + this.freqTimeY) * 31) + this.freqOption;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGeneralBubbleFrequencyBean(freqKey=");
        sb.append(this.freqKey);
        sb.append(", freqCountX=");
        sb.append(this.freqCountX);
        sb.append(", freqTimeY=");
        sb.append(this.freqTimeY);
        sb.append(", freqOption=");
        sb.append(this.freqOption);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.freqKey);
        parcel.writeInt(this.freqCountX);
        parcel.writeInt(this.freqTimeY);
        parcel.writeInt(this.freqOption);
    }

    public final int getFreqCountX() {
        return this.freqCountX;
    }

    public final String getFreqKey() {
        return this.freqKey;
    }

    public final int getFreqOption() {
        return this.freqOption;
    }

    public final int getFreqTimeY() {
        return this.freqTimeY;
    }

    public NearbyGeneralBubbleFrequencyBean() {
        this(null, 1, 1, 0);
    }

    public final boolean needReadFreq() {
        if (this.freqOption != 1) {
            return true;
        }
        return false;
    }

    public final boolean needAddFreq() {
        if (this.freqOption != 2) {
            return true;
        }
        return false;
    }

    public final void setFreqCountX(int i) {
        this.freqCountX = i;
    }

    public final void setFreqKey(String str) {
        this.freqKey = str;
    }

    public final void setFreqOption(int i) {
        this.freqOption = i;
    }

    public final void setFreqTimeY(int i) {
        this.freqTimeY = i;
    }

    public NearbyGeneralBubbleFrequencyBean(Parcel parcel) {
        this(null, 1, 1, 0);
        this.freqKey = parcel.readString();
        this.freqCountX = parcel.readInt();
        this.freqTimeY = parcel.readInt();
        this.freqOption = parcel.readInt();
    }

    public NearbyGeneralBubbleFrequencyBean(String str, int i, int i2, int i3) {
        this.freqKey = str;
        this.freqCountX = i;
        this.freqTimeY = i2;
        this.freqOption = i3;
    }
}
