package com.ss.android.ugc.aweme.poi.search.utils;

import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSearchDialogParams implements Serializable {
    public final PoiCpsInfo alreadySelectPoiCpsInfo;
    public final String alreadySelectPoiId;
    public final String awemeId;
    public final String candidateLoc;
    public final String creationId;
    public final PoiStruct curPoiForSimpleSteps;
    public final boolean enableGlobalSearch;
    public final String hashtags;
    public final boolean isFromHalfScreenPanel;
    public final boolean isFromLive;
    public final boolean isFromLiveSwitch;
    public final boolean isFromNewLive;
    public final boolean isFromPublishView;
    public final boolean isInRoom;
    public final boolean isShopSearchShown;
    public final boolean isSimpleStepMode;
    public final boolean isTagSearchMode;
    public final String lastSelectPoiId;
    public final Map<String, String> liveMobParams;
    public final String shootWay;
    public final String topIdsByVideo;

    @Deprecated(message = "replace with search response search_range")
    public static /* synthetic */ void getEnableGlobalSearch$annotations() {
    }

    public final PoiSearchDialogParams copy(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String lastSelectPoiId, boolean z4, String str4, String str5, boolean z5, PoiStruct poiStruct, String str6, boolean z6, String str7, PoiCpsInfo poiCpsInfo, boolean z7, boolean z8, Map<String, String> liveMobParams, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(lastSelectPoiId, "lastSelectPoiId");
        Intrinsics.checkNotNullParameter(liveMobParams, "liveMobParams");
        return new PoiSearchDialogParams(str, str2, str3, z, z2, z3, lastSelectPoiId, z4, str4, str5, z5, poiStruct, str6, z6, str7, poiCpsInfo, z7, z8, liveMobParams, z9, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSearchDialogParams)) {
            return false;
        }
        PoiSearchDialogParams poiSearchDialogParams = (PoiSearchDialogParams) obj;
        return Intrinsics.areEqual(this.candidateLoc, poiSearchDialogParams.candidateLoc) && Intrinsics.areEqual(this.topIdsByVideo, poiSearchDialogParams.topIdsByVideo) && Intrinsics.areEqual(this.hashtags, poiSearchDialogParams.hashtags) && this.isFromLive == poiSearchDialogParams.isFromLive && this.isFromNewLive == poiSearchDialogParams.isFromNewLive && this.isFromLiveSwitch == poiSearchDialogParams.isFromLiveSwitch && Intrinsics.areEqual(this.lastSelectPoiId, poiSearchDialogParams.lastSelectPoiId) && this.isInRoom == poiSearchDialogParams.isInRoom && Intrinsics.areEqual(this.awemeId, poiSearchDialogParams.awemeId) && Intrinsics.areEqual(this.creationId, poiSearchDialogParams.creationId) && this.isSimpleStepMode == poiSearchDialogParams.isSimpleStepMode && Intrinsics.areEqual(this.curPoiForSimpleSteps, poiSearchDialogParams.curPoiForSimpleSteps) && Intrinsics.areEqual(this.shootWay, poiSearchDialogParams.shootWay) && this.isShopSearchShown == poiSearchDialogParams.isShopSearchShown && Intrinsics.areEqual(this.alreadySelectPoiId, poiSearchDialogParams.alreadySelectPoiId) && Intrinsics.areEqual(this.alreadySelectPoiCpsInfo, poiSearchDialogParams.alreadySelectPoiCpsInfo) && this.enableGlobalSearch == poiSearchDialogParams.enableGlobalSearch && this.isTagSearchMode == poiSearchDialogParams.isTagSearchMode && Intrinsics.areEqual(this.liveMobParams, poiSearchDialogParams.liveMobParams) && this.isFromPublishView == poiSearchDialogParams.isFromPublishView && this.isFromHalfScreenPanel == poiSearchDialogParams.isFromHalfScreenPanel;
    }

    public int hashCode() {
        String str = this.candidateLoc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.topIdsByVideo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hashtags;
        int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isFromLive ? 1231 : 1237)) * 31) + (this.isFromNewLive ? 1231 : 1237)) * 31) + (this.isFromLiveSwitch ? 1231 : 1237)) * 31) + this.lastSelectPoiId.hashCode()) * 31) + (this.isInRoom ? 1231 : 1237)) * 31;
        String str4 = this.awemeId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.creationId;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isSimpleStepMode ? 1231 : 1237)) * 31;
        PoiStruct poiStruct = this.curPoiForSimpleSteps;
        int iHashCode6 = (iHashCode5 + (poiStruct == null ? 0 : poiStruct.hashCode())) * 31;
        String str6 = this.shootWay;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.isShopSearchShown ? 1231 : 1237)) * 31;
        String str7 = this.alreadySelectPoiId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PoiCpsInfo poiCpsInfo = this.alreadySelectPoiCpsInfo;
        return ((((((((((iHashCode8 + (poiCpsInfo != null ? poiCpsInfo.hashCode() : 0)) * 31) + (this.enableGlobalSearch ? 1231 : 1237)) * 31) + (this.isTagSearchMode ? 1231 : 1237)) * 31) + this.liveMobParams.hashCode()) * 31) + (this.isFromPublishView ? 1231 : 1237)) * 31) + (this.isFromHalfScreenPanel ? 1231 : 1237);
    }

    public String toString() {
        return "PoiSearchDialogParams(candidateLoc=" + this.candidateLoc + ", topIdsByVideo=" + this.topIdsByVideo + ", hashtags=" + this.hashtags + ", isFromLive=" + this.isFromLive + ", isFromNewLive=" + this.isFromNewLive + ", isFromLiveSwitch=" + this.isFromLiveSwitch + ", lastSelectPoiId=" + this.lastSelectPoiId + ", isInRoom=" + this.isInRoom + ", awemeId=" + this.awemeId + ", creationId=" + this.creationId + ", isSimpleStepMode=" + this.isSimpleStepMode + ", curPoiForSimpleSteps=" + this.curPoiForSimpleSteps + ", shootWay=" + this.shootWay + ", isShopSearchShown=" + this.isShopSearchShown + ", alreadySelectPoiId=" + this.alreadySelectPoiId + ", alreadySelectPoiCpsInfo=" + this.alreadySelectPoiCpsInfo + ", enableGlobalSearch=" + this.enableGlobalSearch + ", isTagSearchMode=" + this.isTagSearchMode + ", liveMobParams=" + this.liveMobParams + ", isFromPublishView=" + this.isFromPublishView + ", isFromHalfScreenPanel=" + this.isFromHalfScreenPanel + ')';
    }

    public final PoiCpsInfo getAlreadySelectPoiCpsInfo() {
        return this.alreadySelectPoiCpsInfo;
    }

    public final String getAlreadySelectPoiId() {
        return this.alreadySelectPoiId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCandidateLoc() {
        return this.candidateLoc;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final PoiStruct getCurPoiForSimpleSteps() {
        return this.curPoiForSimpleSteps;
    }

    public final boolean getEnableGlobalSearch() {
        return this.enableGlobalSearch;
    }

    public final String getHashtags() {
        return this.hashtags;
    }

    public final String getLastSelectPoiId() {
        return this.lastSelectPoiId;
    }

    public final Map<String, String> getLiveMobParams() {
        return this.liveMobParams;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getTopIdsByVideo() {
        return this.topIdsByVideo;
    }

    public final boolean isFromHalfScreenPanel() {
        return this.isFromHalfScreenPanel;
    }

    public final boolean isFromLive() {
        return this.isFromLive;
    }

    public final boolean isFromLiveSwitch() {
        return this.isFromLiveSwitch;
    }

    public final boolean isFromNewLive() {
        return this.isFromNewLive;
    }

    public final boolean isFromPublishView() {
        return this.isFromPublishView;
    }

    public final boolean isInRoom() {
        return this.isInRoom;
    }

    public final boolean isShopSearchShown() {
        return this.isShopSearchShown;
    }

    public final boolean isSimpleStepMode() {
        return this.isSimpleStepMode;
    }

    public final boolean isTagSearchMode() {
        return this.isTagSearchMode;
    }

    public PoiSearchDialogParams() {
        this("", "", "", false, false, false, "", false, "", "", false, null, "", false, "", null, false, false, new LinkedHashMap(), false, false);
    }

    public PoiSearchDialogParams(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String lastSelectPoiId, boolean z4, String str4, String str5, boolean z5, PoiStruct poiStruct, String str6, boolean z6, String str7, PoiCpsInfo poiCpsInfo, boolean z7, boolean z8, Map<String, String> liveMobParams, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(lastSelectPoiId, "lastSelectPoiId");
        Intrinsics.checkNotNullParameter(liveMobParams, "liveMobParams");
        this.candidateLoc = str;
        this.topIdsByVideo = str2;
        this.hashtags = str3;
        this.isFromLive = z;
        this.isFromNewLive = z2;
        this.isFromLiveSwitch = z3;
        this.lastSelectPoiId = lastSelectPoiId;
        this.isInRoom = z4;
        this.awemeId = str4;
        this.creationId = str5;
        this.isSimpleStepMode = z5;
        this.curPoiForSimpleSteps = poiStruct;
        this.shootWay = str6;
        this.isShopSearchShown = z6;
        this.alreadySelectPoiId = str7;
        this.alreadySelectPoiCpsInfo = poiCpsInfo;
        this.enableGlobalSearch = z7;
        this.isTagSearchMode = z8;
        this.liveMobParams = liveMobParams;
        this.isFromPublishView = z9;
        this.isFromHalfScreenPanel = z10;
    }
}
