package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PixelRequireMaterial implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelRequireMaterial> CREATOR = new Parcelable.Creator<PixelRequireMaterial>() { // from class: X.0QQ2
        @Override // android.os.Parcelable.Creator
        public final PixelRequireMaterial[] newArray(int i) {
            return new PixelRequireMaterial[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelRequireMaterial createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            AigcSlotParams aigcSlotParamsCreateFromParcel;
            boolean z5;
            boolean z6;
            boolean z7;
            MaterialConfig materialConfigCreateFromParcel;
            boolean z8;
            boolean z9;
            boolean z10;
            Integer numValueOf;
            Integer numValueOf2;
            ItemCrop itemCropCreateFromParcel;
            boolean z11;
            boolean z12;
            boolean z13;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                aigcSlotParamsCreateFromParcel = null;
            } else {
                aigcSlotParamsCreateFromParcel = AigcSlotParams.CREATOR.createFromParcel(parcel);
            }
            AigcSlotParams aigcSlotParams = aigcSlotParamsCreateFromParcel;
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() == 0) {
                materialConfigCreateFromParcel = null;
            } else {
                materialConfigCreateFromParcel = MaterialConfig.CREATOR.createFromParcel(parcel);
            }
            MaterialConfig materialConfig = materialConfigCreateFromParcel;
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            long j = parcel.readLong();
            if (parcel.readInt() == 0) {
                itemCropCreateFromParcel = null;
            } else {
                itemCropCreateFromParcel = ItemCrop.CREATOR.createFromParcel(parcel);
            }
            ItemCrop itemCrop = itemCropCreateFromParcel;
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolValueOf = Boolean.valueOf(z13);
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            return new PixelRequireMaterial(i, z, z2, z3, z4, string, string2, string3, string4, aigcSlotParams, z5, z6, z7, materialConfig, z8, z9, z10, numValueOf, numValueOf2, j, itemCrop, boolValueOf, z11, z12, PixelPlasticMob.CREATOR.createFromParcel(parcel));
        }
    };

    @SerializedName("aigc_slot_params")
    public AigcSlotParams aigc;

    @SerializedName("aigc_create_role_type")
    public final String aigcCreateRoleType;

    @SerializedName("aigc_i2t")
    public boolean aigci2t;

    @SerializedName("async_in_edit_cloud")
    public boolean asyncAIEffect;

    @SerializedName("crop_info")
    public ItemCrop crop;

    @SerializedName("duration")
    public final int duration;

    @SerializedName("is_aigc_type")
    public boolean isAigcType;

    @SerializedName("is_edit")
    public boolean isEdit;

    @SerializedName("is_enter_cut_page")
    public boolean isEnterCutPage;

    @SerializedName("freeze_frame")
    public boolean isFreezeFrame;

    @SerializedName("is_game_play")
    public final boolean isGamePlay;

    @SerializedName("is_aimatting")
    public final boolean isKoutu;

    @SerializedName("is_live_mode")
    public Boolean isLiveMode;

    @SerializedName("is_rewind")
    public final boolean isRewind;

    @SerializedName("is_selected")
    public boolean isSelected;

    @SerializedName("material_config")
    public MaterialConfig materialConfig;

    @SerializedName("pixel_plastic_mob")
    public PixelPlasticMob mob;

    @SerializedName("mutableSlotId")
    public final String mutableSlotId;

    @SerializedName("not_template")
    public boolean notTemplate;

    @SerializedName("need_prepare")
    public final boolean prepare;

    @SerializedName("reproductionId")
    public final String reproductionId;

    @SerializedName("slot_height")
    public final Integer slotHeight;

    @SerializedName("slot_width")
    public final Integer slotWidth;

    @SerializedName("source_start_time")
    public long sourceStartTime;

    @SerializedName(UserBox.TYPE)
    public final String uuid;

    public final PixelRequireMaterial copy(int i, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3, String str4, AigcSlotParams aigcSlotParams, boolean z5, boolean z6, boolean z7, MaterialConfig materialConfig, boolean z8, boolean z9, boolean z10, Integer num, Integer num2, long j, ItemCrop itemCrop, Boolean bool, boolean z11, boolean z12, PixelPlasticMob mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        return new PixelRequireMaterial(i, z, z2, z3, z4, str, str2, str3, str4, aigcSlotParams, z5, z6, z7, materialConfig, z8, z9, z10, num, num2, j, itemCrop, bool, z11, z12, mob);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelRequireMaterial)) {
            return false;
        }
        PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) obj;
        return this.duration == pixelRequireMaterial.duration && this.prepare == pixelRequireMaterial.prepare && this.isGamePlay == pixelRequireMaterial.isGamePlay && this.isKoutu == pixelRequireMaterial.isKoutu && this.isRewind == pixelRequireMaterial.isRewind && Intrinsics.areEqual(this.reproductionId, pixelRequireMaterial.reproductionId) && Intrinsics.areEqual(this.uuid, pixelRequireMaterial.uuid) && Intrinsics.areEqual(this.mutableSlotId, pixelRequireMaterial.mutableSlotId) && Intrinsics.areEqual(this.aigcCreateRoleType, pixelRequireMaterial.aigcCreateRoleType) && Intrinsics.areEqual(this.aigc, pixelRequireMaterial.aigc) && this.isFreezeFrame == pixelRequireMaterial.isFreezeFrame && this.aigci2t == pixelRequireMaterial.aigci2t && this.isAigcType == pixelRequireMaterial.isAigcType && Intrinsics.areEqual(this.materialConfig, pixelRequireMaterial.materialConfig) && this.isEdit == pixelRequireMaterial.isEdit && this.isEnterCutPage == pixelRequireMaterial.isEnterCutPage && this.isSelected == pixelRequireMaterial.isSelected && Intrinsics.areEqual(this.slotWidth, pixelRequireMaterial.slotWidth) && Intrinsics.areEqual(this.slotHeight, pixelRequireMaterial.slotHeight) && this.sourceStartTime == pixelRequireMaterial.sourceStartTime && Intrinsics.areEqual(this.crop, pixelRequireMaterial.crop) && Intrinsics.areEqual(this.isLiveMode, pixelRequireMaterial.isLiveMode) && this.asyncAIEffect == pixelRequireMaterial.asyncAIEffect && this.notTemplate == pixelRequireMaterial.notTemplate && Intrinsics.areEqual(this.mob, pixelRequireMaterial.mob);
    }

    public int hashCode() {
        int i = ((((((((this.duration * 31) + (this.prepare ? 1231 : 1237)) * 31) + (this.isGamePlay ? 1231 : 1237)) * 31) + (this.isKoutu ? 1231 : 1237)) * 31) + (this.isRewind ? 1231 : 1237)) * 31;
        String str = this.reproductionId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mutableSlotId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aigcCreateRoleType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AigcSlotParams aigcSlotParams = this.aigc;
        int iHashCode5 = (((((((iHashCode4 + (aigcSlotParams == null ? 0 : aigcSlotParams.hashCode())) * 31) + (this.isFreezeFrame ? 1231 : 1237)) * 31) + (this.aigci2t ? 1231 : 1237)) * 31) + (this.isAigcType ? 1231 : 1237)) * 31;
        MaterialConfig materialConfig = this.materialConfig;
        int iHashCode6 = (((((((iHashCode5 + (materialConfig == null ? 0 : materialConfig.hashCode())) * 31) + (this.isEdit ? 1231 : 1237)) * 31) + (this.isEnterCutPage ? 1231 : 1237)) * 31) + (this.isSelected ? 1231 : 1237)) * 31;
        Integer num = this.slotWidth;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.slotHeight;
        int iHashCode8 = num2 == null ? 0 : num2.hashCode();
        long j = this.sourceStartTime;
        int i2 = (((iHashCode7 + iHashCode8) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ItemCrop itemCrop = this.crop;
        int iHashCode9 = (i2 + (itemCrop == null ? 0 : itemCrop.hashCode())) * 31;
        Boolean bool = this.isLiveMode;
        return ((((((iHashCode9 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.asyncAIEffect ? 1231 : 1237)) * 31) + (this.notTemplate ? 1231 : 1237)) * 31) + this.mob.hashCode();
    }

    public String toString() {
        return "PixelRequireMaterial(duration=" + this.duration + ", prepare=" + this.prepare + ", isGamePlay=" + this.isGamePlay + ", isKoutu=" + this.isKoutu + ", isRewind=" + this.isRewind + ", reproductionId=" + this.reproductionId + ", uuid=" + this.uuid + ", mutableSlotId=" + this.mutableSlotId + ", aigcCreateRoleType=" + this.aigcCreateRoleType + ", aigc=" + this.aigc + ", isFreezeFrame=" + this.isFreezeFrame + ", aigci2t=" + this.aigci2t + ", isAigcType=" + this.isAigcType + ", materialConfig=" + this.materialConfig + ", isEdit=" + this.isEdit + ", isEnterCutPage=" + this.isEnterCutPage + ", isSelected=" + this.isSelected + ", slotWidth=" + this.slotWidth + ", slotHeight=" + this.slotHeight + ", sourceStartTime=" + this.sourceStartTime + ", crop=" + this.crop + ", isLiveMode=" + this.isLiveMode + ", asyncAIEffect=" + this.asyncAIEffect + ", notTemplate=" + this.notTemplate + ", mob=" + this.mob + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.duration);
        dest.writeInt(this.prepare ? 1 : 0);
        dest.writeInt(this.isGamePlay ? 1 : 0);
        dest.writeInt(this.isKoutu ? 1 : 0);
        dest.writeInt(this.isRewind ? 1 : 0);
        dest.writeString(this.reproductionId);
        dest.writeString(this.uuid);
        dest.writeString(this.mutableSlotId);
        dest.writeString(this.aigcCreateRoleType);
        AigcSlotParams aigcSlotParams = this.aigc;
        if (aigcSlotParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcSlotParams.writeToParcel(dest, i);
        }
        dest.writeInt(this.isFreezeFrame ? 1 : 0);
        dest.writeInt(this.aigci2t ? 1 : 0);
        dest.writeInt(this.isAigcType ? 1 : 0);
        MaterialConfig materialConfig = this.materialConfig;
        if (materialConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            materialConfig.writeToParcel(dest, i);
        }
        dest.writeInt(this.isEdit ? 1 : 0);
        dest.writeInt(this.isEnterCutPage ? 1 : 0);
        dest.writeInt(this.isSelected ? 1 : 0);
        Integer num = this.slotWidth;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.slotHeight;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeLong(this.sourceStartTime);
        ItemCrop itemCrop = this.crop;
        if (itemCrop == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            itemCrop.writeToParcel(dest, i);
        }
        Boolean bool = this.isLiveMode;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.asyncAIEffect ? 1 : 0);
        dest.writeInt(this.notTemplate ? 1 : 0);
        this.mob.writeToParcel(dest, i);
    }

    public final AigcSlotParams getAigc() {
        return this.aigc;
    }

    public final String getAigcCreateRoleType() {
        return this.aigcCreateRoleType;
    }

    public final boolean getAigci2t() {
        return this.aigci2t;
    }

    public final boolean getAsyncAIEffect() {
        return this.asyncAIEffect;
    }

    public final ItemCrop getCrop() {
        return this.crop;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final MaterialConfig getMaterialConfig() {
        return this.materialConfig;
    }

    public final PixelPlasticMob getMob() {
        return this.mob;
    }

    public final String getMutableSlotId() {
        return this.mutableSlotId;
    }

    public final boolean getNotTemplate() {
        return this.notTemplate;
    }

    public final boolean getPrepare() {
        return this.prepare;
    }

    public final String getReproductionId() {
        return this.reproductionId;
    }

    public final Integer getSlotHeight() {
        return this.slotHeight;
    }

    public final Integer getSlotWidth() {
        return this.slotWidth;
    }

    public final long getSourceStartTime() {
        return this.sourceStartTime;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final boolean isAigcType() {
        return this.isAigcType;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public final boolean isEnterCutPage() {
        return this.isEnterCutPage;
    }

    public final boolean isFreezeFrame() {
        return this.isFreezeFrame;
    }

    public final boolean isGamePlay() {
        return this.isGamePlay;
    }

    public final boolean isKoutu() {
        return this.isKoutu;
    }

    public final Boolean isLiveMode() {
        return this.isLiveMode;
    }

    public final boolean isRewind() {
        return this.isRewind;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean getFollowOnlyNeedPic() {
        return isAigc();
    }

    public final boolean getNeedPersonPic() {
        AigcSlotParams aigcSlotParams = this.aigc;
        if (aigcSlotParams == null || aigcSlotParams.getDetectType() != 1) {
            return false;
        }
        return true;
    }

    public final boolean isAigc() {
        List<AigcItem> aigcItems;
        AigcSlotParams aigcSlotParams = this.aigc;
        if ((aigcSlotParams == null || (aigcItems = aigcSlotParams.getAigcItems()) == null || !(!aigcItems.isEmpty())) && !this.aigci2t && !this.isAigcType) {
            return false;
        }
        return true;
    }

    public final boolean getAigcPathExist() {
        List<AigcItem> aigcItems;
        AigcSlotParams aigcSlotParams = this.aigc;
        if (aigcSlotParams != null && (aigcItems = aigcSlotParams.getAigcItems()) != null && (!(aigcItems instanceof Collection) || !aigcItems.isEmpty())) {
            Iterator<T> it = aigcItems.iterator();
            while (it.hasNext()) {
                String preAigcPath = ((AigcItem) it.next()).getPreAigcPath();
                if (preAigcPath != null && preAigcPath.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public PixelRequireMaterial() {
        this(0, false, false, false, false, null, null, null, null, null, false, false, false, null, false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, false, false, new PixelPlasticMob(false, false, false, false, false));
    }

    public final void setAigc(AigcSlotParams aigcSlotParams) {
        this.aigc = aigcSlotParams;
    }

    public final void setAigcType(boolean z) {
        this.isAigcType = z;
    }

    public final void setAigci2t(boolean z) {
        this.aigci2t = z;
    }

    public final void setAsyncAIEffect(boolean z) {
        this.asyncAIEffect = z;
    }

    public final void setCrop(ItemCrop itemCrop) {
        this.crop = itemCrop;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public final void setEnterCutPage(boolean z) {
        this.isEnterCutPage = z;
    }

    public final void setFreezeFrame(boolean z) {
        this.isFreezeFrame = z;
    }

    public final void setLiveMode(Boolean bool) {
        this.isLiveMode = bool;
    }

    public final void setMaterialConfig(MaterialConfig materialConfig) {
        this.materialConfig = materialConfig;
    }

    public final void setNotTemplate(boolean z) {
        this.notTemplate = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setSourceStartTime(long j) {
        this.sourceStartTime = j;
    }

    public final void setMob(PixelPlasticMob pixelPlasticMob) {
        Intrinsics.checkNotNullParameter(pixelPlasticMob, "<set-?>");
        this.mob = pixelPlasticMob;
    }

    public PixelRequireMaterial(int i, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3, String str4, AigcSlotParams aigcSlotParams, boolean z5, boolean z6, boolean z7, MaterialConfig materialConfig, boolean z8, boolean z9, boolean z10, Integer num, Integer num2, long j, ItemCrop itemCrop, Boolean bool, boolean z11, boolean z12, PixelPlasticMob mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.duration = i;
        this.prepare = z;
        this.isGamePlay = z2;
        this.isKoutu = z3;
        this.isRewind = z4;
        this.reproductionId = str;
        this.uuid = str2;
        this.mutableSlotId = str3;
        this.aigcCreateRoleType = str4;
        this.aigc = aigcSlotParams;
        this.isFreezeFrame = z5;
        this.aigci2t = z6;
        this.isAigcType = z7;
        this.materialConfig = materialConfig;
        this.isEdit = z8;
        this.isEnterCutPage = z9;
        this.isSelected = z10;
        this.slotWidth = num;
        this.slotHeight = num2;
        this.sourceStartTime = j;
        this.crop = itemCrop;
        this.isLiveMode = bool;
        this.asyncAIEffect = z11;
        this.notTemplate = z12;
        this.mob = mob;
    }
}
