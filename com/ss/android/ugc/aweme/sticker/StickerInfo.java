package com.ss.android.ugc.aweme.sticker;

import X.C0RXC;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes9.dex */
public final class StickerInfo implements Serializable {
    public static final C0RXC Companion = new Object() { // from class: X.0RXC
    };
    public static final long serialVersionUID = 1;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("effect_intensity")
    public String effectIntensity;

    @SerializedName("effect_ugc_data_path")
    public String effectUGCDataPath;

    @SerializedName("effect_ugc_id")
    public String effectUGCId;

    @SerializedName("grade_key")
    public String gradeKey;

    @SerializedName("is_default_prop")
    public String hasDefaultProp;

    @SerializedName("prop_impr_position")
    public String imprPosition;

    @SerializedName("is_audio_graph_output")
    public boolean isAudioGraphOutput;

    @SerializedName("is_auto_use_prop")
    public Boolean isAutoUseProp;

    @SerializedName("is_effect_passed_moderation")
    public boolean isEffectPassedModeration;

    @SerializedName("is_game_type_sticker")
    public boolean isGameTypeSticker;

    @SerializedName("is_mobile_effect")
    public boolean isMobileEffect;

    @SerializedName("is_music_beat")
    public boolean isMusicBeatSticker;

    @SerializedName("is_original_sticker")
    public boolean isOriginalSticker;

    @SerializedName("is_stackable_effect")
    public boolean isStackableEffect;

    @SerializedName("is_text_type_sticker")
    public boolean isTextTypeSticker;

    @SerializedName("prop_parent_id")
    public String mParentStickerId;

    @SerializedName("mention_user")
    public String mentionUserInfo;

    @SerializedName("mention_user_list")
    public List<String> mentionUserInfoList;
    public boolean needFilter;

    @SerializedName("prop_provider")
    public String propProvider;

    @SerializedName("prop_search_params")
    public String propSearchParams;

    @SerializedName("prop_source")
    public String propSource;

    @SerializedName("prop_tab_id")
    public String propTabId;

    @SerializedName("prop_zip_size")
    public String propZipSize;

    @SerializedName("rec_id")
    public String recId;

    @SerializedName("stackable_item_list")
    public String selectedEffectIds;

    @SerializedName("source")
    public Integer source;

    @SerializedName("prop_tab_order")
    public String tabOrder;

    @SerializedName("tab_type")
    public String tabType;

    @SerializedName("welfare_activity_id")
    public String welfareActivityId;

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final String getEffectIntensity() {
        return this.effectIntensity;
    }

    public final String getEffectUGCDataPath() {
        return this.effectUGCDataPath;
    }

    public final String getEffectUGCId() {
        return this.effectUGCId;
    }

    public final String getHasDefaultProp() {
        return this.hasDefaultProp;
    }

    public final String getImprPosition() {
        return this.imprPosition;
    }

    public final String getMParentStickerId() {
        return this.mParentStickerId;
    }

    public final String getMentionUserInfo() {
        return this.mentionUserInfo;
    }

    public final List<String> getMentionUserInfoList() {
        return this.mentionUserInfoList;
    }

    public final boolean getNeedFilter() {
        return this.needFilter;
    }

    public final String getPropProvider() {
        return this.propProvider;
    }

    public final String getPropSearchParams() {
        return this.propSearchParams;
    }

    public final String getPropSource() {
        return this.propSource;
    }

    public final String getPropTabId() {
        return this.propTabId;
    }

    public final String getPropZipSize() {
        return this.propZipSize;
    }

    public final String getRecId() {
        return this.recId;
    }

