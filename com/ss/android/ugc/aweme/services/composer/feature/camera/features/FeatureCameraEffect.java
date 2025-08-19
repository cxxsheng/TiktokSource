package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCameraEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraEffect> CREATOR = new Creator();
    public Boolean autoApplyEffectWithEnterMethod;

    @SerializedName("auto_open_slide_slip_bottom_sticker")
    public Boolean autoOpenSlideSlipBottomSticker;

    @SerializedName("auto_open_slide_slip_panel_on_enter")
    public Boolean autoOpenSlideSlipPanelOnEnter;
    public Boolean blockAIGCSyncEffect;
    public List<String> customEffectHandlerTag;

    @SerializedName("custom_panel_name")
    public String customPanelName;
    public List<String> customStickerFilterTag;
    public Boolean disableAiDanceEffect;

    @SerializedName("disable_auto_switch_camera")
    public Boolean disableAutoSwitchCamera;
    public Boolean doNotSaveDraftForAIGCAsync;

    @SerializedName("enable")
    public EnableMode enable;
    public Boolean filterBusiness;

    @SerializedName("panel_category_list")
    public List<EffectPanelCategory> panelCategoryList;

    @SerializedName("panel_category_params")
    public Map<String, String> panelCategoryParams;

    @SerializedName("per_category_params")
    public Map<String, Pair<String, String>> perCategoryParams;

    @SerializedName("record_over_sticker_panel")
    public Boolean recordOverStickerPanel;

    @SerializedName("slide_category")
    public String slideCategory;

    @SerializedName("slide_category_name")
    public String slideCategoryName;

    public static final class Creator implements Parcelable.Creator<FeatureCameraEffect> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEffect createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(EffectPanelCategory.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i5 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readSerializable());
                }
            }
            return new FeatureCameraEffect(enableModeValueOf, string, string2, string3, arrayList, linkedHashMap, linkedHashMap2, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraEffect[] newArray(int i) {
            return new FeatureCameraEffect[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        dest.writeString(this.customPanelName);
        dest.writeString(this.slideCategory);
        dest.writeString(this.slideCategoryName);
        List<EffectPanelCategory> list = this.panelCategoryList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<EffectPanelCategory> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        Map<String, String> map = this.panelCategoryParams;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        Map<String, Pair<String, String>> map2 = this.perCategoryParams;
        if (map2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map2.size());
            for (Map.Entry<String, Pair<String, String>> entry2 : map2.entrySet()) {
                dest.writeString(entry2.getKey());
                dest.writeSerializable(entry2.getValue());
            }
        }
        Boolean bool = this.recordOverStickerPanel;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableAutoSwitchCamera;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.autoOpenSlideSlipPanelOnEnter;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.autoOpenSlideSlipBottomSticker;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.filterBusiness;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.autoApplyEffectWithEnterMethod;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.customEffectHandlerTag);
        dest.writeStringList(this.customStickerFilterTag);
        Boolean bool7 = this.disableAiDanceEffect;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Boolean bool8 = this.blockAIGCSyncEffect;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        Boolean bool9 = this.doNotSaveDraftForAIGCAsync;
        if (bool9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool9.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoApplyEffectWithEnterMethod() {
        return this.autoApplyEffectWithEnterMethod;
    }

    public final Boolean getAutoOpenSlideSlipBottomSticker() {
        return this.autoOpenSlideSlipBottomSticker;
    }

    public final Boolean getAutoOpenSlideSlipPanelOnEnter() {
        return this.autoOpenSlideSlipPanelOnEnter;
    }

    public final Boolean getBlockAIGCSyncEffect() {
        return this.blockAIGCSyncEffect;
    }

    public final List<String> getCustomEffectHandlerTag() {
        return this.customEffectHandlerTag;
    }

    public final String getCustomPanelName() {
        return this.customPanelName;
    }

    public final List<String> getCustomStickerFilterTag() {
        return this.customStickerFilterTag;
    }

    public final Boolean getDisableAiDanceEffect() {
        return this.disableAiDanceEffect;
    }

    public final Boolean getDisableAutoSwitchCamera() {
        return this.disableAutoSwitchCamera;
    }

    public final Boolean getDoNotSaveDraftForAIGCAsync() {
        return this.doNotSaveDraftForAIGCAsync;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getFilterBusiness() {
        return this.filterBusiness;
    }

    public final List<EffectPanelCategory> getPanelCategoryList() {
        return this.panelCategoryList;
    }

    public final Map<String, String> getPanelCategoryParams() {
        return this.panelCategoryParams;
    }

    public final Map<String, Pair<String, String>> getPerCategoryParams() {
        return this.perCategoryParams;
    }

    public final Boolean getRecordOverStickerPanel() {
        return this.recordOverStickerPanel;
    }

    public final String getSlideCategory() {
        return this.slideCategory;
    }

    public final String getSlideCategoryName() {
        return this.slideCategoryName;
    }

    public FeatureCameraEffect() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAutoApplyEffectWithEnterMethod(Boolean bool) {
        this.autoApplyEffectWithEnterMethod = bool;
    }

    public final void setAutoOpenSlideSlipBottomSticker(Boolean bool) {
        this.autoOpenSlideSlipBottomSticker = bool;
    }

    public final void setAutoOpenSlideSlipPanelOnEnter(Boolean bool) {
        this.autoOpenSlideSlipPanelOnEnter = bool;
    }

    public final void setBlockAIGCSyncEffect(Boolean bool) {
        this.blockAIGCSyncEffect = bool;
    }

    public final void setCustomEffectHandlerTag(List<String> list) {
        this.customEffectHandlerTag = list;
    }

    public final void setCustomPanelName(String str) {
        this.customPanelName = str;
    }

    public final void setCustomStickerFilterTag(List<String> list) {
        this.customStickerFilterTag = list;
    }

    public final void setDisableAiDanceEffect(Boolean bool) {
        this.disableAiDanceEffect = bool;
    }

    public final void setDisableAutoSwitchCamera(Boolean bool) {
        this.disableAutoSwitchCamera = bool;
    }

    public final void setDoNotSaveDraftForAIGCAsync(Boolean bool) {
        this.doNotSaveDraftForAIGCAsync = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setFilterBusiness(Boolean bool) {
        this.filterBusiness = bool;
    }

    public final void setPanelCategoryList(List<EffectPanelCategory> list) {
        this.panelCategoryList = list;
    }

    public final void setPanelCategoryParams(Map<String, String> map) {
        this.panelCategoryParams = map;
    }

    public final void setPerCategoryParams(Map<String, Pair<String, String>> map) {
        this.perCategoryParams = map;
    }

    public final void setRecordOverStickerPanel(Boolean bool) {
        this.recordOverStickerPanel = bool;
    }

    public final void setSlideCategory(String str) {
        this.slideCategory = str;
    }

    public final void setSlideCategoryName(String str) {
        this.slideCategoryName = str;
    }

    public FeatureCameraEffect(EnableMode enableMode, String str, String str2, String str3, List<EffectPanelCategory> list, Map<String, String> map, Map<String, Pair<String, String>> map2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, List<String> list2, List<String> list3, Boolean bool7, Boolean bool8, Boolean bool9) {
        this.enable = enableMode;
        this.customPanelName = str;
        this.slideCategory = str2;
        this.slideCategoryName = str3;
        this.panelCategoryList = list;
        this.panelCategoryParams = map;
        this.perCategoryParams = map2;
        this.recordOverStickerPanel = bool;
        this.disableAutoSwitchCamera = bool2;
        this.autoOpenSlideSlipPanelOnEnter = bool3;
        this.autoOpenSlideSlipBottomSticker = bool4;
        this.filterBusiness = bool5;
        this.autoApplyEffectWithEnterMethod = bool6;
        this.customEffectHandlerTag = list2;
        this.customStickerFilterTag = list3;
        this.disableAiDanceEffect = bool7;
        this.blockAIGCSyncEffect = bool8;
        this.doNotSaveDraftForAIGCAsync = bool9;
    }
}
