package com.ss.android.ugc.aweme.challenge.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ChallengeDetailFirstFetchSuccessEvent {
    public final String challengeId;
    public final String enterFrom;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeDetailFirstFetchSuccessEvent)) {
            return false;
        }
        ChallengeDetailFirstFetchSuccessEvent challengeDetailFirstFetchSuccessEvent = (ChallengeDetailFirstFetchSuccessEvent) obj;
        return Intrinsics.areEqual(this.challengeId, challengeDetailFirstFetchSuccessEvent.challengeId) && Intrinsics.areEqual(this.enterFrom, challengeDetailFirstFetchSuccessEvent.enterFrom);
    }

    public final int hashCode() {
        int iHashCode = this.challengeId.hashCode() * 31;
        String str = this.enterFrom;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeDetailFirstFetchSuccessEvent(challengeId=");
        sb.append(this.challengeId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.challengeId;
    }

    public final String LIZIZ() {
        return this.enterFrom;
    }

    public ChallengeDetailFirstFetchSuccessEvent(String challengeId, String str) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        this.challengeId = challengeId;
        this.enterFrom = str;
    }
}