    public final String getSelectedEffectIds() {
        return this.selectedEffectIds;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getTabOrder() {
        return this.tabOrder;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final String getWelfareActivityId() {
        return this.welfareActivityId;
    }

    public final boolean isAudioGraphOutput() {
        return this.isAudioGraphOutput;
    }

    public final Boolean isAutoUseProp() {
        return this.isAutoUseProp;
    }

    public final boolean isEffectPassedModeration() {
        return this.isEffectPassedModeration;
    }

    public final boolean isGameTypeSticker() {
        return this.isGameTypeSticker;
    }

    public final boolean isMobileEffect() {
        return this.isMobileEffect;
    }

    public final boolean isMusicBeatSticker() {
        return this.isMusicBeatSticker;
    }

    public final boolean isOriginalSticker() {
        return this.isOriginalSticker;
    }

    public final boolean isStackableEffect() {
        return this.isStackableEffect;
    }

    public final boolean isTextTypeSticker() {
        return this.isTextTypeSticker;
    }

    public final String getGradeKey() {
        String str = this.gradeKey;
        if (str != null && str.length() != 0) {
            return this.gradeKey;
        }
        return "";
    }

    public final boolean hasImprPosition() {
        boolean z;
        String str = this.imprPosition;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean hasTabOrder() {
        boolean z;
        String str = this.tabOrder;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public StickerInfo() {
        this.needFilter = true;
        this.recId = "0";
        this.effectIntensity = "";
        this.hasDefaultProp = "";
        this.isAutoUseProp = Boolean.FALSE;
        this.tabType = "";
        this.isEffectPassedModeration = true;
    }

    public final void setAudioGraphOutput(boolean z) {
        this.isAudioGraphOutput = z;
    }

    public final void setAutoUseProp(Boolean bool) {
        this.isAutoUseProp = bool;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setEffectIntensity(String str) {
        this.effectIntensity = str;
    }

    public final void setEffectPassedModeration(boolean z) {
        this.isEffectPassedModeration = z;
    }

    public final void setEffectUGCDataPath(String str) {
        this.effectUGCDataPath = str;
    }

    public final void setEffectUGCId(String str) {
        this.effectUGCId = str;
    }

    public final void setGameTypeSticker(boolean z) {
        this.isGameTypeSticker = z;
    }

    public final void setGradeKey(String str) {
        this.gradeKey = str;
    }

    public final void setHasDefaultProp(String str) {
        this.hasDefaultProp = str;
    }

    public final void setImprPosition(String str) {
        this.imprPosition = str;
    }

    public final void setMParentStickerId(String str) {
        this.mParentStickerId = str;
    }

    public final void setMentionUserInfo(String str) {
        this.mentionUserInfo = str;
    }

    public final void setMentionUserInfoList(List<String> list) {
        this.mentionUserInfoList = list;
    }

    public final void setMobileEffect(boolean z) {
        this.isMobileEffect = z;
    }

    public final void setMusicBeatSticker(boolean z) {
        this.isMusicBeatSticker = z;
    }

    public final void setNeedFilter(boolean z) {
        this.needFilter = z;
    }

    public final void setOriginalSticker(boolean z) {
        this.isOriginalSticker = z;
    }

    public final void setPropProvider(String str) {
        this.propProvider = str;
    }

    public final void setPropSearchParams(String str) {
        this.propSearchParams = str;
    }

    public final void setPropSource(String str) {
        this.propSource = str;
    }

    public final void setPropTabId(String str) {
        this.propTabId = str;
    }

    public final void setPropZipSize(String str) {
        this.propZipSize = str;
    }

    public final void setSelectedEffectIds(String str) {
        this.selectedEffectIds = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public final void setStackableEffect(boolean z) {
        this.isStackableEffect = z;
    }

    public final void setTabOrder(String str) {
        this.tabOrder = str;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }

    public final void setTextTypeSticker(boolean z) {
        this.isTextTypeSticker = z;
    }

    public final void setWelfareActivityId(String str) {
        this.welfareActivityId = str;
    }

    public final void setRecId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recId = str;
    }

    public StickerInfo(String str, String str2, String str3, boolean z, boolean z2, Integer num, boolean z3) {
        this();
        this.propSource = str;
        this.gradeKey = str2;
        this.recId = str3 == null ? "0" : str3;
        this.isMobileEffect = z;
        this.isEffectPassedModeration = z3;
        this.isStackableEffect = z2;
        this.source = num;
    }
}
