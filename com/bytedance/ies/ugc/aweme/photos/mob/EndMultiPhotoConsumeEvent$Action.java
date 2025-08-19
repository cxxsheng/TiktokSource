package com.bytedance.ies.ugc.aweme.photos.mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EndMultiPhotoConsumeEvent$Action {
    public final int LIZ = 1;
    public final Aweme LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndMultiPhotoConsumeEvent$Action)) {
            return false;
        }
        EndMultiPhotoConsumeEvent$Action endMultiPhotoConsumeEvent$Action = (EndMultiPhotoConsumeEvent$Action) obj;
        return this.LIZ == endMultiPhotoConsumeEvent$Action.LIZ && Intrinsics.areEqual(this.LIZIZ, endMultiPhotoConsumeEvent$Action.LIZIZ) && Intrinsics.areEqual(this.LIZJ, endMultiPhotoConsumeEvent$Action.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(action=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.LIZ;
    }

    public final Aweme getAweme() {
        return this.LIZIZ;
    }

    public final String getEnterFrom() {
        return this.LIZJ;
    }

    public EndMultiPhotoConsumeEvent$Action(String str, Aweme aweme) {
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
