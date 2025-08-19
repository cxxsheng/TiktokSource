package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.api.Required;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commercialize.model.ColorRgb;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.IntAsBooleanAdapter;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import com.ss.android.ugc.aweme.utils.ReplaceLineEndAdapter;
import com.ss.ugc.aweme.ChallengeTemplate;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class Challenge extends ModelChecker implements Serializable {

    @SerializedName("ab_version")
    public int abVersion;

    @SerializedName("activity_creation_schema")
    public String activityCreationSchema;

    @SerializedName("activity_type")
    public int activityType;

    @SerializedName("allow_upload_cover")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean allowUploadCover;

    @SerializedName("dynamic_cover_photo")
    public UrlModel animateCoverPhoto;

    @SerializedName("cha_attrs")
    public List<String> attrs;

    @SerializedName("author")
    public User author;

    @SerializedName("background_image_url")
    public UrlModel backgroundImageUrl;

    @SerializedName("baike_schema")
    public String baikeSchema;

    @SerializedName("is_history_billboard")
    public boolean billBoardIsHistory;

    @SerializedName("billboard_name")
    public String billBoardName;

    @SerializedName("billboard_rank")
    public int billBoardRank;

    @SerializedName("billboard_type")
    public int billBoardType;

    @SerializedName("billboard_url")
    public String billBoardUrl;

    @SerializedName("billboard_version")
    public int billBoardVersion;

    @SerializedName("category_cover_info")
    public CategoryCoverStruct categoryCover;

    @SerializedName("announcement_info")
    public ChallengeAnnouncement challengeAnnouncement;

    @SerializedName("cover_photo")
    public String challengeBgUrl;

    @SerializedName("challenge_billboard")
    public ChallengeBillboard challengeBillboard;

    @SerializedName("disclaimer")
    public ChallengeDisclaimer challengeDisclaimer;

    @SerializedName("e_commerce_cards")
    public List<ChallengeECLiveCard> challengeECLiveCardList;

    @SerializedName("cha_name")
    public String challengeName;

    @SerializedName("new_cover_photo")
    public UrlModel challengeNewCoverPhoto;

    @SerializedName("hashtag_profile")
    public String challengeProfileUrl;

    @SerializedName("sticker_detail")
    @JsonAdapter(JsonToStringAdapter.class)
    public String challengeStickerDetail;

    @SerializedName("cid")
    @Required
    public String cid;

    @SerializedName("collect_stat")
    public int collectStatus;

    @SerializedName("color_mode")
    public int colorMode;

    @SerializedName("banner_list")
    public List<CommerceChallengeBanner> commerceChallengeBannerList;

    @SerializedName("commerce_challenge_task")
    public CommerceChallengeTask commerceChallengeTask;

    @SerializedName("commerce_sub_type")
    public int commerceSubType;

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("connect_music")
    public List<Music> connectMusics;

    @SerializedName("content_type")
    public int contentType;

    @SerializedName("cover_item")
    public UrlModel coverItem;

    @SerializedName("cover_link_data")
    public CommerceCoverLinkConfig coverLinkConfig;

    @SerializedName("desc")
    @JsonAdapter(ReplaceLineEndAdapter.class)
    public String desc;

    @SerializedName("duet_awemes")
    public List<Aweme> duetAwemes;

    @SerializedName("dynamic_activity_info")
    public String dynamicActivityInfo;

    @SerializedName("game_tpl_id")
    public String dynamicCameraLynxChannel;

    @SerializedName("dynamic_camera_schema")
    public String dynamicCameraSchema;

    @SerializedName("dynamic_camera_schema_list")
    public List<String> dynamicCameraSchemaList;

    @SerializedName("dynamic_list")
    public List<DynamicPatch> dynamicPatchList;

    @SerializedName("elastic_layer_title")
    public String elasticLayerTitle;

    @SerializedName("end_color")
    public String endColor;

    @SerializedName("extra_attr")
    public ChallengeExtraAttrStruct extraAttrStruct;

    @SerializedName("flash_id")
    public String flashId;

    @SerializedName("forbid_shoot_toast_message")
    public String forbidShootToastMessage;

    @SerializedName("has_related_poi")
    public int hasRelatedPoi;

    @SerializedName("image_upon_camera")
    public String imageUponCamera;

    @SerializedName("inquiry")
    public InquiryStruct inquiryStruct;

    @SerializedName("inspire_id")
    public String inspireId;

    @SerializedName("is_challenge")
    public int isChallenge;

    @SerializedName("is_commerce")
    public boolean isCommerceAndValid;

    @SerializedName("is_commerce_camera")
    public boolean isCommerceCamera;

    @SerializedName("is_hot_search")
    public int isHotSearch;

    @SerializedName("is_strong_music")
    @JsonAdapter(IntAsBooleanAdapter.class)
    public boolean isStrongMusic;

    @SerializedName("k_song_id")
    public String kSongId;

    @SerializedName("k_song_tab")
    public String kSongTab;

    @SerializedName("link_action")
    public String linkAction;

    @SerializedName("link_text")
    public String linkText;

    @SerializedName("link_title")
    public String linkTitle;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("background_gradient")
    public BackGroundGradient mBackGroundGradient;

    @SerializedName("elastic_layers")
    public List<ChallengeElasticLayer> mChallengeElasticLayers;

    @SerializedName("is_status")
    public int mStatus;

    @SerializedName("sub_challenges")
    public List<SubChallenge> mSubChallenges;

    @SerializedName("related_media_source")
    public RelatedMediaSourceStruct mediaSource;

    @SerializedName("merge_tabs_type")
    public int mergeTabsType;

    @SerializedName("mod_color")
    public ColorRgb modColor;

    @SerializedName("module_type")
    public int moduleType;

    @SerializedName("mv_id")
    public String mvId;

    @SerializedName("mv_type")
    public Integer mvType;

    @SerializedName("negative_content_text")
    public String negativeContentTip;

    @SerializedName("label_origin_author")
    public String originAuthor;

    @SerializedName("is_pgcshow")
    public boolean pgcshow;

    @SerializedName("profile_tag")
    public String profileTagUrl;

    @SerializedName("publish_type")
    public int publishType;

    @SerializedName("related_challenges")
    public List<Challenge> relatedChallenges;

    @SerializedName("related_series_source")
    public SeriesStructV2 relatedSeriesSource;
    public String requestId;

    @SerializedName("retain_window_schema")
    public String retainWindowSchema;

    @SerializedName("schema")
    public String schema;

    @SerializedName("search_schema")
    public String searchSchema;

    @SerializedName("shadow_color")
    public ColorRgb shadowColor;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("show_items")
    public List<ShowItemsStruct> showItems;

    @SerializedName("spring_game_id")
    public String springGameId;

    @SerializedName("start_color")
    public String starColor;

    @SerializedName("star_user")
    public User starUser;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("tag")
    public int tag;

    @SerializedName("button")
    public ChallengeTransform transfrom;

    @SerializedName("type")
    public int type;

    @SerializedName("ugc_template")
    public ChallengeTemplate ugcTemplate;

    @SerializedName("use_count_desc")
    public String useCountDesc;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("vertical_type")
    public int verticalType;

    @SerializedName("video_3d")
    public Commerce3DVideo video3d;

    @SerializedName("view_count")
    public long viewCount;
    public static final Parcelable.Creator<Challenge> CREATOR = new C445510HSg(Challenge.class);
    public static final ProtoAdapter<Challenge> ADAPTER = new ProtobufChallengeStructV2Adapter();

    public interface ChallengeSubType {
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cid);
        parcel.writeString(this.challengeName);
        parcel.writeString(this.desc);
        parcel.writeString(this.schema);
        parcel.writeString(this.baikeSchema);
        parcel.writeParcelable(this.author, i);
        parcel.writeParcelable(this.starUser, i);
        parcel.writeInt(this.userCount);
        parcel.writeLong(this.viewCount);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeByte(this.isStrongMusic ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.connectMusics);
        parcel.writeString(this.originAuthor);
        parcel.writeInt(this.type);
        parcel.writeByte(this.pgcshow ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.relatedChallenges);
        parcel.writeInt(this.subType);
        parcel.writeParcelable(this.backgroundImageUrl, i);
        parcel.writeString(this.stickerId);
        parcel.writeString(this.challengeStickerDetail);
        parcel.writeString(this.linkText);
        parcel.writeString(this.linkAction);
        parcel.writeString(this.linkTitle);
        parcel.writeInt(this.linkType);
        parcel.writeInt(this.collectStatus);
        parcel.writeParcelable(this.coverItem, i);
        parcel.writeInt(this.hasRelatedPoi);
        parcel.writeParcelable(this.video3d, i);
        parcel.writeString(this.requestId);
        parcel.writeInt(this.isChallenge);
        parcel.writeParcelable(this.challengeDisclaimer, i);
        parcel.writeParcelable(this.challengeAnnouncement, i);
        parcel.writeInt(this.contentType);
        parcel.writeInt(this.moduleType);
        parcel.writeString(this.profileTagUrl);
        parcel.writeStringList(this.attrs);
        parcel.writeParcelable(this.transfrom, i);
        parcel.writeString(this.challengeProfileUrl);
        parcel.writeString(this.challengeBgUrl);
        parcel.writeParcelable(this.challengeNewCoverPhoto, i);
        parcel.writeParcelable(this.animateCoverPhoto, i);
        parcel.writeParcelable(this.coverLinkConfig, i);
        parcel.writeTypedList(this.challengeECLiveCardList);
        parcel.writeString(this.flashId);
        parcel.writeString(this.starColor);
        parcel.writeString(this.endColor);
        parcel.writeTypedList(this.mChallengeElasticLayers);
        parcel.writeString(this.elasticLayerTitle);
        parcel.writeTypedList(this.duetAwemes);
        parcel.writeParcelable(this.challengeBillboard, i);
        parcel.writeParcelable(this.extraAttrStruct, i);
        parcel.writeString(this.negativeContentTip);
        parcel.writeString(this.inspireId);
        parcel.writeInt(this.isHotSearch);
        parcel.writeByte(this.allowUploadCover ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCommerceAndValid ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCommerceCamera ? (byte) 1 : (byte) 0);
        parcel.writeString(this.dynamicCameraLynxChannel);
        parcel.writeString(this.dynamicCameraSchema);
        parcel.writeString(this.dynamicActivityInfo);
        parcel.writeParcelable(this.categoryCover, i);
        parcel.writeStringList(this.dynamicCameraSchemaList);
        parcel.writeString(this.retainWindowSchema);
        parcel.writeString(this.imageUponCamera);
        parcel.writeString(this.forbidShootToastMessage);
        parcel.writeInt(this.commerceSubType);
        parcel.writeTypedList(this.commerceChallengeBannerList);
        parcel.writeTypedList(this.showItems);
        parcel.writeParcelable(this.inquiryStruct, i);
        parcel.writeString(this.mvId);
        if (this.mvType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.mvType.intValue());
        }
        parcel.writeString(this.springGameId);
        parcel.writeInt(this.mStatus);
        parcel.writeParcelable(this.mediaSource, i);
        parcel.writeParcelable(this.relatedSeriesSource, i);
        parcel.writeTypedList(this.dynamicPatchList);
        parcel.writeString(this.billBoardUrl);
        parcel.writeInt(this.verticalType);
        parcel.writeInt(this.activityType);
        parcel.writeParcelable(this.mBackGroundGradient, i);
        parcel.writeByte(this.billBoardIsHistory ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.billBoardRank);
        parcel.writeInt(this.billBoardVersion);
        parcel.writeInt(this.billBoardType);
        parcel.writeString(this.billBoardName);
        parcel.writeString(this.kSongTab);
        parcel.writeString(this.kSongId);
        parcel.writeInt(this.tag);
        parcel.writeInt(this.mergeTabsType);
        parcel.writeParcelable(this.commerceChallengeTask, i);
        parcel.writeString(this.activityCreationSchema);
        parcel.writeTypedList(this.mSubChallenges);
        parcel.writeInt(this.abVersion);
        parcel.writeParcelable(this.modColor, i);
        parcel.writeParcelable(this.shadowColor, i);
        parcel.writeInt(this.colorMode);
        parcel.writeString(this.complianceData);
        parcel.writeString(this.useCountDesc);
        parcel.writeString(this.searchSchema);
        parcel.writeParcelable(this.ugcTemplate, i);
        parcel.writeInt(this.publishType);
    }

    public boolean allowUploadCover() {
        return this.allowUploadCover;
    }

    public Commerce3DVideo get3dVideo() {
        return this.video3d;
    }

    public int getActivityType() {
        return this.activityType;
    }

    public UrlModel getAnimateCoverPhoto() {
        return this.animateCoverPhoto;
    }

    public List<String> getAttrs() {
        return this.attrs;
    }

    public User getAuthor() {
        return this.author;
    }

    public BackGroundGradient getBackGroundGradient() {
        return this.mBackGroundGradient;
    }

    public UrlModel getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public String getBaikeSchema() {
        return this.baikeSchema;
    }

    public String getBillBoardName() {
        return this.billBoardName;
    }

    public int getBillBoardRank() {
        return this.billBoardRank;
    }

    public int getBillBoardType() {
        return this.billBoardType;
    }

    public String getBillBoardUrl() {
        return this.billBoardUrl;
    }

    public int getBillBoardVersion() {
        return this.billBoardVersion;
    }

    public CategoryCoverStruct getCategoryCover() {
        return this.categoryCover;
    }

    public ChallengeAnnouncement getChallengeAnnouncement() {
        return this.challengeAnnouncement;
    }

    public String getChallengeBgUrl() {
        return this.challengeBgUrl;
    }

    public ChallengeDisclaimer getChallengeDisclaimer() {
        return this.challengeDisclaimer;
    }

    public List<ChallengeECLiveCard> getChallengeECLiveCardList() {
        return this.challengeECLiveCardList;
    }

    public List<ChallengeElasticLayer> getChallengeElasticLayers() {
        return this.mChallengeElasticLayers;
    }

    public String getChallengeName() {
        return this.challengeName;
    }

    public UrlModel getChallengeNewCoverPhoto() {
        return this.challengeNewCoverPhoto;
    }

    public String getChallengeProfileUrl() {
        return this.challengeProfileUrl;
    }

    public String getChallengeStickerDetail() {
        return this.challengeStickerDetail;
    }

    public String getCid() {
        return this.cid;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public CommerceChallengeTask getCommerceChallengeTask() {
        return this.commerceChallengeTask;
    }

    public String getComplianceData() {
        return this.complianceData;
    }

    public List<Music> getConnectMusics() {
        return this.connectMusics;
    }

    public int getContentType() {
        return this.contentType;
    }

    public UrlModel getCoverItem() {
        return this.coverItem;
    }

    public CommerceCoverLinkConfig getCoverLinkConfig() {
        return this.coverLinkConfig;
    }

    public String getDesc() {
        return this.desc;
    }

    public List<Aweme> getDuetAwemes() {
        return this.duetAwemes;
    }

    public String getDynamicActivityInfo() {
        return this.dynamicActivityInfo;
    }

    public String getDynamicCameraLynxChannel() {
        return this.dynamicCameraLynxChannel;
    }

    public String getDynamicCameraSchema() {
        return this.dynamicCameraSchema;
    }

    public List<String> getDynamicCameraSchemaList() {
        return this.dynamicCameraSchemaList;
    }

    public List<DynamicPatch> getDynamicPatchList() {
        return this.dynamicPatchList;
    }

    public String getElasticLayerTitle() {
        return this.elasticLayerTitle;
    }

    public String getEndColor() {
        return this.endColor;
    }

    public String getFlashId() {
        return this.flashId;
    }

    public String getForbidShootToastMessage() {
        return this.forbidShootToastMessage;
    }

    public String getImageUponCamera() {
        return this.imageUponCamera;
    }

    public String getLinkAction() {
        return this.linkAction;
    }

    public String getLinkText() {
        return this.linkText;
    }

    public String getLinkTitle() {
        return this.linkTitle;
    }

    public RelatedMediaSourceStruct getMediaSource() {
        return this.mediaSource;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public String getMvId() {
        return this.mvId;
    }

    public Integer getMvType() {
        return this.mvType;
    }

    public String getProfileTagUrl() {
        return this.profileTagUrl;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getRetainWindowSchema() {
        return this.retainWindowSchema;
    }

    public String getSchema() {
        return this.schema;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public String getSpringGameId() {
        return this.springGameId;
    }

    public String getStarColor() {
        return this.starColor;
    }

    public User getStarUser() {
        return this.starUser;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public List<SubChallenge> getSubChallenges() {
        return this.mSubChallenges;
    }

    public int getSubType() {
        return this.subType;
    }

    public int getTag() {
        return this.tag;
    }

    public ChallengeTransform getTransfrom() {
        return this.transfrom;
    }

    public int getType() {
        return this.type;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public int getVerticalType() {
        return this.verticalType;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public String getkSongId() {
        return this.kSongId;
    }

    public String getkSongTab() {
        return this.kSongTab;
    }

    public boolean isBillBoardIsHistory() {
        return this.billBoardIsHistory;
    }

    public boolean isCommerce() {
        return this.isCommerceAndValid;
    }

    public boolean isCommerceAndValid() {
        return this.isCommerceAndValid;
    }

    public boolean isPgcshow() {
        return this.pgcshow;
    }

    public boolean isStrongMusic() {
        return this.isStrongMusic;
    }

    public boolean shouldUseCommerceCamera() {
        return this.isCommerceCamera;
    }

    public boolean hasRelatedPoi() {
        if (this.hasRelatedPoi == 1) {
            return true;
        }
        return false;
    }

    public boolean isChallenge() {
        if (this.isChallenge == 1) {
            return true;
        }
        return false;
    }

    public boolean isTrending() {
        if (this.isHotSearch == 1) {
            return true;
        }
        return false;
    }

    public boolean isVsChallenge() {
        if (this.activityType == 1) {
            return true;
        }
        return false;
    }

    public long getDisplayCount() {
        long viewCount = getViewCount();
        if (viewCount < 0) {
            return getUserCount();
        }
        return viewCount;
    }

    public String getModColor() {
        ColorRgb colorRgb = this.modColor;
        if (colorRgb != null) {
            return colorRgb.transColorString();
        }
        return "#FFFFFF";
    }

    public String getShadowColor() {
        ColorRgb colorRgb = this.shadowColor;
        if (colorRgb != null) {
            return colorRgb.transColorString();
        }
        return "#FFFFFF";
    }

    public int hashCode() {
        String str = this.cid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public Boolean isLightText() {
        boolean z = true;
        if (this.colorMode != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isLinkActionAsOpenUrl() {
        if (this.linkType == 7) {
            return true;
        }
        return false;
    }

    public Challenge() {
        this.viewCount = -1L;
        this.relatedChallenges = new ArrayList();
        this.commerceSubType = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean useUpdateVersion() {
        /*
            r2 = this;
            boolean r0 = r2.isCommerce()
            if (r0 == 0) goto L10
            int r1 = r2.abVersion
            r0 = 1
            if (r1 != r0) goto L10
        Lb:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L10:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.Challenge.useUpdateVersion():java.lang.Boolean");
    }

    public void setActivityType(int i) {
        this.activityType = i;
    }

    public void setAnimateCoverPhoto(UrlModel urlModel) {
        this.animateCoverPhoto = urlModel;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    public void setBackGroundGradient(BackGroundGradient backGroundGradient) {
        this.mBackGroundGradient = backGroundGradient;
    }

    public void setBackgroundImageUrl(UrlModel urlModel) {
        this.backgroundImageUrl = urlModel;
    }

    public void setBaikeSchema(String str) {
        this.baikeSchema = str;
    }

    public void setBillBoardIsHistory(boolean z) {
        this.billBoardIsHistory = z;
    }

    public Challenge setBillBoardName(String str) {
        this.billBoardName = str;
        return this;
    }

    public void setBillBoardRank(int i) {
        this.billBoardRank = i;
    }

    public void setBillBoardType(int i) {
        this.billBoardType = i;
    }

    public void setBillBoardUrl(String str) {
        this.billBoardUrl = str;
    }

    public void setBillBoardVersion(int i) {
        this.billBoardVersion = i;
    }

    public void setChallengeAnnouncement(ChallengeAnnouncement challengeAnnouncement) {
        this.challengeAnnouncement = challengeAnnouncement;
    }

    public void setChallengeECLiveCardList(List<ChallengeECLiveCard> list) {
        this.challengeECLiveCardList = list;
    }

    public void setChallengeElasticLayers(List<ChallengeElasticLayer> list) {
        this.mChallengeElasticLayers = list;
    }

    public void setChallengeName(String str) {
        this.challengeName = str;
    }

    public void setChallengeNewCoverPhoto(UrlModel urlModel) {
        this.challengeNewCoverPhoto = urlModel;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public void setCommerce(boolean z) {
        this.isCommerceAndValid = z;
    }

    public void setCommerceChallengeTask(CommerceChallengeTask commerceChallengeTask) {
        this.commerceChallengeTask = commerceChallengeTask;
    }

    public void setComplianceData(String str) {
        this.complianceData = str;
    }

    public void setConnectMusics(List<Music> list) {
        this.connectMusics = list;
    }

    public void setCoverLinkConfig(CommerceCoverLinkConfig commerceCoverLinkConfig) {
        this.coverLinkConfig = commerceCoverLinkConfig;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDuetAwemes(List<Aweme> list) {
        this.duetAwemes = list;
    }

    public Challenge setDynamicPatchList(List<DynamicPatch> list) {
        this.dynamicPatchList = list;
        return this;
    }

    public void setElasticLayerTitle(String str) {
        this.elasticLayerTitle = str;
    }

    public void setEndColor(String str) {
        this.endColor = str;
    }

    public void setLinkAction(String str) {
        this.linkAction = str;
    }

    public void setLinkText(String str) {
        this.linkText = str;
    }

    public void setLinkTitle(String str) {
        this.linkTitle = str;
    }

    public void setMediaSource(RelatedMediaSourceStruct relatedMediaSourceStruct) {
        this.mediaSource = relatedMediaSourceStruct;
    }

    public void setMvId(String str) {
        this.mvId = str;
    }

    public void setMvType(Integer num) {
        this.mvType = num;
    }

    public void setOriginAuthor(String str) {
        this.originAuthor = str;
    }

    public void setRelatedChallenges(List<Challenge> list) {
        this.relatedChallenges = list;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setStarColor(String str) {
        this.starColor = str;
    }

    public void setStarUser(User user) {
        this.starUser = user;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public void setVerticalType(int i) {
        this.verticalType = i;
    }

    public void setkSongId(String str) {
        this.kSongId = str;
    }

    public void setkSongTab(String str) {
        this.kSongTab = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Challenge)) {
            return false;
        }
        return TextUtils.equals(this.cid, ((Challenge) obj).cid);
    }

    public Challenge(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Integer numValueOf;
        super(parcel);
        this.viewCount = -1L;
        this.relatedChallenges = new ArrayList();
        this.commerceSubType = 0;
        this.cid = parcel.readString();
        this.challengeName = parcel.readString();
        this.desc = parcel.readString();
        this.schema = parcel.readString();
        this.baikeSchema = parcel.readString();
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
        this.starUser = (User) parcel.readParcelable(User.class.getClassLoader());
        this.userCount = parcel.readInt();
        this.viewCount = parcel.readLong();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isStrongMusic = z;
        this.connectMusics = parcel.createTypedArrayList(Music.CREATOR);
        this.originAuthor = parcel.readString();
        this.type = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.pgcshow = z2;
        this.relatedChallenges = parcel.createTypedArrayList(CREATOR);
        this.subType = parcel.readInt();
        this.backgroundImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.stickerId = parcel.readString();
        this.challengeStickerDetail = parcel.readString();
        this.linkText = parcel.readString();
        this.linkAction = parcel.readString();
        this.linkTitle = parcel.readString();
        this.linkType = parcel.readInt();
        this.collectStatus = parcel.readInt();
        this.coverItem = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.hasRelatedPoi = parcel.readInt();
        this.video3d = (Commerce3DVideo) parcel.readParcelable(Commerce3DVideo.class.getClassLoader());
        this.requestId = parcel.readString();
        this.isChallenge = parcel.readInt();
        this.challengeDisclaimer = (ChallengeDisclaimer) parcel.readParcelable(ChallengeDisclaimer.class.getClassLoader());
        this.challengeAnnouncement = (ChallengeAnnouncement) parcel.readParcelable(ChallengeAnnouncement.class.getClassLoader());
        this.contentType = parcel.readInt();
        this.moduleType = parcel.readInt();
        this.profileTagUrl = parcel.readString();
        this.attrs = parcel.createStringArrayList();
        this.transfrom = (ChallengeTransform) parcel.readParcelable(ChallengeTransform.class.getClassLoader());
        this.challengeProfileUrl = parcel.readString();
        this.challengeBgUrl = parcel.readString();
        this.challengeNewCoverPhoto = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.animateCoverPhoto = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.coverLinkConfig = (CommerceCoverLinkConfig) parcel.readParcelable(CommerceCoverLinkConfig.class.getClassLoader());
        this.challengeECLiveCardList = parcel.createTypedArrayList(ChallengeECLiveCard.CREATOR);
        this.flashId = parcel.readString();
        this.starColor = parcel.readString();
        this.endColor = parcel.readString();
        this.mChallengeElasticLayers = parcel.createTypedArrayList(ChallengeElasticLayer.CREATOR);
        this.elasticLayerTitle = parcel.readString();
        this.duetAwemes = parcel.createTypedArrayList(Aweme.CREATOR);
        this.challengeBillboard = (ChallengeBillboard) parcel.readParcelable(ChallengeBillboard.class.getClassLoader());
        this.extraAttrStruct = (ChallengeExtraAttrStruct) parcel.readParcelable(ChallengeExtraAttrStruct.class.getClassLoader());
        this.negativeContentTip = parcel.readString();
        this.inspireId = parcel.readString();
        this.isHotSearch = parcel.readInt();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.allowUploadCover = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isCommerceAndValid = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isCommerceCamera = z5;
        this.dynamicCameraLynxChannel = parcel.readString();
        this.dynamicCameraSchema = parcel.readString();
        this.dynamicActivityInfo = parcel.readString();
        this.categoryCover = (CategoryCoverStruct) parcel.readParcelable(CategoryCoverStruct.class.getClassLoader());
        this.dynamicCameraSchemaList = parcel.createStringArrayList();
        this.retainWindowSchema = parcel.readString();
        this.imageUponCamera = parcel.readString();
        this.forbidShootToastMessage = parcel.readString();
        this.commerceSubType = parcel.readInt();
        this.commerceChallengeBannerList = parcel.createTypedArrayList(CommerceChallengeBanner.CREATOR);
        this.showItems = parcel.createTypedArrayList(ShowItemsStruct.CREATOR);
        this.inquiryStruct = (InquiryStruct) parcel.readParcelable(InquiryStruct.class.getClassLoader());
        this.mvId = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.mvType = numValueOf;
        this.springGameId = parcel.readString();
        this.mStatus = parcel.readInt();
        this.mediaSource = (RelatedMediaSourceStruct) parcel.readParcelable(RelatedMediaSourceStruct.class.getClassLoader());
        this.relatedSeriesSource = (SeriesStructV2) parcel.readParcelable(SeriesStructV2.class.getClassLoader());
        this.dynamicPatchList = parcel.createTypedArrayList(DynamicPatch.CREATOR);
        this.billBoardUrl = parcel.readString();
        this.verticalType = parcel.readInt();
        this.activityType = parcel.readInt();
        this.mBackGroundGradient = (BackGroundGradient) parcel.readParcelable(BackGroundGradient.class.getClassLoader());
        this.billBoardIsHistory = parcel.readByte() != 0;
        this.billBoardRank = parcel.readInt();
        this.billBoardVersion = parcel.readInt();
        this.billBoardType = parcel.readInt();
        this.billBoardName = parcel.readString();
        this.kSongTab = parcel.readString();
        this.kSongId = parcel.readString();
        this.tag = parcel.readInt();
        this.mergeTabsType = parcel.readInt();
        this.commerceChallengeTask = (CommerceChallengeTask) parcel.readParcelable(CommerceChallengeTask.class.getClassLoader());
        this.activityCreationSchema = parcel.readString();
        this.mSubChallenges = parcel.createTypedArrayList(SubChallenge.CREATOR);
        this.abVersion = parcel.readInt();
        this.modColor = (ColorRgb) parcel.readParcelable(ColorRgb.class.getClassLoader());
        this.shadowColor = (ColorRgb) parcel.readParcelable(ColorRgb.class.getClassLoader());
        this.colorMode = parcel.readInt();
        this.complianceData = parcel.readString();
        this.useCountDesc = parcel.readString();
        this.searchSchema = parcel.readString();
        this.ugcTemplate = (ChallengeTemplate) parcel.readParcelable(ChallengeTemplate.class.getClassLoader());
        this.publishType = parcel.readInt();
    }
}
