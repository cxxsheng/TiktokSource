package com.ss.android.ugc.aweme.services.external.ui;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationStickerInfo implements Serializable {
    public final String aiCreationStickerId;
    public final int aigcType;
    public final String effectSupportInputResource;
    public final Map<String, Object> extra;
    public final boolean fetchVidFeatures;
    public final String initialNavigationPage;
    public final Integer inputMaxCount;
    public final Integer inputMinCount;
    public final Boolean isAI;
    public final boolean isAIGCSticker;
    public final String itemId;
    public final String originalStickerId;

    public final AICreationStickerInfo copy(boolean z, String str, String str2, int i, String str3, Integer num, Integer num2, Boolean bool, boolean z2, String str4, String str5, Map<String, ? extends Object> map) {
        return new AICreationStickerInfo(z, str, str2, i, str3, num, num2, bool, z2, str4, str5, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationStickerInfo)) {
            return false;
        }
        AICreationStickerInfo aICreationStickerInfo = (AICreationStickerInfo) obj;
        return this.isAIGCSticker == aICreationStickerInfo.isAIGCSticker && Intrinsics.areEqual(this.aiCreationStickerId, aICreationStickerInfo.aiCreationStickerId) && Intrinsics.areEqual(this.originalStickerId, aICreationStickerInfo.originalStickerId) && this.aigcType == aICreationStickerInfo.aigcType && Intrinsics.areEqual(this.effectSupportInputResource, aICreationStickerInfo.effectSupportInputResource) && Intrinsics.areEqual(this.inputMinCount, aICreationStickerInfo.inputMinCount) && Intrinsics.areEqual(this.inputMaxCount, aICreationStickerInfo.inputMaxCount) && Intrinsics.areEqual(this.isAI, aICreationStickerInfo.isAI) && this.fetchVidFeatures == aICreationStickerInfo.fetchVidFeatures && Intrinsics.areEqual(this.itemId, aICreationStickerInfo.itemId) && Intrinsics.areEqual(this.initialNavigationPage, aICreationStickerInfo.initialNavigationPage) && Intrinsics.areEqual(this.extra, aICreationStickerInfo.extra);
    }

    public int hashCode() {
        int i = (this.isAIGCSticker ? 1231 : 1237) * 31;
        String str = this.aiCreationStickerId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originalStickerId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.aigcType) * 31;
        String str3 = this.effectSupportInputResource;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.inputMinCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.inputMaxCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isAI;
        int iHashCode6 = (((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.fetchVidFeatures ? 1231 : 1237)) * 31;
        String str4 = this.itemId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.initialNavigationPage;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, Object> map = this.extra;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AICreationStickerInfo(isAIGCSticker=" + this.isAIGCSticker + ", aiCreationStickerId=" + this.aiCreationStickerId + ", originalStickerId=" + this.originalStickerId + ", aigcType=" + this.aigcType + ", effectSupportInputResource=" + this.effectSupportInputResource + ", inputMinCount=" + this.inputMinCount + ", inputMaxCount=" + this.inputMaxCount + ", isAI=" + this.isAI + ", fetchVidFeatures=" + this.fetchVidFeatures + ", itemId=" + this.itemId + ", initialNavigationPage=" + this.initialNavigationPage + ", extra=" + this.extra + ')';
    }

    public final String getAiCreationStickerId() {
        return this.aiCreationStickerId;
    }

    public final int getAigcType() {
        return this.aigcType;
    }

    public final String getEffectSupportInputResource() {
        return this.effectSupportInputResource;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final boolean getFetchVidFeatures() {
        return this.fetchVidFeatures;
    }

    public final String getInitialNavigationPage() {
        return this.initialNavigationPage;
    }

    public final Integer getInputMaxCount() {
        return this.inputMaxCount;
    }

    public final Integer getInputMinCount() {
        return this.inputMinCount;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getOriginalStickerId() {
        return this.originalStickerId;
    }

    public final Boolean isAI() {
        return this.isAI;
    }

    public final boolean isAIGCSticker() {
        return this.isAIGCSticker;
    }

    public AICreationStickerInfo() {
        this(false, null, null, -1, null, -1, -1, null, false, null, null, null);
    }

    public AICreationStickerInfo(boolean z, String str, String str2, int i, String str3, Integer num, Integer num2, Boolean bool, boolean z2, String str4, String str5, Map<String, ? extends Object> map) {
        this.isAIGCSticker = z;
        this.aiCreationStickerId = str;
        this.originalStickerId = str2;
        this.aigcType = i;
        this.effectSupportInputResource = str3;
        this.inputMinCount = num;
        this.inputMaxCount = num2;
        this.isAI = bool;
        this.fetchVidFeatures = z2;
        this.itemId = str4;
        this.initialNavigationPage = str5;
        this.extra = map;
    }
}
