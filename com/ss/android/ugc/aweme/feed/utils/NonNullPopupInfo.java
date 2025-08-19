package com.ss.android.ugc.aweme.feed.utils;

import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionPopupInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NonNullPopupInfo implements Serializable {
    public final FeedBlockInteractionPopupInfo body;
    public final Source from;

    public final Object[] LIZ() {
        return new Object[]{this.from, this.body};
    }

    public final NonNullPopupInfo copy(Source from, FeedBlockInteractionPopupInfo body) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(body, "body");
        return new NonNullPopupInfo(from, body);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NonNullPopupInfo) {
            return CheckNpe.checkEqual(((NonNullPopupInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NonNullPopupInfo:%s,%s", LIZ());
    }

    public final FeedBlockInteractionPopupInfo getBody() {
        return this.body;
    }

    public final Source getFrom() {
        return this.from;
    }

    public NonNullPopupInfo(Source from, FeedBlockInteractionPopupInfo body) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(body, "body");
        this.from = from;
        this.body = body;
    }
}
