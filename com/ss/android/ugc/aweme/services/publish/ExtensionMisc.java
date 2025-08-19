package com.ss.android.ugc.aweme.services.publish;

import X.C16YZ;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ExtensionMisc {
    public final String activityExtraJson;
    public final AnchorChecker anchorChecker;
    public final String awemeId;
    public final int awemeType;
    public final String candidateLog;
    public final Map<PassDataType, ComposerPassData> composerPassData;
    public final String contentType;
    public final DefaultSelectStickerPoi defaultSelectStickerPoi;
    public final ExtensionDataRepo extensionDataRepo;
    public final boolean forceHideSpeedRecommendPoiContainer;
    public final Boolean fromDraft;
    public final boolean fromLivePublish;
    public final boolean fromPublishContainerPage;
    public final boolean fromReedit;
    public final boolean hasEditPageWikiAnchor;
    public final boolean hasLiveSticker;
    public final int isMultiContent;
    public final boolean isShootHome;
    public final int liveRecordPublishChannel;
    public final OpenPlatformMicroAppExtraInfo microAppExtraInfo;
    public final MobParam mobParam;
    public final IExtensionEditModelDelegate modelDelegate;
    public final String musicId;
    public final POIModel poiModel;
    public final PublishComposerBizData publishComposerBizData;
    public final IPublishService.IPublishDataContainer publishDataContainer;
    public final C16YZ publishExtensionDataContainer;
    public final String tabName;
    public final MicroAppModel transMicroAppInfo;
    public final Integer type;

    public final ExtensionMisc copy(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer, Map<PassDataType, ? extends ComposerPassData> map, AnchorChecker anchorChecker, boolean z7, String str3) {
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return new ExtensionMisc(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, iPublishDataContainer, map, anchorChecker, z7, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtensionMisc)) {
            return false;
        }
        ExtensionMisc extensionMisc = (ExtensionMisc) obj;
        return Intrinsics.areEqual(this.candidateLog, extensionMisc.candidateLog) && Intrinsics.areEqual(this.defaultSelectStickerPoi, extensionMisc.defaultSelectStickerPoi) && Intrinsics.areEqual(this.poiModel, extensionMisc.poiModel) && Intrinsics.areEqual(this.transMicroAppInfo, extensionMisc.transMicroAppInfo) && Intrinsics.areEqual(this.publishExtensionDataContainer, extensionMisc.publishExtensionDataContainer) && Intrinsics.areEqual(this.extensionDataRepo, extensionMisc.extensionDataRepo) && Intrinsics.areEqual(this.mobParam, extensionMisc.mobParam) && this.hasEditPageWikiAnchor == extensionMisc.hasEditPageWikiAnchor && Intrinsics.areEqual(this.type, extensionMisc.type) && Intrinsics.areEqual(this.fromDraft, extensionMisc.fromDraft) && this.isShootHome == extensionMisc.isShootHome && this.liveRecordPublishChannel == extensionMisc.liveRecordPublishChannel && Intrinsics.areEqual(this.activityExtraJson, extensionMisc.activityExtraJson) && this.forceHideSpeedRecommendPoiContainer == extensionMisc.forceHideSpeedRecommendPoiContainer && Intrinsics.areEqual(this.tabName, extensionMisc.tabName) && Intrinsics.areEqual(this.contentType, extensionMisc.contentType) && this.isMultiContent == extensionMisc.isMultiContent && Intrinsics.areEqual(this.modelDelegate, extensionMisc.modelDelegate) && this.awemeType == extensionMisc.awemeType && this.fromLivePublish == extensionMisc.fromLivePublish && this.fromPublishContainerPage == extensionMisc.fromPublishContainerPage && Intrinsics.areEqual(this.awemeId, extensionMisc.awemeId) && Intrinsics.areEqual(this.microAppExtraInfo, extensionMisc.microAppExtraInfo) && this.hasLiveSticker == extensionMisc.hasLiveSticker && Intrinsics.areEqual(this.publishComposerBizData, extensionMisc.publishComposerBizData) && Intrinsics.areEqual(this.publishDataContainer, extensionMisc.publishDataContainer) && Intrinsics.areEqual(this.composerPassData, extensionMisc.composerPassData) && Intrinsics.areEqual(this.anchorChecker, extensionMisc.anchorChecker) && this.fromReedit == extensionMisc.fromReedit && Intrinsics.areEqual(this.musicId, extensionMisc.musicId);
    }

    public int hashCode() {
        String str = this.candidateLog;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DefaultSelectStickerPoi defaultSelectStickerPoi = this.defaultSelectStickerPoi;
        int iHashCode2 = (iHashCode + (defaultSelectStickerPoi == null ? 0 : defaultSelectStickerPoi.hashCode())) * 31;
        POIModel pOIModel = this.poiModel;
        int iHashCode3 = (iHashCode2 + (pOIModel == null ? 0 : pOIModel.hashCode())) * 31;
        MicroAppModel microAppModel = this.transMicroAppInfo;
        int iHashCode4 = (iHashCode3 + (microAppModel == null ? 0 : microAppModel.hashCode())) * 31;
        C16YZ c16yz = this.publishExtensionDataContainer;
        int iHashCode5 = (((((((iHashCode4 + (c16yz == null ? 0 : c16yz.hashCode())) * 31) + this.extensionDataRepo.hashCode()) * 31) + this.mobParam.hashCode()) * 31) + (this.hasEditPageWikiAnchor ? 1231 : 1237)) * 31;
        Integer num = this.type;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.fromDraft;
        int iHashCode7 = (((((iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.isShootHome ? 1231 : 1237)) * 31) + this.liveRecordPublishChannel) * 31;
        String str2 = this.activityExtraJson;
        int iHashCode8 = (((((((((iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.forceHideSpeedRecommendPoiContainer ? 1231 : 1237)) * 31) + this.tabName.hashCode()) * 31) + this.contentType.hashCode()) * 31) + this.isMultiContent) * 31;
        IExtensionEditModelDelegate iExtensionEditModelDelegate = this.modelDelegate;
        int iHashCode9 = (((((((((iHashCode8 + (iExtensionEditModelDelegate == null ? 0 : iExtensionEditModelDelegate.hashCode())) * 31) + this.awemeType) * 31) + (this.fromLivePublish ? 1231 : 1237)) * 31) + (this.fromPublishContainerPage ? 1231 : 1237)) * 31) + this.awemeId.hashCode()) * 31;
        OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = this.microAppExtraInfo;
        int iHashCode10 = (((iHashCode9 + (openPlatformMicroAppExtraInfo == null ? 0 : openPlatformMicroAppExtraInfo.hashCode())) * 31) + (this.hasLiveSticker ? 1231 : 1237)) * 31;
        PublishComposerBizData publishComposerBizData = this.publishComposerBizData;
        int iHashCode11 = (iHashCode10 + (publishComposerBizData == null ? 0 : publishComposerBizData.hashCode())) * 31;
        IPublishService.IPublishDataContainer iPublishDataContainer = this.publishDataContainer;
        int iHashCode12 = (iHashCode11 + (iPublishDataContainer == null ? 0 : iPublishDataContainer.hashCode())) * 31;
        Map<PassDataType, ComposerPassData> map = this.composerPassData;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        AnchorChecker anchorChecker = this.anchorChecker;
        int iHashCode14 = (((iHashCode13 + (anchorChecker == null ? 0 : anchorChecker.hashCode())) * 31) + (this.fromReedit ? 1231 : 1237)) * 31;
        String str3 = this.musicId;
        return iHashCode14 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ExtensionMisc(candidateLog=" + this.candidateLog + ", defaultSelectStickerPoi=" + this.defaultSelectStickerPoi + ", poiModel=" + this.poiModel + ", transMicroAppInfo=" + this.transMicroAppInfo + ", publishExtensionDataContainer=" + this.publishExtensionDataContainer + ", extensionDataRepo=" + this.extensionDataRepo + ", mobParam=" + this.mobParam + ", hasEditPageWikiAnchor=" + this.hasEditPageWikiAnchor + ", type=" + this.type + ", fromDraft=" + this.fromDraft + ", isShootHome=" + this.isShootHome + ", liveRecordPublishChannel=" + this.liveRecordPublishChannel + ", activityExtraJson=" + this.activityExtraJson + ", forceHideSpeedRecommendPoiContainer=" + this.forceHideSpeedRecommendPoiContainer + ", tabName=" + this.tabName + ", contentType=" + this.contentType + ", isMultiContent=" + this.isMultiContent + ", modelDelegate=" + this.modelDelegate + ", awemeType=" + this.awemeType + ", fromLivePublish=" + this.fromLivePublish + ", fromPublishContainerPage=" + this.fromPublishContainerPage + ", awemeId=" + this.awemeId + ", microAppExtraInfo=" + this.microAppExtraInfo + ", hasLiveSticker=" + this.hasLiveSticker + ", publishComposerBizData=" + this.publishComposerBizData + ", publishDataContainer=" + this.publishDataContainer + ", composerPassData=" + this.composerPassData + ", anchorChecker=" + this.anchorChecker + ", fromReedit=" + this.fromReedit + ", musicId=" + this.musicId + ')';
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final AnchorChecker getAnchorChecker() {
        return this.anchorChecker;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final String getCandidateLog() {
        return this.candidateLog;
    }

    public final Map<PassDataType, ComposerPassData> getComposerPassData() {
        return this.composerPassData;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final DefaultSelectStickerPoi getDefaultSelectStickerPoi() {
        return this.defaultSelectStickerPoi;
    }

    public final ExtensionDataRepo getExtensionDataRepo() {
        return this.extensionDataRepo;
    }

    public final boolean getForceHideSpeedRecommendPoiContainer() {
        return this.forceHideSpeedRecommendPoiContainer;
    }

    public final Boolean getFromDraft() {
        return this.fromDraft;
    }

    public final boolean getFromLivePublish() {
        return this.fromLivePublish;
    }

    public final boolean getFromPublishContainerPage() {
        return this.fromPublishContainerPage;
    }

    public final boolean getFromReedit() {
        return this.fromReedit;
    }

    public final boolean getHasEditPageWikiAnchor() {
        return this.hasEditPageWikiAnchor;
    }

    public final boolean getHasLiveSticker() {
        return this.hasLiveSticker;
    }

    public final int getLiveRecordPublishChannel() {
        return this.liveRecordPublishChannel;
    }

    public final OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo() {
        return this.microAppExtraInfo;
    }

    public final MobParam getMobParam() {
        return this.mobParam;
    }

    public final IExtensionEditModelDelegate getModelDelegate() {
        return this.modelDelegate;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final POIModel getPoiModel() {
        return this.poiModel;
    }

    public final PublishComposerBizData getPublishComposerBizData() {
        return this.publishComposerBizData;
    }

    public final IPublishService.IPublishDataContainer getPublishDataContainer() {
        return this.publishDataContainer;
    }

    public final C16YZ getPublishExtensionDataContainer() {
        return this.publishExtensionDataContainer;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final MicroAppModel getTransMicroAppInfo() {
        return this.transMicroAppInfo;
    }

    public final Integer getType() {
        return this.type;
    }

    public final int isMultiContent() {
        return this.isMultiContent;
    }

    public final boolean isShootHome() {
        return this.isShootHome;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, iPublishDataContainer, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer, Map<PassDataType, ? extends ComposerPassData> map) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, iPublishDataContainer, map, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer, Map<PassDataType, ? extends ComposerPassData> map, AnchorChecker anchorChecker, boolean z7) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, iPublishDataContainer, map, anchorChecker, z7, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer, Map<PassDataType, ? extends ComposerPassData> map, AnchorChecker anchorChecker, boolean z7, String str3) {
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.candidateLog = str;
        this.defaultSelectStickerPoi = defaultSelectStickerPoi;
        this.poiModel = pOIModel;
        this.transMicroAppInfo = microAppModel;
        this.publishExtensionDataContainer = c16yz;
        this.extensionDataRepo = extensionDataRepo;
        this.mobParam = mobParam;
        this.hasEditPageWikiAnchor = z;
        this.type = num;
        this.fromDraft = bool;
        this.isShootHome = z2;
        this.liveRecordPublishChannel = i;
        this.activityExtraJson = str2;
        this.forceHideSpeedRecommendPoiContainer = z3;
        this.tabName = tabName;
        this.contentType = contentType;
        this.isMultiContent = i2;
        this.modelDelegate = iExtensionEditModelDelegate;
        this.awemeType = i3;
        this.fromLivePublish = z4;
        this.fromPublishContainerPage = z5;
        this.awemeId = awemeId;
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
        this.hasLiveSticker = z6;
        this.publishComposerBizData = publishComposerBizData;
        this.publishDataContainer = iPublishDataContainer;
        this.composerPassData = map;
        this.anchorChecker = anchorChecker;
        this.fromReedit = z7;
        this.musicId = str3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, false, 0, Boolean.FALSE, false, 0, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, 0, Boolean.FALSE, false, 0, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, Boolean.FALSE, false, 0, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, false, 0, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, 0, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, null, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, false, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, "", "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, "", 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, 0, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, null, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, -1, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, false, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, false, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, "", null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, null, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, false, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtensionMisc(String str, DefaultSelectStickerPoi defaultSelectStickerPoi, POIModel pOIModel, MicroAppModel microAppModel, C16YZ c16yz, ExtensionDataRepo extensionDataRepo, MobParam mobParam, boolean z, Integer num, Boolean bool, boolean z2, int i, String str2, boolean z3, String tabName, String contentType, int i2, IExtensionEditModelDelegate iExtensionEditModelDelegate, int i3, boolean z4, boolean z5, String awemeId, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo, boolean z6, PublishComposerBizData publishComposerBizData, IPublishService.IPublishDataContainer iPublishDataContainer, Map<PassDataType, ? extends ComposerPassData> map, AnchorChecker anchorChecker) {
        this(str, defaultSelectStickerPoi, pOIModel, microAppModel, c16yz, extensionDataRepo, mobParam, z, num, bool, z2, i, str2, z3, tabName, contentType, i2, iExtensionEditModelDelegate, i3, z4, z5, awemeId, openPlatformMicroAppExtraInfo, z6, publishComposerBizData, iPublishDataContainer, map, anchorChecker, false, null);
        Intrinsics.checkNotNullParameter(extensionDataRepo, "extensionDataRepo");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }
}
