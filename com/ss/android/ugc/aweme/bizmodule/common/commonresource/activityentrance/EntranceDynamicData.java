package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EntranceDynamicData {

    @SerializedName("play_times")
    public final Integer playTimes;

    @SerializedName("start_delay")
    public final Integer startDelay;

    @SerializedName("image")
    public final UrlModel webpUrl;

    public final EntranceDynamicData copy(UrlModel urlModel, Integer num, Integer num2) {
        return new EntranceDynamicData(urlModel, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceDynamicData)) {
            return false;
        }
        EntranceDynamicData entranceDynamicData = (EntranceDynamicData) obj;
        return Intrinsics.areEqual(this.webpUrl, entranceDynamicData.webpUrl) && Intrinsics.areEqual(this.startDelay, entranceDynamicData.startDelay) && Intrinsics.areEqual(this.playTimes, entranceDynamicData.playTimes);
    }

    public int hashCode() {
        UrlModel urlModel = this.webpUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        Integer num = this.startDelay;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.playTimes;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceDynamicData(webpUrl=");
        sb.append(this.webpUrl);
        sb.append(", startDelay=");
        sb.append(this.startDelay);
        sb.append(", playTimes=");
        sb.append(this.playTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPlayTimes() {
        return this.playTimes;
    }

    public final Integer getStartDelay() {
        return this.startDelay;
    }

    public final UrlModel getWebpUrl() {
        return this.webpUrl;
    }

    public EntranceDynamicData() {
        this(null, null, null);
    }

    public EntranceDynamicData(UrlModel urlModel, Integer num, Integer num2) {
        this.webpUrl = urlModel;
        this.startDelay = num;
        this.playTimes = num2;
    }
}
