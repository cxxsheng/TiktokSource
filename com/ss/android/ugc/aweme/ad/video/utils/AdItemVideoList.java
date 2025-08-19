package com.ss.android.ugc.aweme.ad.video.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdItemVideoList implements Serializable {

    @SerializedName("ad_items")
    public final ArrayList<AwemeRawAd> adList;

    @SerializedName("skip_ad_seconds")
    public final int skip_ad_seconds;

    public final AdItemVideoList copy(int i, ArrayList<AwemeRawAd> arrayList) {
        return new AdItemVideoList(i, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdItemVideoList)) {
            return false;
        }
        AdItemVideoList adItemVideoList = (AdItemVideoList) obj;
        return this.skip_ad_seconds == adItemVideoList.skip_ad_seconds && Intrinsics.areEqual(this.adList, adItemVideoList.adList);
    }

    public int hashCode() {
        int i = this.skip_ad_seconds * 31;
        ArrayList<AwemeRawAd> arrayList = this.adList;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdItemVideoList(skip_ad_seconds=");
        sb.append(this.skip_ad_seconds);
        sb.append(", adList=");
        sb.append(this.adList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<AwemeRawAd> getAdList() {
        return this.adList;
    }

    public final int getSkip_ad_seconds() {
        return this.skip_ad_seconds;
    }

    public AdItemVideoList() {
        this(0, new ArrayList());
    }

    public AdItemVideoList(int i, ArrayList<AwemeRawAd> arrayList) {
        this.skip_ad_seconds = i;
        this.adList = arrayList;
    }
}
