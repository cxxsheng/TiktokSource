package com.ss.android.ugc.aweme.rewarded_ad.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MiniAppInfo {
    public final String appId;
    public final String uniqueId;

    public final MiniAppInfo copy(String str, String str2) {
        return new MiniAppInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppInfo)) {
            return false;
        }
        MiniAppInfo miniAppInfo = (MiniAppInfo) obj;
        return Intrinsics.areEqual(this.appId, miniAppInfo.appId) && Intrinsics.areEqual(this.uniqueId, miniAppInfo.uniqueId);
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uniqueId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppInfo(appId=");
        sb.append(this.appId);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public MiniAppInfo(String str, String str2) {
        this.appId = str;
        this.uniqueId = str2;
    }
}
