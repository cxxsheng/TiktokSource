package com.ss.android.ugc.aweme.commercialize.model;

import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import java.util.List;

/* loaded from: classes38.dex */
public class PublishExtensionModel {

    @SerializedName("anchor_content")
    public String anchorContent;

    @SerializedName("anchor_icon")
    public UrlModel anchorIcon;

    @SerializedName("anchor_tag")
    public String anchorTag;

    @SerializedName("anchor_title")
    public String anchorTitle;

    @SerializedName("avatar_decoration_id")
    public String avatarDecorationId;
    public boolean commerceChallengeWithNationalTask;
    public String dataType;
    public String enterpriseMarketingToolsData;

    @SerializedName("is_star_atlas")
    public boolean isStarAtlas;

    @SerializedName("mission_id")
    public String missionId;

    @SerializedName("mission_name")
    public String missionName;

    @SerializedName("mission_type")
    public String missionType;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("national_task_enter_from")
    public String nationalTaskEnterFrom;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("outer_star_atlas")
    public String outerStarAtlas;
    public String referSeedId;
    public String referSeedName;

    @SerializedName("related_hot_sentence")
    public String relatedHotSentence;
    public String seedId;
    public String seedName;

    @SerializedName("sentence_id")
    public String sentenceId;

    @SerializedName("source")
    public int source;

    @SerializedName("star_atlas_content")
    public String starAtlasContent;

    @SerializedName("star_atlas_extra")
    public String starAtlasExtra;

    @SerializedName("star_atlas_order_id")
    public long starAtlasOrderId;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("zip_uri")
    public String zipUri;

    @SerializedName("anchor_id")
    public String anchorId = "";

    @SerializedName("anchor_business_type")
    public int anchorBusinessType = AnchorBusinessType.NO_TYPE.getTYPE();

    @SerializedName("task_id")
    public String nationalTaskId = "";

    @SerializedName("mission_editable")
    public boolean missionEditable = true;

    @SerializedName("is_assign_mission")
    public Boolean isAssignMission = Boolean.FALSE;

    @SerializedName("exclude_custom_sticker_entrance")
    public boolean excludeCustomStickerEntrance = false;

    @SerializedName("recommend_anchor")
    public List<AnchorPublishStruct> recommendAnchor = null;

    public int getAnchorBusinessType() {
        return this.anchorBusinessType;
    }

    public String getAnchorContent() {
        return this.anchorContent;
    }

    public UrlModel getAnchorIcon() {
        return this.anchorIcon;
    }

    public String getAnchorId() {
        return this.anchorId;
    }

    public String getAnchorTag() {
        return this.anchorTag;
    }

    public String getAnchorTitle() {
        return this.anchorTitle;
    }

    public String getAvatarDecorationId() {
        return this.avatarDecorationId;
    }

    public boolean getExcludeCustomStickerEntrance() {
        return this.excludeCustomStickerEntrance;
    }

    public Boolean getIsAssignMission() {
        return this.isAssignMission;
    }

    public String getMpUrl() {
        return this.mpUrl;
    }

    public String getRelatedHotSentence() {
        return this.relatedHotSentence;
    }

    public String getSentenceId() {
        return this.sentenceId;
    }

    public int getSource() {
        return this.source;
    }

    public String getStarAtlasContent() {
        return this.starAtlasContent;
    }

    public boolean isStarAtlas() {
        return this.isStarAtlas;
    }

    public long getStarAtlasOrderId() {
        if (CommercializeGlueService.LJJIFFI().LJIIJJI()) {
            return this.starAtlasOrderId;
        }
        return 0L;
    }

    public static Gson getOptGson() {
        if (CommercializeGlueService.LJJIFFI() != null) {
            return CommercializeGlueService.LJJIFFI().LJJI();
        }
        return new Gson();
    }

    public void setAnchorBusinessType(int i) {
        this.anchorBusinessType = i;
    }

    public void setAnchorContent(String str) {
        this.anchorContent = str;
    }

    public void setAnchorIcon(UrlModel urlModel) {
        this.anchorIcon = urlModel;
    }

    public void setAnchorId(String str) {
        this.anchorId = str;
    }

    public void setAnchorTag(String str) {
        this.anchorTag = str;
    }

    public void setAnchorTitle(String str) {
        this.anchorTitle = str;
    }

    public void setAvatarDecorationId(String str) {
        this.avatarDecorationId = str;
    }

    public void setExcludeCustomStickerEntrance(boolean z) {
        this.excludeCustomStickerEntrance = z;
    }

    public void setIsAssignMission(Boolean bool) {
        this.isAssignMission = bool;
    }

    public void setMissionId(String str) {
        this.missionId = str;
    }

    public void setMissionName(String str) {
        this.missionName = str;
    }

    public void setMissionType(String str) {
        this.missionType = str;
    }

    public void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public void setRelatedHotSentence(String str) {
        this.relatedHotSentence = str;
    }

    public void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setStarAtlasContent(String str) {
        this.starAtlasContent = str;
    }

    public void setStarAtlasOrderId(long j) {
        this.starAtlasOrderId = j;
    }

    public static String toString(PublishExtensionModel publishExtensionModel) {
        if (publishExtensionModel == null) {
            return null;
        }
        return GsonProtectorUtils.toJson(getOptGson(), publishExtensionModel);
    }

    public static PublishExtensionModel fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return new PublishExtensionModel();
        }
        return (PublishExtensionModel) GsonProtectorUtils.fromJson(getOptGson(), str, PublishExtensionModel.class);
    }

    public void setStarAtlas(boolean z) {
        if (CommercializeGlueService.LJJIFFI().LJIIJJI()) {
            this.isStarAtlas = z;
        } else {
            this.isStarAtlas = false;
        }
    }
}
