package com.ss.android.ugc.aweme.flashmob.detail;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.FlashMobAwemeLabel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobAwemeShowInfo {

    @SerializedName("cover")
    public String cover;

    @SerializedName("label_info")
    public FlashMobAwemeLabel labelInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String mobExtra;

    @SerializedName("schema")
    public String schema;

    @SerializedName("show_id")
    public String showId;

    @SerializedName("subscript_info")
    public FlashMobItemSubscriptInfo subscriptInfo;

    public final FlashMobAwemeShowInfo copy(String str, String str2, String str3, FlashMobAwemeLabel flashMobAwemeLabel, FlashMobItemSubscriptInfo flashMobItemSubscriptInfo, String str4) {
        return new FlashMobAwemeShowInfo(str, str2, str3, flashMobAwemeLabel, flashMobItemSubscriptInfo, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobAwemeShowInfo)) {
            return false;
        }
        FlashMobAwemeShowInfo flashMobAwemeShowInfo = (FlashMobAwemeShowInfo) obj;
        return Intrinsics.areEqual(this.showId, flashMobAwemeShowInfo.showId) && Intrinsics.areEqual(this.cover, flashMobAwemeShowInfo.cover) && Intrinsics.areEqual(this.schema, flashMobAwemeShowInfo.schema) && Intrinsics.areEqual(this.labelInfo, flashMobAwemeShowInfo.labelInfo) && Intrinsics.areEqual(this.subscriptInfo, flashMobAwemeShowInfo.subscriptInfo) && Intrinsics.areEqual(this.mobExtra, flashMobAwemeShowInfo.mobExtra);
    }

    public int hashCode() {
        String str = this.showId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cover;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FlashMobAwemeLabel flashMobAwemeLabel = this.labelInfo;
        int iHashCode4 = (iHashCode3 + (flashMobAwemeLabel == null ? 0 : flashMobAwemeLabel.hashCode())) * 31;
        FlashMobItemSubscriptInfo flashMobItemSubscriptInfo = this.subscriptInfo;
        int iHashCode5 = (iHashCode4 + (flashMobItemSubscriptInfo == null ? 0 : flashMobItemSubscriptInfo.hashCode())) * 31;
        String str4 = this.mobExtra;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobAwemeShowInfo(showId=");
        sb.append(this.showId);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", labelInfo=");
        sb.append(this.labelInfo);
        sb.append(", subscriptInfo=");
        sb.append(this.subscriptInfo);
        sb.append(", mobExtra=");
        sb.append(this.mobExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCover() {
        return this.cover;
    }

    public final FlashMobAwemeLabel getLabelInfo() {
        return this.labelInfo;
    }

    public final String getMobExtra() {
        return this.mobExtra;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShowId() {
        return this.showId;
    }

    public final FlashMobItemSubscriptInfo getSubscriptInfo() {
        return this.subscriptInfo;
    }

    public FlashMobAwemeShowInfo() {
        this(null, null, null, null, null, null);
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setLabelInfo(FlashMobAwemeLabel flashMobAwemeLabel) {
        this.labelInfo = flashMobAwemeLabel;
    }

    public final void setMobExtra(String str) {
        this.mobExtra = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowId(String str) {
        this.showId = str;
    }

    public final void setSubscriptInfo(FlashMobItemSubscriptInfo flashMobItemSubscriptInfo) {
        this.subscriptInfo = flashMobItemSubscriptInfo;
    }

    public FlashMobAwemeShowInfo(String str, String str2, String str3, FlashMobAwemeLabel flashMobAwemeLabel, FlashMobItemSubscriptInfo flashMobItemSubscriptInfo, String str4) {
        this.showId = str;
        this.cover = str2;
        this.schema = str3;
        this.labelInfo = flashMobAwemeLabel;
        this.subscriptInfo = flashMobItemSubscriptInfo;
        this.mobExtra = str4;
    }
}
