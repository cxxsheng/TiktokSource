package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SuggestChallenge {

    @SerializedName("challenge_info")
    public Challenge challenge;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SuggestChallenge) && Intrinsics.areEqual(this.challenge, ((SuggestChallenge) obj).challenge);
    }

    public final int hashCode() {
        Challenge challenge = this.challenge;
        if (challenge == null) {
            return 0;
        }
        return challenge.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestChallenge(challenge=");
        sb.append(this.challenge);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Challenge LIZ() {
        return this.challenge;
    }

    public SuggestChallenge() {
        this(null);
    }

    public SuggestChallenge(Challenge challenge) {
        this.challenge = challenge;
    }
}
