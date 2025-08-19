package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreativeResolutionModel;
import com.ss.ugc.aweme.creative.CreativeResolutionSizeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CreativeResolutionModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeResolutionModel> CREATOR = new Parcelable.Creator<CreativeResolutionModel>() { // from class: X.0Fr6
        @Override // android.os.Parcelable.Creator
        public final CreativeResolutionModel[] newArray(int i) {
            return new CreativeResolutionModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeResolutionModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CreativeResolutionSizeModel creativeResolutionSizeModel = (CreativeResolutionSizeModel) parcel.readParcelable(CreativeResolutionModel.class.getClassLoader());
            CreativeResolutionSizeModel creativeResolutionSizeModel2 = (CreativeResolutionSizeModel) parcel.readParcelable(CreativeResolutionModel.class.getClassLoader());
            CreativeResolutionSizeModel creativeResolutionSizeModel3 = (CreativeResolutionSizeModel) parcel.readParcelable(CreativeResolutionModel.class.getClassLoader());
            CreativeResolutionSizeModel creativeResolutionSizeModel4 = (CreativeResolutionSizeModel) parcel.readParcelable(CreativeResolutionModel.class.getClassLoader());
            CreativeResolutionSizeModel creativeResolutionSizeModel5 = (CreativeResolutionSizeModel) parcel.readParcelable(CreativeResolutionModel.class.getClassLoader());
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
            return new CreativeResolutionModel(creativeResolutionSizeModel, creativeResolutionSizeModel2, creativeResolutionSizeModel3, creativeResolutionSizeModel4, creativeResolutionSizeModel5, boolValueOf);
        }
    };

    @SerializedName("edit_resolution")
    public CreativeResolutionSizeModel editResolution;

    @SerializedName("originResolution")
    public CreativeResolutionSizeModel originresolution;

    @SerializedName("publish_resolution")
    public CreativeResolutionSizeModel publishResolution;

    @SerializedName("quality_downgraded_enable_effect_super_resolution")
    public Boolean qualityDowngradedEnableEffectSuperResolution;

    @SerializedName("resolution")
    public CreativeResolutionSizeModel resolution;

    @SerializedName("sourceResolution")
    public CreativeResolutionSizeModel sourceresolution;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.resolution, i);
        dest.writeParcelable(this.sourceresolution, i);
        dest.writeParcelable(this.originresolution, i);
        dest.writeParcelable(this.editResolution, i);
        dest.writeParcelable(this.publishResolution, i);
        Boolean bool = this.qualityDowngradedEnableEffectSuperResolution;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final CreativeResolutionSizeModel getEditResolution() {
        return this.editResolution;
    }

    public final CreativeResolutionSizeModel getOriginresolution() {
        return this.originresolution;
    }

    public final CreativeResolutionSizeModel getPublishResolution() {
        return this.publishResolution;
    }

    public final Boolean getQualityDowngradedEnableEffectSuperResolution() {
        return this.qualityDowngradedEnableEffectSuperResolution;
    }

    public final CreativeResolutionSizeModel getResolution() {
        return this.resolution;
    }

    public final CreativeResolutionSizeModel getSourceresolution() {
        return this.sourceresolution;
    }

    public CreativeResolutionModel() {
        this(null, null, null, null, null, null);
    }

    public final void setEditResolution(CreativeResolutionSizeModel creativeResolutionSizeModel) {
        this.editResolution = creativeResolutionSizeModel;
    }

    public final void setOriginresolution(CreativeResolutionSizeModel creativeResolutionSizeModel) {
        this.originresolution = creativeResolutionSizeModel;
    }

    public final void setPublishResolution(CreativeResolutionSizeModel creativeResolutionSizeModel) {
        this.publishResolution = creativeResolutionSizeModel;
    }

    public final void setQualityDowngradedEnableEffectSuperResolution(Boolean bool) {
        this.qualityDowngradedEnableEffectSuperResolution = bool;
    }

    public final void setResolution(CreativeResolutionSizeModel creativeResolutionSizeModel) {
        this.resolution = creativeResolutionSizeModel;
    }

    public final void setSourceresolution(CreativeResolutionSizeModel creativeResolutionSizeModel) {
        this.sourceresolution = creativeResolutionSizeModel;
    }

    public CreativeResolutionModel(CreativeResolutionSizeModel creativeResolutionSizeModel, CreativeResolutionSizeModel creativeResolutionSizeModel2, CreativeResolutionSizeModel creativeResolutionSizeModel3, CreativeResolutionSizeModel creativeResolutionSizeModel4, CreativeResolutionSizeModel creativeResolutionSizeModel5, Boolean bool) {
        this.resolution = creativeResolutionSizeModel;
        this.sourceresolution = creativeResolutionSizeModel2;
        this.originresolution = creativeResolutionSizeModel3;
        this.editResolution = creativeResolutionSizeModel4;
        this.publishResolution = creativeResolutionSizeModel5;
        this.qualityDowngradedEnableEffectSuperResolution = bool;
    }
}
