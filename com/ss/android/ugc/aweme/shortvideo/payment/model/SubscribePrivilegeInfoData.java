package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubscribePrivilegeInfoData implements Serializable {

    @SerializedName("short_video_info")
    public final ShortVideoPrivilegeInfo shortVideoInfo;

    public final SubscribePrivilegeInfoData copy(ShortVideoPrivilegeInfo shortVideoPrivilegeInfo) {
        return new SubscribePrivilegeInfoData(shortVideoPrivilegeInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribePrivilegeInfoData) && Intrinsics.areEqual(this.shortVideoInfo, ((SubscribePrivilegeInfoData) obj).shortVideoInfo);
    }

    public int hashCode() {
        ShortVideoPrivilegeInfo shortVideoPrivilegeInfo = this.shortVideoInfo;
        if (shortVideoPrivilegeInfo == null) {
            return 0;
        }
        return shortVideoPrivilegeInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribePrivilegeInfoData(shortVideoInfo=");
        sb.append(this.shortVideoInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShortVideoPrivilegeInfo getShortVideoInfo() {
        return this.shortVideoInfo;
    }

    public SubscribePrivilegeInfoData() {
        this(null);
    }

    public SubscribePrivilegeInfoData(ShortVideoPrivilegeInfo shortVideoPrivilegeInfo) {
        this.shortVideoInfo = shortVideoPrivilegeInfo;
    }
}
