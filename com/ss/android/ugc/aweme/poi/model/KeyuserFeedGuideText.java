package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KeyuserFeedGuideText implements Serializable, Parcelable {
    public static final Parcelable.Creator<KeyuserFeedGuideText> CREATOR = new C445510HSg(KeyuserFeedGuideText.class);

    @SerializedName("font_size")
    public final float fontSize;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_bg")
    public final String textBg;

    @SerializedName("text_color")
    public final String textColor;

    public final KeyuserFeedGuideText copy(float f, String str, String str2, String str3) {
        return new KeyuserFeedGuideText(f, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyuserFeedGuideText)) {
            return false;
        }
        KeyuserFeedGuideText keyuserFeedGuideText = (KeyuserFeedGuideText) obj;
        return Float.compare(this.fontSize, keyuserFeedGuideText.fontSize) == 0 && Intrinsics.areEqual(this.text, keyuserFeedGuideText.text) && Intrinsics.areEqual(this.textColor, keyuserFeedGuideText.textColor) && Intrinsics.areEqual(this.textBg, keyuserFeedGuideText.textBg);
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.fontSize) * 31;
        String str = this.text;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textBg;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyuserFeedGuideText(fontSize=");
        sb.append(this.fontSize);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", textBg=");
        sb.append(this.textBg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.fontSize);
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.textBg);
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextBg() {
        return this.textBg;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public KeyuserFeedGuideText() {
        this(0.0f, null, null, null);
    }

    public KeyuserFeedGuideText(Parcel parcel) {
        this(0.0f, null, null, null);
        this.fontSize = parcel.readFloat();
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.textBg = parcel.readString();
    }

    public KeyuserFeedGuideText(float f, String str, String str2, String str3) {
        this.fontSize = f;
        this.text = str;
        this.textColor = str2;
        this.textBg = str3;
    }
}
