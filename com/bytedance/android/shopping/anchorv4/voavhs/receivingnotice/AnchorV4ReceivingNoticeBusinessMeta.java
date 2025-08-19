package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AnchorV4ReceivingNoticeBusinessMeta implements Serializable {

    @SerializedName("jump_urls")
    public final Map<String, String> jumpUrls;

    @SerializedName("logistic_types")
    public final List<String> logisticTypes;

    public final AnchorV4ReceivingNoticeBusinessMeta copy(Map<String, String> map, List<String> list) {
        return new AnchorV4ReceivingNoticeBusinessMeta(map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ReceivingNoticeBusinessMeta)) {
            return false;
        }
        AnchorV4ReceivingNoticeBusinessMeta anchorV4ReceivingNoticeBusinessMeta = (AnchorV4ReceivingNoticeBusinessMeta) obj;
        return Intrinsics.areEqual(this.jumpUrls, anchorV4ReceivingNoticeBusinessMeta.jumpUrls) && Intrinsics.areEqual(this.logisticTypes, anchorV4ReceivingNoticeBusinessMeta.logisticTypes);
    }

    public int hashCode() {
        Map<String, String> map = this.jumpUrls;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<String> list = this.logisticTypes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ReceivingNoticeBusinessMeta(jumpUrls=");
        sb.append(this.jumpUrls);
        sb.append(", logisticTypes=");
        sb.append(this.logisticTypes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getJumpUrls() {
        return this.jumpUrls;
    }

    public final List<String> getLogisticTypes() {
        return this.logisticTypes;
    }

    public AnchorV4ReceivingNoticeBusinessMeta() {
        this(null, null);
    }

    public AnchorV4ReceivingNoticeBusinessMeta(Map<String, String> map, List<String> list) {
        this.jumpUrls = map;
        this.logisticTypes = list;
    }
}
