package com.ss.android.ugc.aweme.feedliveshare.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FirstInsertAwemeEvent {
    public final Aweme aweme;

    private Object[] getObjects() {
        return new Object[]{this.aweme};
    }

    public final FirstInsertAwemeEvent copy(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new FirstInsertAwemeEvent(aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FirstInsertAwemeEvent) {
            return CheckNpe.checkEqual(((FirstInsertAwemeEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FirstInsertAwemeEvent:%s", getObjects());
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public FirstInsertAwemeEvent(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.aweme = aweme;
    }
}
