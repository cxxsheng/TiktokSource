package com.ss.android.ugc.aweme.profile.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LiveReplayCover {
    public final String liveCoverUrl;
    public final String liveId;

    public final Object[] LIZJ() {
        return new Object[]{this.liveId, this.liveCoverUrl};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveReplayCover) {
            return CheckNpe.checkEqual(((LiveReplayCover) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveReplayCover:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.liveCoverUrl;
    }

    public final String LIZIZ() {
        return this.liveId;
    }

    public LiveReplayCover(String liveId, String liveCoverUrl) {
        Intrinsics.checkNotNullParameter(liveId, "liveId");
        Intrinsics.checkNotNullParameter(liveCoverUrl, "liveCoverUrl");
        this.liveId = liveId;
        this.liveCoverUrl = liveCoverUrl;
    }
}
