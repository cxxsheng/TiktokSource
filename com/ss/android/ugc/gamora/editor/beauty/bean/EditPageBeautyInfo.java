package com.ss.android.ugc.gamora.editor.beauty.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditPageBeautyInfo implements Serializable {

    @SerializedName("applied_effect_ids")
    public List<String> appliedEffectIds;

    @SerializedName("beauty_panel_type")
    public String beautyPanelType;

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("selected_beauty_map")
    public Map<String, String> selectedBeautyMap = new LinkedHashMap();

    @SerializedName("beauty_value_map")
    public Map<String, Float> beautyValueMap = new LinkedHashMap();

    @SerializedName("selected_album_map")
    public Map<String, String> selectedAlbumMap = new LinkedHashMap();
    public transient Map<String, String> a = new LinkedHashMap();
    public transient Map<ComposerBeauty, Float> b = new LinkedHashMap();

    public final List<String> getAppliedEffectIds() {
        return this.appliedEffectIds;
    }

    public final String getBeautyPanelType() {
        return this.beautyPanelType;
    }

    public final Map<String, Float> getBeautyValueMap() {
        return this.beautyValueMap;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final Map<ComposerBeauty, Float> getResetMap() {
        return this.b;
    }

    public final Map<String, String> getSelectBeautyExclusiveMap() {
        return this.a;
    }

    public final Map<String, String> getSelectedAlbumMap() {
        return this.selectedAlbumMap;
    }

    public final Map<String, String> getSelectedBeautyMap() {
        return this.selectedBeautyMap;
    }

    public final EditPageBeautyInfo deepCopy() {
        EditPageBeautyInfo editPageBeautyInfo = new EditPageBeautyInfo();
        editPageBeautyInfo.categoryId = this.categoryId;
        editPageBeautyInfo.selectedBeautyMap = mapCopy$default(this, this.selectedBeautyMap, null, 1, null);
        editPageBeautyInfo.beautyValueMap = mapCopy$default(this, this.beautyValueMap, null, 1, null);
        editPageBeautyInfo.selectedAlbumMap = mapCopy$default(this, this.selectedAlbumMap, null, 1, null);
        editPageBeautyInfo.a = mapCopy$default(this, this.a, null, 1, null);
        editPageBeautyInfo.b = mapCopy$default(this, this.b, null, 1, null);
        return editPageBeautyInfo;
    }

    public final void setAppliedEffectIds(List<String> list) {
        this.appliedEffectIds = list;
    }

    public final void setBeautyPanelType(String str) {
        this.beautyPanelType = str;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setBeautyValueMap(Map<String, Float> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.beautyValueMap = map;
    }

    public final void setResetMap(Map<ComposerBeauty, Float> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.b = map;
    }

    public final void setSelectBeautyExclusiveMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.a = map;
    }

    public final void setSelectedAlbumMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedAlbumMap = map;
    }

    public final void setSelectedBeautyMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedBeautyMap = map;
    }

    public static Map mapCopy$default(EditPageBeautyInfo editPageBeautyInfo, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map2 = new LinkedHashMap();
        }
        editPageBeautyInfo.getClass();
        map2.putAll(map);
        return map2;
    }
}
