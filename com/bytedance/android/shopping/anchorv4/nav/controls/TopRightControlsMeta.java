package com.bytedance.android.shopping.anchorv4.nav.controls;

import X.C084U;
import com.bytedance.android.shopping.anchorv4.bottom.CollectMeta;
import com.bytedance.android.shopping.anchorv4.bottom.IMMeta;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopRightControlsMeta implements Serializable {

    @SerializedName("collect")
    public final CollectMeta collectMeta;

    @SerializedName("im")
    public final IMMeta imMeta;

    @SerializedName("mall")
    public final CustomMeta mallMeta;

    @SerializedName("more")
    public final CustomMeta moreMeta;

    @SerializedName("report")
    public final C084U reportMeta;

    @SerializedName("share")
    public final ShareMeta shareMeta;

    public final TopRightControlsMeta copy(IMMeta iMMeta, ShareMeta shareMeta, CollectMeta collectMeta, CustomMeta customMeta, CustomMeta customMeta2, C084U c084u) {
        return new TopRightControlsMeta(iMMeta, shareMeta, collectMeta, customMeta, customMeta2, c084u);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopRightControlsMeta)) {
            return false;
        }
        TopRightControlsMeta topRightControlsMeta = (TopRightControlsMeta) obj;
        return Intrinsics.areEqual(this.imMeta, topRightControlsMeta.imMeta) && Intrinsics.areEqual(this.shareMeta, topRightControlsMeta.shareMeta) && Intrinsics.areEqual(this.collectMeta, topRightControlsMeta.collectMeta) && Intrinsics.areEqual(this.moreMeta, topRightControlsMeta.moreMeta) && Intrinsics.areEqual(this.mallMeta, topRightControlsMeta.mallMeta) && Intrinsics.areEqual(this.reportMeta, topRightControlsMeta.reportMeta);
    }

    public int hashCode() {
        IMMeta iMMeta = this.imMeta;
        int iHashCode = (iMMeta == null ? 0 : iMMeta.hashCode()) * 31;
        ShareMeta shareMeta = this.shareMeta;
        int iHashCode2 = (iHashCode + (shareMeta == null ? 0 : shareMeta.hashCode())) * 31;
        CollectMeta collectMeta = this.collectMeta;
        int iHashCode3 = (iHashCode2 + (collectMeta == null ? 0 : collectMeta.hashCode())) * 31;
        CustomMeta customMeta = this.moreMeta;
        int iHashCode4 = (iHashCode3 + (customMeta == null ? 0 : customMeta.hashCode())) * 31;
        CustomMeta customMeta2 = this.mallMeta;
        int iHashCode5 = (iHashCode4 + (customMeta2 == null ? 0 : customMeta2.hashCode())) * 31;
        C084U c084u = this.reportMeta;
        return iHashCode5 + (c084u != null ? c084u.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopRightControlsMeta(imMeta=");
        sb.append(this.imMeta);
        sb.append(", shareMeta=");
        sb.append(this.shareMeta);
        sb.append(", collectMeta=");
        sb.append(this.collectMeta);
        sb.append(", moreMeta=");
        sb.append(this.moreMeta);
        sb.append(", mallMeta=");
        sb.append(this.mallMeta);
        sb.append(", reportMeta=");
        sb.append(this.reportMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CollectMeta getCollectMeta() {
        return this.collectMeta;
    }

    public final IMMeta getImMeta() {
        return this.imMeta;
    }

    public final CustomMeta getMallMeta() {
        return this.mallMeta;
    }

    public final CustomMeta getMoreMeta() {
        return this.moreMeta;
    }

    public final C084U getReportMeta() {
        return this.reportMeta;
    }

    public final ShareMeta getShareMeta() {
        return this.shareMeta;
    }

    public TopRightControlsMeta() {
        this(null, null, null, null, null, null);
    }

    public TopRightControlsMeta(IMMeta iMMeta, ShareMeta shareMeta, CollectMeta collectMeta, CustomMeta customMeta, CustomMeta customMeta2, C084U c084u) {
        this.imMeta = iMMeta;
        this.shareMeta = shareMeta;
        this.collectMeta = collectMeta;
        this.moreMeta = customMeta;
        this.mallMeta = customMeta2;
        this.reportMeta = c084u;
    }
}
