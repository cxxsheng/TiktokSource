package com.ss.android.ugc.aweme.feed.struct;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OfflineCardInsertionConfig {
    public final String errMsg;
    public final String poiId;
    public final boolean result;

    public final OfflineCardInsertionConfig copy(String str, boolean z, String str2) {
        return new OfflineCardInsertionConfig(str, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineCardInsertionConfig)) {
            return false;
        }
        OfflineCardInsertionConfig offlineCardInsertionConfig = (OfflineCardInsertionConfig) obj;
        return Intrinsics.areEqual(this.poiId, offlineCardInsertionConfig.poiId) && this.result == offlineCardInsertionConfig.result && Intrinsics.areEqual(this.errMsg, offlineCardInsertionConfig.errMsg);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.result ? 1231 : 1237)) * 31;
        String str2 = this.errMsg;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfflineCardInsertionConfig(poiId=");
        sb.append(this.poiId);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final boolean getResult() {
        return this.result;
    }

    public OfflineCardInsertionConfig(String str, boolean z, String str2) {
        this.poiId = str;
        this.result = z;
        this.errMsg = str2;
    }
}
