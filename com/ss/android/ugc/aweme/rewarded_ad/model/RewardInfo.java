package com.ss.android.ugc.aweme.rewarded_ad.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardInfo {

    @SerializedName("amount")
    public final int LIZ;

    @SerializedName("amount_type")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("extra_reward_info")
    public final JSONObject LJ;

    @SerializedName("post_done_extra")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardInfo)) {
            return false;
        }
        RewardInfo rewardInfo = (RewardInfo) obj;
        return this.LIZ == rewardInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, rewardInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, rewardInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, rewardInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, rewardInfo.LJ) && Intrinsics.areEqual(this.LJFF, rewardInfo.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final JSONObject LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int getAmount() {
        return this.LIZ;
    }

    public final String getAmountType() {
        return this.LIZIZ;
    }

    public final String getExtra() {
        return this.LIZJ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public RewardInfo() {
        this(0, null, null, null, null, null);
    }

    public final void LIZJ(String str) {
        this.LJFF = str;
    }

    public RewardInfo(int i, String str, String str2, String str3, JSONObject jSONObject, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = jSONObject;
        this.LJFF = str4;
    }
}
