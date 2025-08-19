package com.ss.android.ugc.aweme.feed.model.hangout;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class HangoutPublishInfo {
    public boolean isCoverShowing;
    public boolean isSuccess;
    public String publishId;

    public HangoutPublishInfo() {
        this(null, 7);
    }

    public final void LIZJ() {
        this.isSuccess = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HangoutPublishInfo)) {
            return false;
        }
        HangoutPublishInfo hangoutPublishInfo = (HangoutPublishInfo) obj;
        return this.isSuccess == hangoutPublishInfo.isSuccess && this.isCoverShowing == hangoutPublishInfo.isCoverShowing && Intrinsics.areEqual(this.publishId, hangoutPublishInfo.publishId);
    }

    public final int hashCode() {
        int i = (((this.isSuccess ? 1231 : 1237) * 31) + (this.isCoverShowing ? 1231 : 1237)) * 31;
        String str = this.publishId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutPublishInfo(isSuccess=");
        sb.append(this.isSuccess);
        sb.append(", isCoverShowing=");
        sb.append(this.isCoverShowing);
        sb.append(", publishId=");
        sb.append(this.publishId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.publishId;
    }

    public final boolean LIZIZ() {
        return this.isSuccess;
    }

    public HangoutPublishInfo(String str, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        str = (i & 4) != 0 ? null : str;
        this.isSuccess = false;
        this.isCoverShowing = z;
        this.publishId = str;
    }
}
