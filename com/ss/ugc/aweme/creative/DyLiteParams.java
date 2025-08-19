package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.DyLiteParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class DyLiteParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<DyLiteParams> CREATOR = new Parcelable.Creator<DyLiteParams>() { // from class: X.0RG6
        @Override // android.os.Parcelable.Creator
        public final DyLiteParams[] newArray(int i) {
            return new DyLiteParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DyLiteParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new DyLiteParams(boolValueOf, string, numValueOf);
        }
    };

    @SerializedName("is_theme_record")
    public Boolean isThemeRecord;

    @SerializedName("lite_red_packet_tab_type")
    public Integer liteRedPacketTabType;

    @SerializedName("theme_name")
    public String themeName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isThemeRecord;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.themeName);
        Integer num = this.liteRedPacketTabType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Integer getLiteRedPacketTabType() {
        return this.liteRedPacketTabType;
    }

    public final String getThemeName() {
        return this.themeName;
    }

    public final Boolean isThemeRecord() {
        return this.isThemeRecord;
    }

    public DyLiteParams() {
        this(null, null, null);
    }

    public final void setLiteRedPacketTabType(Integer num) {
        this.liteRedPacketTabType = num;
    }

    public final void setThemeName(String str) {
        this.themeName = str;
    }

    public final void setThemeRecord(Boolean bool) {
        this.isThemeRecord = bool;
    }

    public DyLiteParams(Boolean bool, String str, Integer num) {
        this.isThemeRecord = bool;
        this.themeName = str;
        this.liteRedPacketTabType = num;
    }
}
