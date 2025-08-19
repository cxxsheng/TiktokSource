package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDislikeEntity {

    @SerializedName("dislike_type")
    public final String dislikeType;

    @SerializedName("mob_extra")
    public final String mobExtra;

    @SerializedName("server_extra")
    public final String serverExtra;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Integer type;

    public final NearbyDislikeEntity copy(String str, Integer num, String str2, String str3, String str4) {
        return new NearbyDislikeEntity(str, num, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyDislikeEntity)) {
            return false;
        }
        NearbyDislikeEntity nearbyDislikeEntity = (NearbyDislikeEntity) obj;
        return Intrinsics.areEqual(this.text, nearbyDislikeEntity.text) && Intrinsics.areEqual(this.type, nearbyDislikeEntity.type) && Intrinsics.areEqual(this.dislikeType, nearbyDislikeEntity.dislikeType) && Intrinsics.areEqual(this.serverExtra, nearbyDislikeEntity.serverExtra) && Intrinsics.areEqual(this.mobExtra, nearbyDislikeEntity.mobExtra);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.dislikeType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serverExtra;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobExtra;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyDislikeEntity(text=");
        sb.append(this.text);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", dislikeType=");
        sb.append(this.dislikeType);
        sb.append(", serverExtra=");
        sb.append(this.serverExtra);
        sb.append(", mobExtra=");
        sb.append(this.mobExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDislikeType() {
        return this.dislikeType;
    }

    public final String getMobExtra() {
        return this.mobExtra;
    }

    public final String getServerExtra() {
        return this.serverExtra;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public NearbyDislikeEntity() {
        this("", 0, "", "", "");
    }

    public NearbyDislikeEntity(String str, Integer num, String str2, String str3, String str4) {
        this.text = str;
        this.type = num;
        this.dislikeType = str2;
        this.serverExtra = str3;
        this.mobExtra = str4;
    }
}
