package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.VideoQualityDowngradeParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoQualityDowngradeParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityDowngradeParams> CREATOR = new Parcelable.Creator<VideoQualityDowngradeParams>() { // from class: X.0TcA
        @Override // android.os.Parcelable.Creator
        public final VideoQualityDowngradeParams[] newArray(int i) {
            return new VideoQualityDowngradeParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityDowngradeParams createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            String string2 = parcel.readString();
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
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new VideoQualityDowngradeParams(string, boolValueOf, string2, boolValueOf2, string3, boolValueOf3);
        }
    };

    @SerializedName("after_edit_downgrade_reason")
    public String afterEditDowngradeReason;

    @SerializedName("has_after_edit_downgrade")
    public Boolean hasAfterEditDowngrade;

    @SerializedName("has_pre_edit_downgrade")
    public Boolean hasPreEditDowngrade;

    @SerializedName("has_pre_edit_super")
    public Boolean hasPreEditSuper;

    @SerializedName("material_id")
    public String materialId;

    @SerializedName("pre_edit_downgrade_reason")
    public String preEditDowngradeReason;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.materialId);
        Boolean bool = this.hasPreEditDowngrade;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.preEditDowngradeReason);
        Boolean bool2 = this.hasAfterEditDowngrade;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.afterEditDowngradeReason);
        Boolean bool3 = this.hasPreEditSuper;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }

    public final String getAfterEditDowngradeReason() {
        return this.afterEditDowngradeReason;
    }

    public final Boolean getHasAfterEditDowngrade() {
        return this.hasAfterEditDowngrade;
    }

    public final Boolean getHasPreEditDowngrade() {
        return this.hasPreEditDowngrade;
    }

    public final Boolean getHasPreEditSuper() {
        return this.hasPreEditSuper;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getPreEditDowngradeReason() {
        return this.preEditDowngradeReason;
    }

    public VideoQualityDowngradeParams() {
        this(null, null, null, null, null, null);
    }

    public final void setAfterEditDowngradeReason(String str) {
        this.afterEditDowngradeReason = str;
    }

    public final void setHasAfterEditDowngrade(Boolean bool) {
        this.hasAfterEditDowngrade = bool;
    }

    public final void setHasPreEditDowngrade(Boolean bool) {
        this.hasPreEditDowngrade = bool;
    }

    public final void setHasPreEditSuper(Boolean bool) {
        this.hasPreEditSuper = bool;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setPreEditDowngradeReason(String str) {
        this.preEditDowngradeReason = str;
    }

    public VideoQualityDowngradeParams(String str, Boolean bool, String str2, Boolean bool2, String str3, Boolean bool3) {
        this.materialId = str;
        this.hasPreEditDowngrade = bool;
        this.preEditDowngradeReason = str2;
        this.hasAfterEditDowngrade = bool2;
        this.afterEditDowngradeReason = str3;
        this.hasPreEditSuper = bool3;
    }
}
