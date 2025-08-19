package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ReceivingNoticeMeta implements Serializable {

    @SerializedName("business_meta")
    public final AnchorV4ReceivingNoticeBusinessMeta businessMeta;

    @SerializedName("track_meta")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String trackMeta;

    public final AnchorV4ReceivingNoticeMeta copy(String str, AnchorV4ReceivingNoticeBusinessMeta anchorV4ReceivingNoticeBusinessMeta) {
        return new AnchorV4ReceivingNoticeMeta(str, anchorV4ReceivingNoticeBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ReceivingNoticeMeta)) {
            return false;
        }
        AnchorV4ReceivingNoticeMeta anchorV4ReceivingNoticeMeta = (AnchorV4ReceivingNoticeMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, anchorV4ReceivingNoticeMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, anchorV4ReceivingNoticeMeta.businessMeta);
    }

    public int hashCode() {
        String str = this.trackMeta;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AnchorV4ReceivingNoticeBusinessMeta anchorV4ReceivingNoticeBusinessMeta = this.businessMeta;
        return iHashCode + (anchorV4ReceivingNoticeBusinessMeta != null ? anchorV4ReceivingNoticeBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ReceivingNoticeMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnchorV4ReceivingNoticeBusinessMeta getBusinessMeta() {
        return this.businessMeta;
    }

    public final String getTrackMeta() {
        return this.trackMeta;
    }

    public AnchorV4ReceivingNoticeMeta() {
        this(null, null);
    }

    public AnchorV4ReceivingNoticeMeta(String str, AnchorV4ReceivingNoticeBusinessMeta anchorV4ReceivingNoticeBusinessMeta) {
        this.trackMeta = str;
        this.businessMeta = anchorV4ReceivingNoticeBusinessMeta;
    }
}
