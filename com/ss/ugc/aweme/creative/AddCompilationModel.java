package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AddCompilationModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AddCompilationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AddCompilationModel> CREATOR = new Parcelable.Creator<AddCompilationModel>() { // from class: X.0TKU
        @Override // android.os.Parcelable.Creator
        public final AddCompilationModel[] newArray(int i) {
            return new AddCompilationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AddCompilationModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            boolean z2 = true;
            Integer numValueOf2 = null;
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
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AddCompilationModel(string, i, i2, boolValueOf, string2, string3, string4, boolValueOf2, numValueOf, numValueOf2);
        }
    };

    @SerializedName("charge_style")
    public Integer chargeStyle;

    @SerializedName("charge_type")
    public Integer chargeType;

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("first_mix_id")
    public String firstMixId;

    @SerializedName("is_new_mix")
    public Boolean isNewMix;

    @SerializedName("mix_add_scene")
    public int mixAddScene;

    @SerializedName("mix_item_index")
    public int mixItemIndex;

    @SerializedName("mix_name")
    public String mixName;

    @SerializedName("use_demotion")
    public Boolean useDemotion;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firstMixId);
        dest.writeInt(this.mixItemIndex);
        dest.writeInt(this.mixAddScene);
        Boolean bool = this.isNewMix;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.mixName);
        dest.writeString(this.coverUrl);
        dest.writeString(this.enterMethod);
        Boolean bool2 = this.useDemotion;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num = this.chargeType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.chargeStyle;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getChargeStyle() {
        return this.chargeStyle;
    }

    public final Integer getChargeType() {
        return this.chargeType;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFirstMixId() {
        return this.firstMixId;
    }

    public final int getMixAddScene() {
        return this.mixAddScene;
    }

    public final int getMixItemIndex() {
        return this.mixItemIndex;
    }

    public final String getMixName() {
        return this.mixName;
    }

    public final Boolean getUseDemotion() {
        return this.useDemotion;
    }

    public final Boolean isNewMix() {
        return this.isNewMix;
    }

    public AddCompilationModel() {
        this("", 0, 0, null, null, null, null, null, null, null);
    }

    public final void setChargeStyle(Integer num) {
        this.chargeStyle = num;
    }

    public final void setChargeType(Integer num) {
        this.chargeType = num;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setMixAddScene(int i) {
        this.mixAddScene = i;
    }

    public final void setMixItemIndex(int i) {
        this.mixItemIndex = i;
    }

    public final void setMixName(String str) {
        this.mixName = str;
    }

    public final void setNewMix(Boolean bool) {
        this.isNewMix = bool;
    }

    public final void setUseDemotion(Boolean bool) {
        this.useDemotion = bool;
    }

    public final void setFirstMixId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstMixId = str;
    }

    public AddCompilationModel(String firstMixId, int i, int i2, Boolean bool, String str, String str2, String str3, Boolean bool2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(firstMixId, "firstMixId");
        this.firstMixId = firstMixId;
        this.mixItemIndex = i;
        this.mixAddScene = i2;
        this.isNewMix = bool;
        this.mixName = str;
        this.coverUrl = str2;
        this.enterMethod = str3;
        this.useDemotion = bool2;
        this.chargeType = num;
        this.chargeStyle = num2;
    }
}
