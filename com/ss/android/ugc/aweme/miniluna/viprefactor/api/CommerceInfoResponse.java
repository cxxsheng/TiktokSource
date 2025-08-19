package com.ss.android.ugc.aweme.miniluna.viprefactor.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaSpecialBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoActivityFreeEntity;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoMemberShipEntity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class CommerceInfoResponse extends LunaSpecialBaseResponse {

    @SerializedName("activity_free_vip")
    public final CommerceInfoActivityFreeEntity activityFreeVip;

    @SerializedName("assets")
    public final JSONObject assets;

    @SerializedName("benefit_base")
    public final JSONObject benefitBase;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final JSONObject config;

    @SerializedName("membership")
    public final CommerceInfoMemberShipEntity memberShip;

    @SerializedName("play_entitlements")
    public final JSONObject playEntitlement;
    public transient String rawResponse;

    @SerializedName("offers")
    public final JSONObject sceneOffers;

    @SerializedName("status_info")
    public final StatusInfo statusInfo;

    @SerializedName("trade")
    public final JSONObject trade;

    public final CommerceInfoResponse copy(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity, JSONObject jSONObject4, CommerceInfoMemberShipEntity commerceInfoMemberShipEntity, JSONObject jSONObject5, JSONObject jSONObject6, StatusInfo statusInfo) {
        return new CommerceInfoResponse(jSONObject, jSONObject2, jSONObject3, commerceInfoActivityFreeEntity, jSONObject4, commerceInfoMemberShipEntity, jSONObject5, jSONObject6, statusInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceInfoResponse)) {
            return false;
        }
        CommerceInfoResponse commerceInfoResponse = (CommerceInfoResponse) obj;
        return Intrinsics.areEqual(this.benefitBase, commerceInfoResponse.benefitBase) && Intrinsics.areEqual(this.assets, commerceInfoResponse.assets) && Intrinsics.areEqual(this.sceneOffers, commerceInfoResponse.sceneOffers) && Intrinsics.areEqual(this.activityFreeVip, commerceInfoResponse.activityFreeVip) && Intrinsics.areEqual(this.trade, commerceInfoResponse.trade) && Intrinsics.areEqual(this.memberShip, commerceInfoResponse.memberShip) && Intrinsics.areEqual(this.playEntitlement, commerceInfoResponse.playEntitlement) && Intrinsics.areEqual(this.config, commerceInfoResponse.config) && Intrinsics.areEqual(this.statusInfo, commerceInfoResponse.statusInfo);
    }

    public int hashCode() {
        JSONObject jSONObject = this.benefitBase;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.assets;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.sceneOffers;
        int iHashCode3 = (iHashCode2 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31;
        CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity = this.activityFreeVip;
        int iHashCode4 = (iHashCode3 + (commerceInfoActivityFreeEntity == null ? 0 : commerceInfoActivityFreeEntity.hashCode())) * 31;
        JSONObject jSONObject4 = this.trade;
        int iHashCode5 = (iHashCode4 + (jSONObject4 == null ? 0 : jSONObject4.hashCode())) * 31;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntity = this.memberShip;
        int iHashCode6 = (iHashCode5 + (commerceInfoMemberShipEntity == null ? 0 : commerceInfoMemberShipEntity.hashCode())) * 31;
        JSONObject jSONObject5 = this.playEntitlement;
        int iHashCode7 = (iHashCode6 + (jSONObject5 == null ? 0 : jSONObject5.hashCode())) * 31;
        JSONObject jSONObject6 = this.config;
        int iHashCode8 = (iHashCode7 + (jSONObject6 == null ? 0 : jSONObject6.hashCode())) * 31;
        StatusInfo statusInfo = this.statusInfo;
        return iHashCode8 + (statusInfo != null ? statusInfo.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.idl.base.LunaSpecialBaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceInfoResponse(benefitBase=");
        sb.append(this.benefitBase);
        sb.append(", assets=");
        sb.append(this.assets);
        sb.append(", sceneOffers=");
        sb.append(this.sceneOffers);
        sb.append(", activityFreeVip=");
        sb.append(this.activityFreeVip);
        sb.append(", trade=");
        sb.append(this.trade);
        sb.append(", memberShip=");
        sb.append(this.memberShip);
        sb.append(", playEntitlement=");
        sb.append(this.playEntitlement);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", statusInfo=");
        sb.append(this.statusInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommerceInfoActivityFreeEntity getActivityFreeVip() {
        return this.activityFreeVip;
    }

    public final JSONObject getAssets() {
        return this.assets;
    }

    public final JSONObject getBenefitBase() {
        return this.benefitBase;
    }

    public final JSONObject getConfig() {
        return this.config;
    }

    public final CommerceInfoMemberShipEntity getMemberShip() {
        return this.memberShip;
    }

    public final JSONObject getPlayEntitlement() {
        return this.playEntitlement;
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    public final JSONObject getSceneOffers() {
        return this.sceneOffers;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final JSONObject getTrade() {
        return this.trade;
    }

    public CommerceInfoResponse() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final String getLogId() {
        String logId;
        StatusInfo statusInfo = this.statusInfo;
        if (statusInfo == null || (logId = statusInfo.getLogId()) == null) {
            return "";
        }
        return logId;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }

    public CommerceInfoResponse(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity, JSONObject jSONObject4, CommerceInfoMemberShipEntity commerceInfoMemberShipEntity, JSONObject jSONObject5, JSONObject jSONObject6, StatusInfo statusInfo) {
        this.benefitBase = jSONObject;
        this.assets = jSONObject2;
        this.sceneOffers = jSONObject3;
        this.activityFreeVip = commerceInfoActivityFreeEntity;
        this.trade = jSONObject4;
        this.memberShip = commerceInfoMemberShipEntity;
        this.playEntitlement = jSONObject5;
        this.config = jSONObject6;
        this.statusInfo = statusInfo;
    }
}
