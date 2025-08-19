package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiFeedPoiRankReqStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("rank_code")
    public final String rankCode;

    @SerializedName("rank_id")
    public final String rankId;

    @SerializedName("trans_extra")
    public final String transExtra;

    public final PoiFeedPoiRankReqStruct copy(String str, String str2, String str3, String str4, String str5) {
        return new PoiFeedPoiRankReqStruct(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedPoiRankReqStruct)) {
            return false;
        }
        PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct = (PoiFeedPoiRankReqStruct) obj;
        return Intrinsics.areEqual(this.rankId, poiFeedPoiRankReqStruct.rankId) && Intrinsics.areEqual(this.rankCode, poiFeedPoiRankReqStruct.rankCode) && Intrinsics.areEqual(this.itemId, poiFeedPoiRankReqStruct.itemId) && Intrinsics.areEqual(this.extra, poiFeedPoiRankReqStruct.extra) && Intrinsics.areEqual(this.transExtra, poiFeedPoiRankReqStruct.transExtra);
    }

    public int hashCode() {
        String str = this.rankId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rankCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extra;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.transExtra;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedPoiRankReqStruct(rankId=");
        sb.append(this.rankId);
        sb.append(", rankCode=");
        sb.append(this.rankCode);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", transExtra=");
        sb.append(this.transExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final String getTransExtra() {
        return this.transExtra;
    }

    public PoiFeedPoiRankReqStruct() {
        this(null, null, null, null, null);
    }

    public PoiFeedPoiRankReqStruct(String str, String str2, String str3, String str4, String str5) {
        this.rankId = str;
        this.rankCode = str2;
        this.itemId = str3;
        this.extra = str4;
        this.transExtra = str5;
    }
}
