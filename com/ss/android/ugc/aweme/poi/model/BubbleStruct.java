package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BubbleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<BubbleStruct> CREATOR = new C445510HSg(BubbleStruct.class);

    @SerializedName("bubble_color")
    public final String bubbleColor;

    @SerializedName("display_time")
    public final BubbleDisplayTime displayTime;

    @SerializedName("frequency_control")
    public final FrequencyControlStruct frequencyControl;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("type")
    public final int type;

    public final BubbleStruct copy(int i, String str, String str2, String str3, FrequencyControlStruct frequencyControlStruct, BubbleDisplayTime bubbleDisplayTime) {
        return new BubbleStruct(i, str, str2, str3, frequencyControlStruct, bubbleDisplayTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleStruct)) {
            return false;
        }
        BubbleStruct bubbleStruct = (BubbleStruct) obj;
        return this.type == bubbleStruct.type && Intrinsics.areEqual(this.text, bubbleStruct.text) && Intrinsics.areEqual(this.textColor, bubbleStruct.textColor) && Intrinsics.areEqual(this.bubbleColor, bubbleStruct.bubbleColor) && Intrinsics.areEqual(this.frequencyControl, bubbleStruct.frequencyControl) && Intrinsics.areEqual(this.displayTime, bubbleStruct.displayTime);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bubbleColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FrequencyControlStruct frequencyControlStruct = this.frequencyControl;
        int iHashCode4 = (iHashCode3 + (frequencyControlStruct == null ? 0 : frequencyControlStruct.hashCode())) * 31;
        BubbleDisplayTime bubbleDisplayTime = this.displayTime;
        return iHashCode4 + (bubbleDisplayTime != null ? bubbleDisplayTime.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleStruct(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", bubbleColor=");
        sb.append(this.bubbleColor);
        sb.append(", frequencyControl=");
        sb.append(this.frequencyControl);
        sb.append(", displayTime=");
        sb.append(this.displayTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.bubbleColor);
        parcel.writeParcelable(this.frequencyControl, i);
        parcel.writeParcelable(this.displayTime, i);
    }

    public final String getBubbleColor() {
        return this.bubbleColor;
    }

    public final BubbleDisplayTime getDisplayTime() {
        return this.displayTime;
    }

    public final FrequencyControlStruct getFrequencyControl() {
        return this.frequencyControl;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getType() {
        return this.type;
    }

    public BubbleStruct() {
        this(0, null, null, null, null, null);
    }

    public BubbleStruct(Parcel parcel) {
        this(0, null, null, null, null, null);
        this.type = parcel.readInt();
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.bubbleColor = parcel.readString();
        this.frequencyControl = (FrequencyControlStruct) parcel.readParcelable(FrequencyControlStruct.class.getClassLoader());
        this.displayTime = (BubbleDisplayTime) parcel.readParcelable(BubbleDisplayTime.class.getClassLoader());
    }

    public BubbleStruct(int i, String str, String str2, String str3, FrequencyControlStruct frequencyControlStruct, BubbleDisplayTime bubbleDisplayTime) {
        this.type = i;
        this.text = str;
        this.textColor = str2;
        this.bubbleColor = str3;
        this.frequencyControl = frequencyControlStruct;
        this.displayTime = bubbleDisplayTime;
    }
}
