package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C739410Ssi;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPassThroughData implements Serializable {
    public final String cameraIds;
    public final ArrayList<String> cameraLensInfo;
    public final String cameraType;
    public final String ccVid;
    public Map<String, ? extends Map<String, String>> composerMob;
    public Map<PassDataType, ? extends ComposerPassData> composerPassData;
    public final String eyesLabels;
    public final Integer friendLabel;
    public final InfiniPassThroughDataForMob infiniPassThroughDataForMob;
    public final boolean isFromOtherPlatform;
    public Boolean isMuted;
    public final Integer mCameraPosition;
    public final CreationParamsConfig mCreationParamsConfig;
    public final String mSmoothSkinLabels;
    public final ArrayList<String> mStickerMentions;
    public boolean pixelMultiTemplateAnchorFollow;
    public String plusIconType;
    public final PoiIndirect poiIndirect;
    public final String recordFilterEnterMethod;
    public boolean reeditFromDraft;
    public Boolean remoteVideoCanSkipUpload;
    public final ReplaceMusicModel replaceMusicModel;
    public int requestCode;
    public final String reshapeLabels;
    public final int socialMediaHeight;
    public final int socialMediaWidth;
    public UnModifyPublishParams unModifyPublishParams;
    public AVUploadMiscInfoStruct uploadMiscInfoStruct;
    public String videoRemoteVid;
    public Long videoTagId;
    public String videoTagName;

    @Deprecated(message = "use CreationData.ShootModel.draftShootModel.cameraIds")
    public static /* synthetic */ void getCameraIds$annotations() {
    }

    @Deprecated(message = "use CreationData.ShootModel.draftShootModel.cameraLensInfo")
    public static /* synthetic */ void getCameraLensInfo$annotations() {
    }

    @Deprecated(message = "use CreationData.ShootModel.draftShootModel.lastCameraPosition")
    public static /* synthetic */ void getMCameraPosition$annotations() {
    }

    @Deprecated(message = "已经不用了")
    public static /* synthetic */ void getPoiIndirect$annotations() {
    }

    public final InfiniPassThroughData copy(String str, String str2, ArrayList<String> arrayList, String str3, AVUploadMiscInfoStruct aVUploadMiscInfoStruct, String str4, String str5, Integer num, CreationParamsConfig creationParamsConfig, ArrayList<String> arrayList2, PoiIndirect poiIndirect, int i, int i2, String plusIconType, ReplaceMusicModel replaceMusicModel, UnModifyPublishParams unModifyPublishParams, boolean z, int i3, InfiniPassThroughDataForMob infiniPassThroughDataForMob, String str6, String str7, Boolean bool, Integer num2, Map<String, ? extends Map<String, String>> map, Map<PassDataType, ? extends ComposerPassData> map2, boolean z2, boolean z3, Long l, String str8, String str9, Boolean bool2) {
        Intrinsics.checkNotNullParameter(plusIconType, "plusIconType");
        return new InfiniPassThroughData(str, str2, arrayList, str3, aVUploadMiscInfoStruct, str4, str5, num, creationParamsConfig, arrayList2, poiIndirect, i, i2, plusIconType, replaceMusicModel, unModifyPublishParams, z, i3, infiniPassThroughDataForMob, str6, str7, bool, num2, map, map2, z2, z3, l, str8, str9, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPassThroughData)) {
            return false;
        }
        InfiniPassThroughData infiniPassThroughData = (InfiniPassThroughData) obj;
        return Intrinsics.areEqual(this.ccVid, infiniPassThroughData.ccVid) && Intrinsics.areEqual(this.reshapeLabels, infiniPassThroughData.reshapeLabels) && Intrinsics.areEqual(this.cameraLensInfo, infiniPassThroughData.cameraLensInfo) && Intrinsics.areEqual(this.eyesLabels, infiniPassThroughData.eyesLabels) && Intrinsics.areEqual(this.uploadMiscInfoStruct, infiniPassThroughData.uploadMiscInfoStruct) && Intrinsics.areEqual(this.mSmoothSkinLabels, infiniPassThroughData.mSmoothSkinLabels) && Intrinsics.areEqual(this.cameraIds, infiniPassThroughData.cameraIds) && Intrinsics.areEqual(this.mCameraPosition, infiniPassThroughData.mCameraPosition) && Intrinsics.areEqual(this.mCreationParamsConfig, infiniPassThroughData.mCreationParamsConfig) && Intrinsics.areEqual(this.mStickerMentions, infiniPassThroughData.mStickerMentions) && Intrinsics.areEqual(this.poiIndirect, infiniPassThroughData.poiIndirect) && this.socialMediaWidth == infiniPassThroughData.socialMediaWidth && this.socialMediaHeight == infiniPassThroughData.socialMediaHeight && Intrinsics.areEqual(this.plusIconType, infiniPassThroughData.plusIconType) && Intrinsics.areEqual(this.replaceMusicModel, infiniPassThroughData.replaceMusicModel) && Intrinsics.areEqual(this.unModifyPublishParams, infiniPassThroughData.unModifyPublishParams) && this.isFromOtherPlatform == infiniPassThroughData.isFromOtherPlatform && this.requestCode == infiniPassThroughData.requestCode && Intrinsics.areEqual(this.infiniPassThroughDataForMob, infiniPassThroughData.infiniPassThroughDataForMob) && Intrinsics.areEqual(this.cameraType, infiniPassThroughData.cameraType) && Intrinsics.areEqual(this.recordFilterEnterMethod, infiniPassThroughData.recordFilterEnterMethod) && Intrinsics.areEqual(this.isMuted, infiniPassThroughData.isMuted) && Intrinsics.areEqual(this.friendLabel, infiniPassThroughData.friendLabel) && Intrinsics.areEqual(this.composerMob, infiniPassThroughData.composerMob) && Intrinsics.areEqual(this.composerPassData, infiniPassThroughData.composerPassData) && this.reeditFromDraft == infiniPassThroughData.reeditFromDraft && this.pixelMultiTemplateAnchorFollow == infiniPassThroughData.pixelMultiTemplateAnchorFollow && Intrinsics.areEqual(this.videoTagId, infiniPassThroughData.videoTagId) && Intrinsics.areEqual(this.videoTagName, infiniPassThroughData.videoTagName) && Intrinsics.areEqual(this.videoRemoteVid, infiniPassThroughData.videoRemoteVid) && Intrinsics.areEqual(this.remoteVideoCanSkipUpload, infiniPassThroughData.remoteVideoCanSkipUpload);
    }

    public int hashCode() {
        String str = this.ccVid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reshapeLabels;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<String> arrayList = this.cameraLensInfo;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str3 = this.eyesLabels;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = this.uploadMiscInfoStruct;
        int iHashCode5 = (iHashCode4 + (aVUploadMiscInfoStruct == null ? 0 : aVUploadMiscInfoStruct.hashCode())) * 31;
        String str4 = this.mSmoothSkinLabels;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cameraIds;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.mCameraPosition;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        CreationParamsConfig creationParamsConfig = this.mCreationParamsConfig;
        int iHashCode9 = (iHashCode8 + (creationParamsConfig == null ? 0 : creationParamsConfig.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.mStickerMentions;
        int iHashCode10 = (iHashCode9 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        PoiIndirect poiIndirect = this.poiIndirect;
        int iHashCode11 = (((((((iHashCode10 + (poiIndirect == null ? 0 : poiIndirect.hashCode())) * 31) + this.socialMediaWidth) * 31) + this.socialMediaHeight) * 31) + this.plusIconType.hashCode()) * 31;
        ReplaceMusicModel replaceMusicModel = this.replaceMusicModel;
        int iHashCode12 = (iHashCode11 + (replaceMusicModel == null ? 0 : replaceMusicModel.hashCode())) * 31;
        UnModifyPublishParams unModifyPublishParams = this.unModifyPublishParams;
        int iHashCode13 = (((((iHashCode12 + (unModifyPublishParams == null ? 0 : unModifyPublishParams.hashCode())) * 31) + (this.isFromOtherPlatform ? 1231 : 1237)) * 31) + this.requestCode) * 31;
        InfiniPassThroughDataForMob infiniPassThroughDataForMob = this.infiniPassThroughDataForMob;
        int iHashCode14 = (iHashCode13 + (infiniPassThroughDataForMob == null ? 0 : infiniPassThroughDataForMob.hashCode())) * 31;
        String str6 = this.cameraType;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.recordFilterEnterMethod;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isMuted;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.friendLabel;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, ? extends Map<String, String>> map = this.composerMob;
        int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
        Map<PassDataType, ? extends ComposerPassData> map2 = this.composerPassData;
        int iHashCode20 = (((((iHashCode19 + (map2 == null ? 0 : map2.hashCode())) * 31) + (this.reeditFromDraft ? 1231 : 1237)) * 31) + (this.pixelMultiTemplateAnchorFollow ? 1231 : 1237)) * 31;
        Long l = this.videoTagId;
        int iHashCode21 = (iHashCode20 + (l == null ? 0 : l.hashCode())) * 31;
        String str8 = this.videoTagName;
        int iHashCode22 = (iHashCode21 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.videoRemoteVid;
        int iHashCode23 = (iHashCode22 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool2 = this.remoteVideoCanSkipUpload;
        return iHashCode23 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "InfiniPassThroughData(ccVid=" + this.ccVid + ", reshapeLabels=" + this.reshapeLabels + ", cameraLensInfo=" + this.cameraLensInfo + ", eyesLabels=" + this.eyesLabels + ", uploadMiscInfoStruct=" + this.uploadMiscInfoStruct + ", mSmoothSkinLabels=" + this.mSmoothSkinLabels + ", cameraIds=" + this.cameraIds + ", mCameraPosition=" + this.mCameraPosition + ", mCreationParamsConfig=" + this.mCreationParamsConfig + ", mStickerMentions=" + this.mStickerMentions + ", poiIndirect=" + this.poiIndirect + ", socialMediaWidth=" + this.socialMediaWidth + ", socialMediaHeight=" + this.socialMediaHeight + ", plusIconType=" + this.plusIconType + ", replaceMusicModel=" + this.replaceMusicModel + ", unModifyPublishParams=" + this.unModifyPublishParams + ", isFromOtherPlatform=" + this.isFromOtherPlatform + ", requestCode=" + this.requestCode + ", infiniPassThroughDataForMob=" + this.infiniPassThroughDataForMob + ", cameraType=" + this.cameraType + ", recordFilterEnterMethod=" + this.recordFilterEnterMethod + ", isMuted=" + this.isMuted + ", friendLabel=" + this.friendLabel + ", composerMob=" + this.composerMob + ", composerPassData=" + this.composerPassData + ", reeditFromDraft=" + this.reeditFromDraft + ", pixelMultiTemplateAnchorFollow=" + this.pixelMultiTemplateAnchorFollow + ", videoTagId=" + this.videoTagId + ", videoTagName=" + this.videoTagName + ", videoRemoteVid=" + this.videoRemoteVid + ", remoteVideoCanSkipUpload=" + this.remoteVideoCanSkipUpload + ')';
    }

    public final String getCameraIds() {
        return this.cameraIds;
    }

    public final ArrayList<String> getCameraLensInfo() {
        return this.cameraLensInfo;
    }

    public final String getCameraType() {
        return this.cameraType;
    }

    public final String getCcVid() {
        return this.ccVid;
    }

    public final Map<String, Map<String, String>> getComposerMob() {
        return this.composerMob;
    }

    public final Map<PassDataType, ComposerPassData> getComposerPassData() {
        return this.composerPassData;
    }

    public final String getEyesLabels() {
        return this.eyesLabels;
    }

    public final Integer getFriendLabel() {
        return this.friendLabel;
    }

    public final InfiniPassThroughDataForMob getInfiniPassThroughDataForMob() {
        return this.infiniPassThroughDataForMob;
    }

    public final Integer getMCameraPosition() {
        return this.mCameraPosition;
    }

    public final CreationParamsConfig getMCreationParamsConfig() {
        return this.mCreationParamsConfig;
    }

    public final String getMSmoothSkinLabels() {
        return this.mSmoothSkinLabels;
    }

    public final ArrayList<String> getMStickerMentions() {
        return this.mStickerMentions;
    }

    public final boolean getPixelMultiTemplateAnchorFollow() {
        return this.pixelMultiTemplateAnchorFollow;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final PoiIndirect getPoiIndirect() {
        return this.poiIndirect;
    }

    public final String getRecordFilterEnterMethod() {
        return this.recordFilterEnterMethod;
    }

    public final boolean getReeditFromDraft() {
        return this.reeditFromDraft;
    }

    public final Boolean getRemoteVideoCanSkipUpload() {
        return this.remoteVideoCanSkipUpload;
    }

    public final ReplaceMusicModel getReplaceMusicModel() {
        return this.replaceMusicModel;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final String getReshapeLabels() {
        return this.reshapeLabels;
    }

    public final int getSocialMediaHeight() {
        return this.socialMediaHeight;
    }

    public final int getSocialMediaWidth() {
        return this.socialMediaWidth;
    }

    public final UnModifyPublishParams getUnModifyPublishParams() {
        return this.unModifyPublishParams;
    }

    public final AVUploadMiscInfoStruct getUploadMiscInfoStruct() {
        return this.uploadMiscInfoStruct;
    }

    public final String getVideoRemoteVid() {
        return this.videoRemoteVid;
    }

    public final Long getVideoTagId() {
        return this.videoTagId;
    }

    public final String getVideoTagName() {
        return this.videoTagName;
    }

    public final boolean isFromOtherPlatform() {
        return this.isFromOtherPlatform;
    }

    public final Boolean isMuted() {
        return this.isMuted;
    }

    public final ArrayList<C739410Ssi> getStickerMention() {
        ArrayList<String> arrayList = this.mStickerMentions;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList<C739410Ssi> arrayList2 = new ArrayList<>();
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                C739410Ssi c739410SsiAssembleUser = VideoPublishEditModel.assembleUser(it.next());
                if (c739410SsiAssembleUser != null && !arrayList2.contains(c739410SsiAssembleUser)) {
                    arrayList2.add(c739410SsiAssembleUser);
                }
            }
            return arrayList2;
        }
        return null;
    }

    public InfiniPassThroughData() {
        this(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", null, null, false, -1, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null);
    }

    public final void setComposerMob(Map<String, ? extends Map<String, String>> map) {
        this.composerMob = map;
    }

    public final void setComposerPassData(Map<PassDataType, ? extends ComposerPassData> map) {
        this.composerPassData = map;
    }

    public final void setMuted(Boolean bool) {
        this.isMuted = bool;
    }

    public final void setPixelMultiTemplateAnchorFollow(boolean z) {
        this.pixelMultiTemplateAnchorFollow = z;
    }

    public final void setReeditFromDraft(boolean z) {
        this.reeditFromDraft = z;
    }

    public final void setRemoteVideoCanSkipUpload(Boolean bool) {
        this.remoteVideoCanSkipUpload = bool;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public final void setUnModifyPublishParams(UnModifyPublishParams unModifyPublishParams) {
        this.unModifyPublishParams = unModifyPublishParams;
    }

    public final void setUploadMiscInfoStruct(AVUploadMiscInfoStruct aVUploadMiscInfoStruct) {
        this.uploadMiscInfoStruct = aVUploadMiscInfoStruct;
    }

    public final void setVideoRemoteVid(String str) {
        this.videoRemoteVid = str;
    }

    public final void setVideoTagId(Long l) {
        this.videoTagId = l;
    }

    public final void setVideoTagName(String str) {
        this.videoTagName = str;
    }

    public final void setPlusIconType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.plusIconType = str;
    }

    public InfiniPassThroughData(String str, String str2, ArrayList<String> arrayList, String str3, AVUploadMiscInfoStruct aVUploadMiscInfoStruct, String str4, String str5, Integer num, CreationParamsConfig creationParamsConfig, ArrayList<String> arrayList2, PoiIndirect poiIndirect, int i, int i2, String plusIconType, ReplaceMusicModel replaceMusicModel, UnModifyPublishParams unModifyPublishParams, boolean z, int i3, InfiniPassThroughDataForMob infiniPassThroughDataForMob, String str6, String str7, Boolean bool, Integer num2, Map<String, ? extends Map<String, String>> map, Map<PassDataType, ? extends ComposerPassData> map2, boolean z2, boolean z3, Long l, String str8, String str9, Boolean bool2) {
        Intrinsics.checkNotNullParameter(plusIconType, "plusIconType");
        this.ccVid = str;
        this.reshapeLabels = str2;
        this.cameraLensInfo = arrayList;
        this.eyesLabels = str3;
        this.uploadMiscInfoStruct = aVUploadMiscInfoStruct;
        this.mSmoothSkinLabels = str4;
        this.cameraIds = str5;
        this.mCameraPosition = num;
        this.mCreationParamsConfig = creationParamsConfig;
        this.mStickerMentions = arrayList2;
        this.poiIndirect = poiIndirect;
        this.socialMediaWidth = i;
        this.socialMediaHeight = i2;
        this.plusIconType = plusIconType;
        this.replaceMusicModel = replaceMusicModel;
        this.unModifyPublishParams = unModifyPublishParams;
        this.isFromOtherPlatform = z;
        this.requestCode = i3;
        this.infiniPassThroughDataForMob = infiniPassThroughDataForMob;
        this.cameraType = str6;
        this.recordFilterEnterMethod = str7;
        this.isMuted = bool;
        this.friendLabel = num2;
        this.composerMob = map;
        this.composerPassData = map2;
        this.reeditFromDraft = z2;
        this.pixelMultiTemplateAnchorFollow = z3;
        this.videoTagId = l;
        this.videoTagName = str8;
        this.videoRemoteVid = str9;
        this.remoteVideoCanSkipUpload = bool2;
    }
}
