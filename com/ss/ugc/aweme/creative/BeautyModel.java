package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BeautyModel implements Serializable {

    @SerializedName("applied_effect_ids")
    public List<String> appliedEffectIds;

    @SerializedName("beauty_meta_data")
    public List<BeautyMetadata> beautyMetaData;

    @SerializedName("beauty_panel_type")
    public String beautyPanelType;

    @SerializedName("beauty_type")
    public int beautyType;

    @SerializedName("beauty_value_map")
    public Map<String, Float> beautyValueMap;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("edit_page_beauty_info")
    public String editPageBeautyInfo;

    @SerializedName("face_beauty")
    public int faceBeauty;

    @SerializedName("selected_album_map")
    public Map<String, String> selectedAlbumMap;

    @SerializedName("selected_beauty_map")
    public Map<String, String> selectedBeautyMap;

    @SerializedName("use_beauty")
    public int useBeauty;

    public final List<String> getAppliedEffectIds() {
        return this.appliedEffectIds;
    }

    public final List<BeautyMetadata> getBeautyMetaData() {
        return this.beautyMetaData;
    }

    public final String getBeautyPanelType() {
        return this.beautyPanelType;
    }

    public final int getBeautyType() {
        return this.beautyType;
    }

    public final Map<String, Float> getBeautyValueMap() {
        return this.beautyValueMap;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getEditPageBeautyInfo() {
        return this.editPageBeautyInfo;
    }

    public final int getFaceBeauty() {
        return this.faceBeauty;
    }

    public final Map<String, String> getSelectedAlbumMap() {
        return this.selectedAlbumMap;
    }

    public final Map<String, String> getSelectedBeautyMap() {
        return this.selectedBeautyMap;
    }

    public final int getUseBeauty() {
        return this.useBeauty;
    }

    public BeautyModel() {
        this(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
    }

    public final void setBeautyPanelType(String str) {
        this.beautyPanelType = str;
    }

    public final void setBeautyType(int i) {
        this.beautyType = i;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setEditPageBeautyInfo(String str) {
        this.editPageBeautyInfo = str;
    }

    public final void setFaceBeauty(int i) {
        this.faceBeauty = i;
    }

    public final void setUseBeauty(int i) {
        this.useBeauty = i;
    }

    public final void setAppliedEffectIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.appliedEffectIds = list;
    }

    public final void setBeautyMetaData(List<BeautyMetadata> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beautyMetaData = list;
    }

    public final void setBeautyValueMap(Map<String, Float> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.beautyValueMap = map;
    }

    public final void setSelectedAlbumMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedAlbumMap = map;
    }

    public final void setSelectedBeautyMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedBeautyMap = map;
    }

    public BeautyModel(String str, Map<String, String> selectedBeautyMap, Map<String, Float> beautyValueMap, Map<String, String> selectedAlbumMap, String str2, List<String> appliedEffectIds, int i, int i2, int i3, List<BeautyMetadata> beautyMetaData, String str3) {
        Intrinsics.checkNotNullParameter(selectedBeautyMap, "selectedBeautyMap");
        Intrinsics.checkNotNullParameter(beautyValueMap, "beautyValueMap");
        Intrinsics.checkNotNullParameter(selectedAlbumMap, "selectedAlbumMap");
        Intrinsics.checkNotNullParameter(appliedEffectIds, "appliedEffectIds");
        Intrinsics.checkNotNullParameter(beautyMetaData, "beautyMetaData");
        this.categoryId = str;
        this.selectedBeautyMap = selectedBeautyMap;
        this.beautyValueMap = beautyValueMap;
        this.selectedAlbumMap = selectedAlbumMap;
        this.beautyPanelType = str2;
        this.appliedEffectIds = appliedEffectIds;
        this.faceBeauty = i;
        this.useBeauty = i2;
        this.beautyType = i3;
        this.beautyMetaData = beautyMetaData;
        this.editPageBeautyInfo = str3;
    }
}
