package com.ss.android.ugc.aweme.im.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMColorEmotionItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMColorEmotionItem implements Parcelable {
    public static final Parcelable.Creator<IMColorEmotionItem> CREATOR = new Parcelable.Creator<IMColorEmotionItem>() { // from class: X.0eYw
        @Override // android.os.Parcelable.Creator
        public final IMColorEmotionItem[] newArray(int i) {
            return new IMColorEmotionItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IMColorEmotionItem createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new IMColorEmotionItem(string, string2, string3, z);
        }
    };

    @SerializedName("color_str")
    public String emotionColor;

    @SerializedName("icon_url")
    public String emotionIcon;

    @SerializedName("has_color_emotion")
    public boolean emotionState;

    @SerializedName("text")
    public String emotionText;

    public final IMColorEmotionItem copy(String str, String str2, String str3, boolean z) {
        return new IMColorEmotionItem(str, str2, str3, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMColorEmotionItem(emotionText=");
        sb.append(this.emotionText);
        sb.append(", emotionColor=");
        sb.append(this.emotionColor);
        sb.append(", emotionIcon=");
        sb.append(this.emotionIcon);
        sb.append(", emotionState=");
        sb.append(this.emotionState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.emotionText);
        dest.writeString(this.emotionColor);
        dest.writeString(this.emotionIcon);
        dest.writeInt(this.emotionState ? 1 : 0);
    }

    public final String getEmotionColor() {
        return this.emotionColor;
    }

    public final String getEmotionIcon() {
        return this.emotionIcon;
    }

    public final boolean getEmotionState() {
        return this.emotionState;
    }

    public final String getEmotionText() {
        return this.emotionText;
    }

    public IMColorEmotionItem() {
        this(null, null, null, false);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final void setEmotionColor(String str) {
        this.emotionColor = str;
    }

    public final void setEmotionIcon(String str) {
        this.emotionIcon = str;
    }

    public final void setEmotionState(boolean z) {
        this.emotionState = z;
    }

    public final void setEmotionText(String str) {
        this.emotionText = str;
    }

    public IMColorEmotionItem(Parcel parcel) {
        boolean z;
        this(null, null, null, false);
        this.emotionText = parcel.readString();
        this.emotionColor = parcel.readString();
        this.emotionIcon = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.emotionState = z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IMColorEmotionItem)) {
            return false;
        }
        IMColorEmotionItem iMColorEmotionItem = (IMColorEmotionItem) obj;
        if (this.emotionState != iMColorEmotionItem.emotionState || !Intrinsics.areEqual(this.emotionColor, iMColorEmotionItem.emotionColor) || !Intrinsics.areEqual(this.emotionIcon, iMColorEmotionItem.emotionIcon) || !Intrinsics.areEqual(this.emotionText, iMColorEmotionItem.emotionText)) {
            return false;
        }
        return true;
    }

    public IMColorEmotionItem(String str, String str2, String str3, boolean z) {
        this.emotionText = str;
        this.emotionColor = str2;
        this.emotionIcon = str3;
        this.emotionState = z;
    }
}
