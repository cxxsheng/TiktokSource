package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.gson.BooleanTypeAdapter;
import com.ss.ugc.aweme.creative.BeautyMetaData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BeautyMetaData implements Parcelable, Serializable {
    public static final Parcelable.Creator<BeautyMetaData> CREATOR = new Parcelable.Creator<BeautyMetaData>() { // from class: X.0TR9
        @Override // android.os.Parcelable.Creator
        public final BeautyMetaData[] newArray(int i) {
            return new BeautyMetaData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BeautyMetaData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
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
            return new BeautyMetaData(string, string2, string3, string4, boolValueOf);
        }
    };

    @SerializedName("effect_name")
    public String effectName;

    @SerializedName("id")
    public String id;

    @SerializedName("is_valid")
    @JsonAdapter(BooleanTypeAdapter.class)
    public Boolean isValid;

    @SerializedName("md5")
    public String md5;

    @SerializedName("strength")
    public String strength;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectName);
        dest.writeString(this.id);
        dest.writeString(this.strength);
        dest.writeString(this.md5);
        Boolean bool = this.isValid;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getStrength() {
        return this.strength;
    }

    public final Boolean isValid() {
        return this.isValid;
    }

    public BeautyMetaData() {
        this(null, null, null, null, null);
    }

    public final void setEffectName(String str) {
        this.effectName = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setStrength(String str) {
        this.strength = str;
    }

    public final void setValid(Boolean bool) {
        this.isValid = bool;
    }

    public BeautyMetaData(String str, String str2, String str3, String str4, Boolean bool) {
        this.effectName = str;
        this.id = str2;
        this.strength = str3;
        this.md5 = str4;
        this.isValid = bool;
    }
}
