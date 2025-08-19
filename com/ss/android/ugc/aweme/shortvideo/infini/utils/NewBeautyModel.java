package com.ss.android.ugc.aweme.shortvideo.infini.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class NewBeautyModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<NewBeautyModel> CREATOR = new Parcelable.Creator<NewBeautyModel>() { // from class: X.0mCt
        @Override // android.os.Parcelable.Creator
        public final NewBeautyModel[] newArray(int i) {
            return new NewBeautyModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewBeautyModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            boolean z3 = true;
            Boolean boolValueOf3 = null;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new NewBeautyModel(string, string2, string3, i, boolValueOf, boolValueOf2, boolValueOf3);
        }
    };

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("has_apply_default")
    public Boolean hasApplyDefault;

    @SerializedName("intensity")
    public int intensity;

    @SerializedName("is_selected")
    public Boolean isSelected;

    @SerializedName("name")
    public String name;

    @SerializedName("resource_id")
    public String resourceId;

    @SerializedName("show_dot")
    public Boolean showDot;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeString(this.resourceId);
        dest.writeString(this.name);
        dest.writeInt(this.intensity);
        Boolean bool = this.isSelected;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.showDot;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.hasApplyDefault;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Boolean getHasApplyDefault() {
        return this.hasApplyDefault;
    }

    public final int getIntensity() {
        return this.intensity;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final Boolean getShowDot() {
        return this.showDot;
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public NewBeautyModel() {
        this(null, null, null, 0, null, null, null);
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setHasApplyDefault(Boolean bool) {
        this.hasApplyDefault = bool;
    }

    public final void setIntensity(int i) {
        this.intensity = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSelected(Boolean bool) {
        this.isSelected = bool;
    }

    public final void setShowDot(Boolean bool) {
        this.showDot = bool;
    }

    public NewBeautyModel(String str, String str2, String str3, int i, Boolean bool, Boolean bool2, Boolean bool3) {
        this.effectId = str;
        this.resourceId = str2;
        this.name = str3;
        this.intensity = i;
        this.isSelected = bool;
        this.showDot = bool2;
        this.hasApplyDefault = bool3;
    }
}
