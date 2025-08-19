package com.bytedance.android.livesdk.livecommerce.promotionlist;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePromotionListParams implements Serializable {
    public final String anchorId;
    public final String anchorSecId;
    public final boolean autoApplyCoupon;
    public final String containerRoomId;
    public final String couponId;
    public final String extraEntranceInfo;
    public final boolean isFromLiveRoom;
    public final boolean isPromotionId;
    public final boolean isVsVerticalVideo;
    public final int listApplyCoupon;
    public final String liveListChannel;
    public final String monitorName;
    public final String openMethod;
    public final boolean recommendProductDisplayed;
    public final String roomId;
    public final Map<String, String> schemaEventParams;
    public final String scrollPromotionId;
    public final String shoppingCartTaskItemId;
    public final String shoppingCartTaskMetaID;
    public final int shoppingCartTaskScene;
    public String tabUniqueIndex;

    public final LivePromotionListParams copy(String roomId, String containerRoomId, String anchorId, String anchorSecId, boolean z, int i, String str, String monitorName, String str2, String str3, String str4, boolean z2, String str5, boolean z3, boolean z4, boolean z5, String str6, String str7, String str8, int i2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(containerRoomId, "containerRoomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        return new LivePromotionListParams(roomId, containerRoomId, anchorId, anchorSecId, z, i, str, monitorName, str2, str3, str4, z2, str5, z3, z4, z5, str6, str7, str8, i2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePromotionListParams)) {
            return false;
        }
        LivePromotionListParams livePromotionListParams = (LivePromotionListParams) obj;
        return Intrinsics.areEqual(this.roomId, livePromotionListParams.roomId) && Intrinsics.areEqual(this.containerRoomId, livePromotionListParams.containerRoomId) && Intrinsics.areEqual(this.anchorId, livePromotionListParams.anchorId) && Intrinsics.areEqual(this.anchorSecId, livePromotionListParams.anchorSecId) && this.autoApplyCoupon == livePromotionListParams.autoApplyCoupon && this.listApplyCoupon == livePromotionListParams.listApplyCoupon && Intrinsics.areEqual(this.openMethod, livePromotionListParams.openMethod) && Intrinsics.areEqual(this.monitorName, livePromotionListParams.monitorName) && Intrinsics.areEqual(this.couponId, livePromotionListParams.couponId) && Intrinsics.areEqual(this.liveListChannel, livePromotionListParams.liveListChannel) && Intrinsics.areEqual(this.scrollPromotionId, livePromotionListParams.scrollPromotionId) && this.isPromotionId == livePromotionListParams.isPromotionId && Intrinsics.areEqual(this.extraEntranceInfo, livePromotionListParams.extraEntranceInfo) && this.isFromLiveRoom == livePromotionListParams.isFromLiveRoom && this.isVsVerticalVideo == livePromotionListParams.isVsVerticalVideo && this.recommendProductDisplayed == livePromotionListParams.recommendProductDisplayed && Intrinsics.areEqual(this.tabUniqueIndex, livePromotionListParams.tabUniqueIndex) && Intrinsics.areEqual(this.shoppingCartTaskItemId, livePromotionListParams.shoppingCartTaskItemId) && Intrinsics.areEqual(this.shoppingCartTaskMetaID, livePromotionListParams.shoppingCartTaskMetaID) && this.shoppingCartTaskScene == livePromotionListParams.shoppingCartTaskScene && Intrinsics.areEqual(this.schemaEventParams, livePromotionListParams.schemaEventParams);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.roomId.hashCode() * 31) + this.containerRoomId.hashCode()) * 31) + this.anchorId.hashCode()) * 31) + this.anchorSecId.hashCode()) * 31) + (this.autoApplyCoupon ? 1231 : 1237)) * 31) + this.listApplyCoupon) * 31;
        String str = this.openMethod;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.monitorName.hashCode()) * 31;
        String str2 = this.couponId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.liveListChannel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scrollPromotionId;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isPromotionId ? 1231 : 1237)) * 31;
        String str5 = this.extraEntranceInfo;
        int iHashCode6 = (((((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isFromLiveRoom ? 1231 : 1237)) * 31) + (this.isVsVerticalVideo ? 1231 : 1237)) * 31) + (this.recommendProductDisplayed ? 1231 : 1237)) * 31;
        String str6 = this.tabUniqueIndex;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shoppingCartTaskItemId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.shoppingCartTaskMetaID;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.shoppingCartTaskScene) * 31;
        Map<String, String> map = this.schemaEventParams;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "LivePromotionListParams(roomId=" + this.roomId + ", containerRoomId=" + this.containerRoomId + ", anchorId=" + this.anchorId + ", anchorSecId=" + this.anchorSecId + ", autoApplyCoupon=" + this.autoApplyCoupon + ", listApplyCoupon=" + this.listApplyCoupon + ", openMethod=" + this.openMethod + ", monitorName=" + this.monitorName + ", couponId=" + this.couponId + ", liveListChannel=" + this.liveListChannel + ", scrollPromotionId=" + this.scrollPromotionId + ", isPromotionId=" + this.isPromotionId + ", extraEntranceInfo=" + this.extraEntranceInfo + ", isFromLiveRoom=" + this.isFromLiveRoom + ", isVsVerticalVideo=" + this.isVsVerticalVideo + ", recommendProductDisplayed=" + this.recommendProductDisplayed + ", tabUniqueIndex=" + this.tabUniqueIndex + ", shoppingCartTaskItemId=" + this.shoppingCartTaskItemId + ", shoppingCartTaskMetaID=" + this.shoppingCartTaskMetaID + ", shoppingCartTaskScene=" + this.shoppingCartTaskScene + ", schemaEventParams=" + this.schemaEventParams + ')';
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorSecId() {
        return this.anchorSecId;
    }

    public final boolean getAutoApplyCoupon() {
        return this.autoApplyCoupon;
    }

    public final String getContainerRoomId() {
        return this.containerRoomId;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getExtraEntranceInfo() {
        return this.extraEntranceInfo;
    }

    public final int getListApplyCoupon() {
        return this.listApplyCoupon;
    }

    public final String getLiveListChannel() {
        return this.liveListChannel;
    }

    public final String getMonitorName() {
        return this.monitorName;
    }

    public final String getOpenMethod() {
        return this.openMethod;
    }

    public final boolean getRecommendProductDisplayed() {
        return this.recommendProductDisplayed;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final Map<String, String> getSchemaEventParams() {
        return this.schemaEventParams;
    }

    public final String getScrollPromotionId() {
        return this.scrollPromotionId;
    }

    public final String getShoppingCartTaskItemId() {
        return this.shoppingCartTaskItemId;
    }

    public final String getShoppingCartTaskMetaID() {
        return this.shoppingCartTaskMetaID;
    }

    public final int getShoppingCartTaskScene() {
        return this.shoppingCartTaskScene;
    }

    public final String getTabUniqueIndex() {
        return this.tabUniqueIndex;
    }

    public final boolean isFromLiveRoom() {
        return this.isFromLiveRoom;
    }

    public final boolean isPromotionId() {
        return this.isPromotionId;
    }

    public final boolean isVsVerticalVideo() {
        return this.isVsVerticalVideo;
    }

    public LivePromotionListParams() {
        this("", "", "", "", false, -1, null, "", null, null, null, false, null, true, false, false, null, null, null, 0, null);
    }

    public final void setTabUniqueIndex(String str) {
        this.tabUniqueIndex = str;
    }

    public LivePromotionListParams(String roomId, String containerRoomId, String anchorId, String anchorSecId, boolean z, int i, String str, String monitorName, String str2, String str3, String str4, boolean z2, String str5, boolean z3, boolean z4, boolean z5, String str6, String str7, String str8, int i2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(containerRoomId, "containerRoomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorSecId, "anchorSecId");
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        this.roomId = roomId;
        this.containerRoomId = containerRoomId;
        this.anchorId = anchorId;
        this.anchorSecId = anchorSecId;
        this.autoApplyCoupon = z;
        this.listApplyCoupon = i;
        this.openMethod = str;
        this.monitorName = monitorName;
        this.couponId = str2;
        this.liveListChannel = str3;
        this.scrollPromotionId = str4;
        this.isPromotionId = z2;
        this.extraEntranceInfo = str5;
        this.isFromLiveRoom = z3;
        this.isVsVerticalVideo = z4;
        this.recommendProductDisplayed = z5;
        this.tabUniqueIndex = str6;
        this.shoppingCartTaskItemId = str7;
        this.shoppingCartTaskMetaID = str8;
        this.shoppingCartTaskScene = i2;
        this.schemaEventParams = map;
    }
}
