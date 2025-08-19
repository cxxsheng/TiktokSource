package com.ss.android.ugc.aweme.recuserbiz.profile;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendUserParams implements Serializable {
    public final String previousPage;
    public final String previousPagePosition;
    public final String secUserId;
    public final String userId;

    public final RecommendUserParams copy(String userId, String secUserId, String str, String str2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        return new RecommendUserParams(userId, secUserId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendUserParams)) {
            return false;
        }
        RecommendUserParams recommendUserParams = (RecommendUserParams) obj;
        return Intrinsics.areEqual(this.userId, recommendUserParams.userId) && Intrinsics.areEqual(this.secUserId, recommendUserParams.secUserId) && Intrinsics.areEqual(this.previousPagePosition, recommendUserParams.previousPagePosition) && Intrinsics.areEqual(this.previousPage, recommendUserParams.previousPage);
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.secUserId.hashCode()) * 31;
        String str = this.previousPagePosition;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousPage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserParams(userId=");
        sb.append(this.userId);
        sb.append(", secUserId=");
        sb.append(this.secUserId);
        sb.append(", previousPagePosition=");
        sb.append(this.previousPagePosition);
        sb.append(", previousPage=");
        sb.append(this.previousPage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPreviousPagePosition() {
        return this.previousPagePosition;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendUserParams(String userId, String secUserId, String str) {
        this(userId, secUserId, "other_places", str);
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
    }

    public RecommendUserParams(String userId, String secUserId, String str, String str2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.userId = userId;
        this.secUserId = secUserId;
        this.previousPagePosition = str;
        this.previousPage = str2;
    }
}
