package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.DuetData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InfiniIMShareModel implements ComposerPassData, Serializable {
    public boolean blockAlbumShowVideo;
    public boolean blockEffect;
    public boolean blockSendVideo;
    public Integer cameraFacing;
    public Boolean clickPhotoLongVideo;
    public String conversationName;
    public String customId;
    public String effectSocialData;
    public ImSocialEffectModel imSocialEffectModel;
    public boolean isAigcEffect;
    public boolean isEditPageIMShare;
    public boolean isExchange;
    public boolean isGroupChat;
    public boolean isOnlySeeOne;
    public boolean isOnlyShowCurrentEffect;
    public boolean isSendToMultiUser;
    public int launchType;
    public HashMap<String, Object> multiData;
    public String musicId;
    public volatile Effect preloadEffect;
    public Object publishNoLandingStack;
    public IMRecognizeSenseEntryData recognizeSenseData;
    public ShootTogetherEntryData shootTogetherEntryData;
    public boolean showAiText;
    public boolean showDaily;
    public final IMStartEditPageParam startEditPageParam;
    public String stickerId;
    public String taskId;
    public String toUserId;
    public UrlModel userHeadUrlModel;

    public final InfiniIMShareModel copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, HashMap<String, Object> multiData, String str, String str2, ShootTogetherEntryData shootTogetherEntryData, Effect effect, IMRecognizeSenseEntryData iMRecognizeSenseEntryData, String str3, UrlModel urlModel, String str4, int i, Integer num, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str5, ImSocialEffectModel imSocialEffectModel, String str6, Object obj, String str7, boolean z11, Boolean bool, boolean z12, IMStartEditPageParam iMStartEditPageParam) {
        Intrinsics.checkNotNullParameter(multiData, "multiData");
        return new InfiniIMShareModel(z, z2, z3, z4, z5, multiData, str, str2, shootTogetherEntryData, effect, iMRecognizeSenseEntryData, str3, urlModel, str4, i, num, z6, z7, z8, z9, z10, str5, imSocialEffectModel, str6, obj, str7, z11, bool, z12, iMStartEditPageParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniIMShareModel)) {
            return false;
        }
        InfiniIMShareModel infiniIMShareModel = (InfiniIMShareModel) obj;
        return this.isEditPageIMShare == infiniIMShareModel.isEditPageIMShare && this.isSendToMultiUser == infiniIMShareModel.isSendToMultiUser && this.isOnlySeeOne == infiniIMShareModel.isOnlySeeOne && this.isExchange == infiniIMShareModel.isExchange && this.isGroupChat == infiniIMShareModel.isGroupChat && Intrinsics.areEqual(this.multiData, infiniIMShareModel.multiData) && Intrinsics.areEqual(this.stickerId, infiniIMShareModel.stickerId) && Intrinsics.areEqual(this.effectSocialData, infiniIMShareModel.effectSocialData) && Intrinsics.areEqual(this.shootTogetherEntryData, infiniIMShareModel.shootTogetherEntryData) && Intrinsics.areEqual(this.preloadEffect, infiniIMShareModel.preloadEffect) && Intrinsics.areEqual(this.recognizeSenseData, infiniIMShareModel.recognizeSenseData) && Intrinsics.areEqual(this.conversationName, infiniIMShareModel.conversationName) && Intrinsics.areEqual(this.userHeadUrlModel, infiniIMShareModel.userHeadUrlModel) && Intrinsics.areEqual(this.toUserId, infiniIMShareModel.toUserId) && this.launchType == infiniIMShareModel.launchType && Intrinsics.areEqual(this.cameraFacing, infiniIMShareModel.cameraFacing) && this.blockAlbumShowVideo == infiniIMShareModel.blockAlbumShowVideo && this.blockSendVideo == infiniIMShareModel.blockSendVideo && this.blockEffect == infiniIMShareModel.blockEffect && this.showAiText == infiniIMShareModel.showAiText && this.isAigcEffect == infiniIMShareModel.isAigcEffect && Intrinsics.areEqual(this.taskId, infiniIMShareModel.taskId) && Intrinsics.areEqual(this.imSocialEffectModel, infiniIMShareModel.imSocialEffectModel) && Intrinsics.areEqual(this.musicId, infiniIMShareModel.musicId) && Intrinsics.areEqual(this.publishNoLandingStack, infiniIMShareModel.publishNoLandingStack) && Intrinsics.areEqual(this.customId, infiniIMShareModel.customId) && this.showDaily == infiniIMShareModel.showDaily && Intrinsics.areEqual(this.clickPhotoLongVideo, infiniIMShareModel.clickPhotoLongVideo) && this.isOnlyShowCurrentEffect == infiniIMShareModel.isOnlyShowCurrentEffect && Intrinsics.areEqual(this.startEditPageParam, infiniIMShareModel.startEditPageParam);
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.isEditPageIMShare ? 1231 : 1237) * 31) + (this.isSendToMultiUser ? 1231 : 1237)) * 31) + (this.isOnlySeeOne ? 1231 : 1237)) * 31) + (this.isExchange ? 1231 : 1237)) * 31) + (this.isGroupChat ? 1231 : 1237)) * 31) + this.multiData.hashCode()) * 31;
        String str = this.stickerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effectSocialData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ShootTogetherEntryData shootTogetherEntryData = this.shootTogetherEntryData;
        int iHashCode4 = (((iHashCode3 + (shootTogetherEntryData == null ? 0 : shootTogetherEntryData.hashCode())) * 31) + (this.preloadEffect == null ? 0 : this.preloadEffect.hashCode())) * 31;
        IMRecognizeSenseEntryData iMRecognizeSenseEntryData = this.recognizeSenseData;
        int iHashCode5 = (iHashCode4 + (iMRecognizeSenseEntryData == null ? 0 : iMRecognizeSenseEntryData.hashCode())) * 31;
        String str3 = this.conversationName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.userHeadUrlModel;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.toUserId;
        int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.launchType) * 31;
        Integer num = this.cameraFacing;
        int iHashCode9 = (((((((((((iHashCode8 + (num == null ? 0 : num.hashCode())) * 31) + (this.blockAlbumShowVideo ? 1231 : 1237)) * 31) + (this.blockSendVideo ? 1231 : 1237)) * 31) + (this.blockEffect ? 1231 : 1237)) * 31) + (this.showAiText ? 1231 : 1237)) * 31) + (this.isAigcEffect ? 1231 : 1237)) * 31;
        String str5 = this.taskId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ImSocialEffectModel imSocialEffectModel = this.imSocialEffectModel;
        int iHashCode11 = (iHashCode10 + (imSocialEffectModel == null ? 0 : imSocialEffectModel.hashCode())) * 31;
        String str6 = this.musicId;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.publishNoLandingStack;
        int iHashCode13 = (iHashCode12 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str7 = this.customId;
        int iHashCode14 = (((iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.showDaily ? 1231 : 1237)) * 31;
        Boolean bool = this.clickPhotoLongVideo;
        int iHashCode15 = (((iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.isOnlyShowCurrentEffect ? 1231 : 1237)) * 31;
        IMStartEditPageParam iMStartEditPageParam = this.startEditPageParam;
        return iHashCode15 + (iMStartEditPageParam != null ? iMStartEditPageParam.hashCode() : 0);
    }

    public String toString() {
        return "InfiniIMShareModel(isEditPageIMShare=" + this.isEditPageIMShare + ", isSendToMultiUser=" + this.isSendToMultiUser + ", isOnlySeeOne=" + this.isOnlySeeOne + ", isExchange=" + this.isExchange + ", isGroupChat=" + this.isGroupChat + ", multiData=" + this.multiData + ", stickerId=" + this.stickerId + ", effectSocialData=" + this.effectSocialData + ", shootTogetherEntryData=" + this.shootTogetherEntryData + ", preloadEffect=" + this.preloadEffect + ", recognizeSenseData=" + this.recognizeSenseData + ", conversationName=" + this.conversationName + ", userHeadUrlModel=" + this.userHeadUrlModel + ", toUserId=" + this.toUserId + ", launchType=" + this.launchType + ", cameraFacing=" + this.cameraFacing + ", blockAlbumShowVideo=" + this.blockAlbumShowVideo + ", blockSendVideo=" + this.blockSendVideo + ", blockEffect=" + this.blockEffect + ", showAiText=" + this.showAiText + ", isAigcEffect=" + this.isAigcEffect + ", taskId=" + this.taskId + ", imSocialEffectModel=" + this.imSocialEffectModel + ", musicId=" + this.musicId + ", publishNoLandingStack=" + this.publishNoLandingStack + ", customId=" + this.customId + ", showDaily=" + this.showDaily + ", clickPhotoLongVideo=" + this.clickPhotoLongVideo + ", isOnlyShowCurrentEffect=" + this.isOnlyShowCurrentEffect + ", startEditPageParam=" + this.startEditPageParam + ')';
    }

    public final boolean getBlockAlbumShowVideo() {
        return this.blockAlbumShowVideo;
    }

    public final boolean getBlockEffect() {
        return this.blockEffect;
    }

    public final boolean getBlockSendVideo() {
        return this.blockSendVideo;
    }

    public final Integer getCameraFacing() {
        return this.cameraFacing;
    }

    public final Boolean getClickPhotoLongVideo() {
        return this.clickPhotoLongVideo;
    }

    public final String getConversationName() {
        return this.conversationName;
    }

    public final String getCustomId() {
        return this.customId;
    }

    public final String getEffectSocialData() {
        return this.effectSocialData;
    }

    public final ImSocialEffectModel getImSocialEffectModel() {
        return this.imSocialEffectModel;
    }

    public final int getLaunchType() {
        return this.launchType;
    }

    public final HashMap<String, Object> getMultiData() {
        return this.multiData;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final Effect getPreloadEffect() {
        return this.preloadEffect;
    }

    public final Object getPublishNoLandingStack() {
        return this.publishNoLandingStack;
    }

    public final IMRecognizeSenseEntryData getRecognizeSenseData() {
        return this.recognizeSenseData;
    }

    public final ShootTogetherEntryData getShootTogetherEntryData() {
        return this.shootTogetherEntryData;
    }

    public final boolean getShowAiText() {
        return this.showAiText;
    }

    public final boolean getShowDaily() {
        return this.showDaily;
    }

    public final IMStartEditPageParam getStartEditPageParam() {
        return this.startEditPageParam;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final UrlModel getUserHeadUrlModel() {
        return this.userHeadUrlModel;
    }

    public final boolean isAigcEffect() {
        return this.isAigcEffect;
    }

    public final boolean isEditPageIMShare() {
        return this.isEditPageIMShare;
    }

    public final boolean isExchange() {
        return this.isExchange;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final boolean isOnlySeeOne() {
        return this.isOnlySeeOne;
    }

    public final boolean isOnlyShowCurrentEffect() {
        return this.isOnlyShowCurrentEffect;
    }

    public final boolean isOnlyShowCurrentSocialEffect() {
        return this.isOnlyShowCurrentEffect;
    }

    public final boolean isSendToMultiUser() {
        return this.isSendToMultiUser;
    }

    public final boolean isSocialEffect() {
        if (this.imSocialEffectModel != null) {
            return true;
        }
        return false;
    }

    public final boolean isSocialEffectDuetFollow() {
        DuetData curDuetData;
        ImSocialEffectModel imSocialEffectModel = this.imSocialEffectModel;
        if (imSocialEffectModel != null && (curDuetData = imSocialEffectModel.getCurDuetData()) != null) {
            return curDuetData.isFollow();
        }
        return false;
    }

    public final boolean isSocialEffectDuetType() {
        ImSocialEffectModel imSocialEffectModel;
        DuetData curDuetData;
        if (!isSocialEffect() || (imSocialEffectModel = this.imSocialEffectModel) == null || (curDuetData = imSocialEffectModel.getCurDuetData()) == null || !curDuetData.isDuetType()) {
            return false;
        }
        return true;
    }

    public InfiniIMShareModel() {
        this(false, false, false, false, false, new HashMap(), null, null, null, null, null, null, null, null, 0, null, false, false, false, false, false, null, null, null, null, null, false, null, false, null);
    }

    public final String toPrintString() {
        Boolean boolValueOf;
        ImShootBaseData baseData;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("  InfiniIMShareModel(isEditPageIMShare=");
        sb.append(this.isEditPageIMShare);
        sb.append(", isSendToMultiUser=");
        sb.append(this.isSendToMultiUser);
        sb.append(", isOnlySeeOne=");
        sb.append(this.isOnlySeeOne);
        sb.append(", isExchange=");
        sb.append(this.isExchange);
        sb.append(", multiData=");
        sb.append(this.multiData);
        sb.append(",stickerId=");
        sb.append(this.stickerId);
        sb.append(", imFinishActivity=");
        IMStartEditPageParam iMStartEditPageParam = this.startEditPageParam;
        if (iMStartEditPageParam != null && (baseData = iMStartEditPageParam.getBaseData()) != null) {
            boolValueOf = Boolean.valueOf(baseData.getImFinishActivity());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", shootTogetherEntryData=");
        sb.append(this.shootTogetherEntryData);
        sb.append(", conversationName=");
        sb.append(this.conversationName);
        sb.append(", userHeadUrlModel=");
        sb.append(this.userHeadUrlModel);
        sb.append(", toUserId=");
        sb.append(this.toUserId);
        sb.append(", launchType=");
        sb.append(this.launchType);
        sb.append(", cameraFacing=");
        sb.append(this.cameraFacing);
        sb.append(", showAiText=");
        sb.append(this.showAiText);
        sb.append(", isAigcEffect=");
        sb.append(this.isAigcEffect);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", publishNoLandingStack=");
        sb.append(this.publishNoLandingStack);
        sb.append(", customId=");
        sb.append(this.customId);
        sb.append(", showDaily=");
        sb.append(this.showDaily);
        sb.append(')');
        return sb.toString();
    }

    public final void setAigcEffect(boolean z) {
        this.isAigcEffect = z;
    }

    public final void setBlockAlbumShowVideo(boolean z) {
        this.blockAlbumShowVideo = z;
    }

    public final void setBlockEffect(boolean z) {
        this.blockEffect = z;
    }

    public final void setBlockSendVideo(boolean z) {
        this.blockSendVideo = z;
    }

    public final void setCameraFacing(Integer num) {
        this.cameraFacing = num;
    }

    public final void setClickPhotoLongVideo(Boolean bool) {
        this.clickPhotoLongVideo = bool;
    }

    public final void setConversationName(String str) {
        this.conversationName = str;
    }

    public final void setCustomId(String str) {
        this.customId = str;
    }

    public final void setEditPageIMShare(boolean z) {
        this.isEditPageIMShare = z;
    }

    public final void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public final void setExchange(boolean z) {
        this.isExchange = z;
    }

    public final void setGroupChat(boolean z) {
        this.isGroupChat = z;
    }

    public final void setImSocialEffectModel(ImSocialEffectModel imSocialEffectModel) {
        this.imSocialEffectModel = imSocialEffectModel;
    }

    public final void setLaunchType(int i) {
        this.launchType = i;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOnlySeeOne(boolean z) {
        this.isOnlySeeOne = z;
    }

    public final void setOnlyShowCurrentEffect(boolean z) {
        this.isOnlyShowCurrentEffect = z;
    }

    public final void setPreloadEffect(Effect effect) {
        this.preloadEffect = effect;
    }

    public final void setPublishNoLandingStack(Object obj) {
        this.publishNoLandingStack = obj;
    }

    public final void setRecognizeSenseData(IMRecognizeSenseEntryData iMRecognizeSenseEntryData) {
        this.recognizeSenseData = iMRecognizeSenseEntryData;
    }

    public final void setSendToMultiUser(boolean z) {
        this.isSendToMultiUser = z;
    }

    public final void setShootTogetherEntryData(ShootTogetherEntryData shootTogetherEntryData) {
        this.shootTogetherEntryData = shootTogetherEntryData;
    }

    public final void setShowAiText(boolean z) {
        this.showAiText = z;
    }

    public final void setShowDaily(boolean z) {
        this.showDaily = z;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setToUserId(String str) {
        this.toUserId = str;
    }

    public final void setUserHeadUrlModel(UrlModel urlModel) {
        this.userHeadUrlModel = urlModel;
    }

    public final void setMultiData(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiData = map;
    }

    public InfiniIMShareModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, HashMap<String, Object> multiData, String str, String str2, ShootTogetherEntryData shootTogetherEntryData, Effect effect, IMRecognizeSenseEntryData iMRecognizeSenseEntryData, String str3, UrlModel urlModel, String str4, int i, Integer num, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str5, ImSocialEffectModel imSocialEffectModel, String str6, Object obj, String str7, boolean z11, Boolean bool, boolean z12, IMStartEditPageParam iMStartEditPageParam) {
        Intrinsics.checkNotNullParameter(multiData, "multiData");
        this.isEditPageIMShare = z;
        this.isSendToMultiUser = z2;
        this.isOnlySeeOne = z3;
        this.isExchange = z4;
        this.isGroupChat = z5;
        this.multiData = multiData;
        this.stickerId = str;
        this.effectSocialData = str2;
        this.shootTogetherEntryData = shootTogetherEntryData;
        this.preloadEffect = effect;
        this.recognizeSenseData = iMRecognizeSenseEntryData;
        this.conversationName = str3;
        this.userHeadUrlModel = urlModel;
        this.toUserId = str4;
        this.launchType = i;
        this.cameraFacing = num;
        this.blockAlbumShowVideo = z6;
        this.blockSendVideo = z7;
        this.blockEffect = z8;
        this.showAiText = z9;
        this.isAigcEffect = z10;
        this.taskId = str5;
        this.imSocialEffectModel = imSocialEffectModel;
        this.musicId = str6;
        this.publishNoLandingStack = obj;
        this.customId = str7;
        this.showDaily = z11;
        this.clickPhotoLongVideo = bool;
        this.isOnlyShowCurrentEffect = z12;
        this.startEditPageParam = iMStartEditPageParam;
    }
}
