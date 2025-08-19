package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import X.C834790WiA;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ColorRgb implements Serializable, Parcelable {
    public static final Parcelable.Creator<ColorRgb> CREATOR = new C445510HSg(ColorRgb.class);
    public static final C834790WiA Companion = new Object() { // from class: X.0WiA
    };

    @SerializedName("b")
    public String bValue;

    @SerializedName("g")
    public String gValue;

    @SerializedName("r")
    public String rValue;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rValue);
        parcel.writeString(this.gValue);
        parcel.writeString(this.bValue);
    }

    public ColorRgb() {
    }

    public final String getBValue() {
        return this.bValue;
    }

    public final String getGValue() {
        return this.gValue;
    }

    public final String getRValue() {
        return this.rValue;
    }

    public final String transColorString() {
        String str = this.rValue;
        if (str != null) {
            String strLIZ = LIZ(str);
            String str2 = this.gValue;
            if (str2 != null) {
                String strLIZ2 = LIZ(str2);
                String str3 = this.bValue;
                if (str3 != null) {
                    String strLIZ3 = LIZ(str3);
                    StringBuffer stringBuffer = new StringBuffer("#");
                    stringBuffer.append(strLIZ);
                    stringBuffer.append(strLIZ2);
                    stringBuffer.append(strLIZ3);
                    String string = stringBuffer.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return "#FFFFFF";
            }
            return "#FFFFFF";
        }
        return "#FFFFFF";
    }

    public final void setBValue(String str) {
        this.bValue = str;
    }

    public final void setGValue(String str) {
        this.gValue = str;
    }

    public final void setRValue(String str) {
        this.rValue = str;
    }

    public ColorRgb(Parcel parcel) {
        this.rValue = parcel.readString();
        this.gValue = parcel.readString();
        this.bValue = parcel.readString();
    }

    public static String LIZ(String str) {
        if (str.length() == 1) {
            String strConcat = "0".concat(str);
            Intrinsics.checkNotNull(strConcat);
            return strConcat;
        }
        return str;
    }
}
