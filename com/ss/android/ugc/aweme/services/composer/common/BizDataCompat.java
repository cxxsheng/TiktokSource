package com.ss.android.ugc.aweme.services.composer.common;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.services.composer.publish.PoiRateInfo;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.ConversationStickerConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class BizDataCompat extends BizDataSchemaCompat {
    public AICreationModel aiCreationModel;
    public String aiUploadEntrance;
    public Boolean allowRecreate;
    public String autoTestId;
    public Integer awemeType;
    public String callbackBusinessId;
    public CommentVideoConfig commentVideoConfig;
    public Map<PassDataType, ? extends ComposerPassData> composerPassData;
    public ConversationStickerConfig conversationStickerConfig;
    public Boolean disableShootMob;
    public BizData externalBizData;
    public List<String> extraUploadFrames;
    public List<VideoImageExtractBean> extraUploadMedia;
    public Map<Integer, ? extends List<String>> extraUploadText;
    public Boolean fromAutoTest;
    public String groupType;

    @Expose(deserialize = false, serialize = false)
    public transient Intent initialIntent;
    public InspireEffectAlbumModel inspireEffectAlbumModel;
    public boolean isFromSchema;
    public Boolean isImageTemplateSticker;
    public boolean isMultiPixelTemplateFollow;
    public boolean isNewTextMode;
    public Boolean isOwnVideo;
    public Boolean isStory;
    public MainShootBizData mainShootBizData;
    public MicroAppModel microAppModel;
    public Boolean notResetPublishInfo;
    public String plusIconType;
    public PoiRateInfo poiRatingInfo;
    public String previousPage;
    public ReCreateConfig reCreateCreationConfig;
    public Map<Integer, String> relatedReviewContents;
    public List<ScanResultCrop> scanCrops;
    public ShareContext shareContext;
    public String shareFrom;
    public String shootPreviousPage;
    public int socialExpress;
    public HashMap<String, String> starAtlasConfig;
    public Integer storySourceType;
    public HashMap<String, String> taskPlatformConfig;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<BizDataCompat> CREATOR = new Creator();
    public String musicSelectedFrom = new String();
    public String scanId = new String();
    public String scanTosId = new String();
    public int requestCode = -1;

    public static final class Companion {
    }

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<BizDataCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BizDataCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BizDataCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BizDataCompat[] newArray(int i) {
            return new BizDataCompat[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat, com.ss.ugc.aweme.creation.BizData, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final AICreationModel getAiCreationModel() {
        return this.aiCreationModel;
    }

    public final String getAiUploadEntrance() {
        return this.aiUploadEntrance;
    }

    public final Boolean getAllowRecreate() {
        return this.allowRecreate;
    }

    public final String getAutoTestId() {
        return this.autoTestId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final String getCallbackBusinessId() {
        return this.callbackBusinessId;
    }

    public final CommentVideoConfig getCommentVideoConfig() {
        return this.commentVideoConfig;
    }

    public final Map<PassDataType, ComposerPassData> getComposerPassData() {
        return this.composerPassData;
    }

    public final ConversationStickerConfig getConversationStickerConfig() {
        return this.conversationStickerConfig;
    }

    public final Boolean getDisableShootMob() {
        return this.disableShootMob;
    }

    public final BizData getExternalBizData() {
        return this.externalBizData;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final List<VideoImageExtractBean> getExtraUploadMedia() {
        return this.extraUploadMedia;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final Boolean getFromAutoTest() {
        return this.fromAutoTest;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final Intent getInitialIntent() {
        return this.initialIntent;
    }

    public final InspireEffectAlbumModel getInspireEffectAlbumModel() {
        return this.inspireEffectAlbumModel;
    }

    public final MainShootBizData getMainShootBizData() {
        return this.mainShootBizData;
    }

    public final MicroAppModel getMicroAppModel() {
        return this.microAppModel;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final Boolean getNotResetPublishInfo() {
        return this.notResetPublishInfo;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final PoiRateInfo getPoiRatingInfo() {
        return this.poiRatingInfo;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final ReCreateConfig getReCreateCreationConfig() {
        return this.reCreateCreationConfig;
    }

    public final Map<Integer, String> getRelatedReviewContents() {
        return this.relatedReviewContents;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final List<ScanResultCrop> getScanCrops() {
        return this.scanCrops;
    }

    public final String getScanId() {
        return this.scanId;
    }

    public final String getScanTosId() {
        return this.scanTosId;
    }

    public final ShareContext getShareContext() {
        return this.shareContext;
    }

    public final String getShareFrom() {
        return this.shareFrom;
    }

    public final String getShootPreviousPage() {
        return this.shootPreviousPage;
    }

    public final int getSocialExpress() {
        return this.socialExpress;
    }

    public final HashMap<String, String> getStarAtlasConfig() {
        return this.starAtlasConfig;
    }

    public final Integer getStorySourceType() {
        return this.storySourceType;
    }

    public final HashMap<String, String> getTaskPlatformConfig() {
        return this.taskPlatformConfig;
    }

    public final boolean isFromSchema() {
        return this.isFromSchema;
    }

    public final Boolean isImageTemplateSticker() {
        return this.isImageTemplateSticker;
    }

    public final boolean isMultiPixelTemplateFollow() {
        return this.isMultiPixelTemplateFollow;
    }

    public final boolean isNewTextMode() {
        return this.isNewTextMode;
    }

    public final Boolean isOwnVideo() {
        return this.isOwnVideo;
    }

    public final Boolean isStory() {
        return this.isStory;
    }

    public final UnModifyPublishParams parseUnModifyPublishParams() throws JSONException {
        String str;
        UnModifyPublishParams unModifyPublishParams = new UnModifyPublishParams(null, null, null, null);
        if (this.relatedReviewContents != null) {
            JSONArray jSONArray = new JSONArray();
            Map<Integer, String> map = this.relatedReviewContents;
            Intrinsics.checkNotNull(map);
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("biz", ((Number) entry.getKey()).intValue());
                jSONObject.put(MiPushMessage.KEY_CONTENT, entry.getValue());
                jSONArray.put(jSONObject);
            }
            unModifyPublishParams.setRelatedReviewContent(jSONArray.toString());
        }
        unModifyPublishParams.setShareFrom(this.shareFrom);
        unModifyPublishParams.setStorySourceType(this.storySourceType);
        String str2 = getPassThrough().get("vs_extra");
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            String str3 = getPassThrough().get("vs_extra");
            Intrinsics.checkNotNull(str3);
            str = new JSONObject(str3).optString("vs_extra");
            if (str == null) {
                str = new String();
            }
        } else {
            str = new String();
        }
        unModifyPublishParams.setVsExtra(str);
        return unModifyPublishParams;
    }

    public final void setAiCreationModel(AICreationModel aICreationModel) {
        this.aiCreationModel = aICreationModel;
    }

    public final void setAiUploadEntrance(String str) {
        this.aiUploadEntrance = str;
    }

    public final void setAllowRecreate(Boolean bool) {
        this.allowRecreate = bool;
    }

    public final void setAutoTestId(String str) {
        this.autoTestId = str;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setCallbackBusinessId(String str) {
        this.callbackBusinessId = str;
    }

    public final void setCommentVideoConfig(CommentVideoConfig commentVideoConfig) {
        this.commentVideoConfig = commentVideoConfig;
    }

    public final void setComposerPassData(Map<PassDataType, ? extends ComposerPassData> map) {
        this.composerPassData = map;
    }

    public final void setConversationStickerConfig(ConversationStickerConfig conversationStickerConfig) {
        this.conversationStickerConfig = conversationStickerConfig;
    }

    public final void setDisableShootMob(Boolean bool) {
        this.disableShootMob = bool;
    }

    public final void setExternalBizData(BizData bizData) {
        this.externalBizData = bizData;
    }

    public final void setExtraUploadFrames(List<String> list) {
        this.extraUploadFrames = list;
    }

    public final void setExtraUploadMedia(List<VideoImageExtractBean> list) {
        this.extraUploadMedia = list;
    }

    public final void setExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.extraUploadText = map;
    }

    public final void setFromAutoTest(Boolean bool) {
        this.fromAutoTest = bool;
    }

    public final void setFromSchema(boolean z) {
        this.isFromSchema = z;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setImageTemplateSticker(Boolean bool) {
        this.isImageTemplateSticker = bool;
    }

    public final void setInitialIntent(Intent intent) {
        this.initialIntent = intent;
    }

    public final void setInspireEffectAlbumModel(InspireEffectAlbumModel inspireEffectAlbumModel) {
        this.inspireEffectAlbumModel = inspireEffectAlbumModel;
    }

    public final void setMainShootBizData(MainShootBizData mainShootBizData) {
        this.mainShootBizData = mainShootBizData;
    }

    public final void setMicroAppModel(MicroAppModel microAppModel) {
        this.microAppModel = microAppModel;
    }

    public final void setMultiPixelTemplateFollow(boolean z) {
        this.isMultiPixelTemplateFollow = z;
    }

    public final void setNewTextMode(boolean z) {
        this.isNewTextMode = z;
    }

    public final void setNotResetPublishInfo(Boolean bool) {
        this.notResetPublishInfo = bool;
    }

    public final void setOwnVideo(Boolean bool) {
        this.isOwnVideo = bool;
    }

    public final void setPlusIconType(String str) {
        this.plusIconType = str;
    }

    public final void setPoiRatingInfo(PoiRateInfo poiRateInfo) {
        this.poiRatingInfo = poiRateInfo;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setReCreateCreationConfig(ReCreateConfig reCreateConfig) {
        this.reCreateCreationConfig = reCreateConfig;
    }

    public final void setRelatedReviewContents(Map<Integer, String> map) {
        this.relatedReviewContents = map;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public final void setScanCrops(List<ScanResultCrop> list) {
        this.scanCrops = list;
    }

    public final void setShareContext(ShareContext shareContext) {
        this.shareContext = shareContext;
    }

    public final void setShareFrom(String str) {
        this.shareFrom = str;
    }

    public final void setShootPreviousPage(String str) {
        this.shootPreviousPage = str;
    }

    public final void setSocialExpress(int i) {
        this.socialExpress = i;
    }

    public final void setStarAtlasConfig(HashMap<String, String> map) {
        this.starAtlasConfig = map;
    }

    public final void setStory(Boolean bool) {
        this.isStory = bool;
    }

    public final void setStorySourceType(Integer num) {
        this.storySourceType = num;
    }

    public final void setTaskPlatformConfig(HashMap<String, String> map) {
        this.taskPlatformConfig = map;
    }

    public final void setMusicSelectedFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicSelectedFrom = str;
    }

    public final void setScanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scanId = str;
    }

    public final void setScanTosId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scanTosId = str;
    }

    public final SocialData parseSocialData(String str) {
        SocialData socialData = new SocialData(null, null, 0, null, null, null, null, null);
        socialData.setExtraSocialExpressType(this.socialExpress);
        socialData.setGroupType(this.groupType);
        if (str != null) {
            socialData.setDeliveredMusicId(str);
        }
        return socialData;
    }
}
