package com.ss.android.ugc.aweme.flashmob.detail;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobItem {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("show_info")
    public FlashMobAwemeShowInfo showInfo;

    @SerializedName("source")
    public int source;

    public final FlashMobItem copy(int i, Aweme aweme, FlashMobAwemeShowInfo flashMobAwemeShowInfo) {
        return new FlashMobItem(i, aweme, flashMobAwemeShowInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobItem)) {
            return false;
        }
        FlashMobItem flashMobItem = (FlashMobItem) obj;
        return this.source == flashMobItem.source && Intrinsics.areEqual(this.aweme, flashMobItem.aweme) && Intrinsics.areEqual(this.showInfo, flashMobItem.showInfo);
    }

    public int hashCode() {
        int i = this.source * 31;
        Aweme aweme = this.aweme;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        FlashMobAwemeShowInfo flashMobAwemeShowInfo = this.showInfo;
        return iHashCode + (flashMobAwemeShowInfo != null ? flashMobAwemeShowInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobItem(source=");
        sb.append(this.source);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", showInfo=");
        sb.append(this.showInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final FlashMobAwemeShowInfo getShowInfo() {
        return this.showInfo;
    }

    public final int getSource() {
        return this.source;
    }

    public FlashMobItem() {
        this(0, null, null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setShowInfo(FlashMobAwemeShowInfo flashMobAwemeShowInfo) {
        this.showInfo = flashMobAwemeShowInfo;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public FlashMobItem(int i, Aweme aweme, FlashMobAwemeShowInfo flashMobAwemeShowInfo) {
        this.source = i;
        this.aweme = aweme;
        this.showInfo = flashMobAwemeShowInfo;
    }
}
