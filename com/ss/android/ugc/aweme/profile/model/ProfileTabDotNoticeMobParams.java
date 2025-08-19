package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileTabDotNoticeMobParams {
    public String actionType = null;
    public String noticeType = null;
    public String dotType = null;
    public int dotNumber = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileTabDotNoticeMobParams)) {
            return false;
        }
        ProfileTabDotNoticeMobParams profileTabDotNoticeMobParams = (ProfileTabDotNoticeMobParams) obj;
        return Intrinsics.areEqual(this.actionType, profileTabDotNoticeMobParams.actionType) && Intrinsics.areEqual(this.noticeType, profileTabDotNoticeMobParams.noticeType) && Intrinsics.areEqual(this.dotType, profileTabDotNoticeMobParams.dotType) && this.dotNumber == profileTabDotNoticeMobParams.dotNumber;
    }

    public final int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.noticeType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dotType;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.dotNumber;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileTabDotNoticeMobParams(actionType=");
        sb.append(this.actionType);
        sb.append(", noticeType=");
        sb.append(this.noticeType);
        sb.append(", dotType=");
        sb.append(this.dotType);
        sb.append(", dotNumber=");
        sb.append(this.dotNumber);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.actionType;
    }

    public final int LIZIZ() {
        return this.dotNumber;
    }

    public final String LIZJ() {
        return this.dotType;
    }

    public final String LIZLLL() {
        return this.noticeType;
    }
}
