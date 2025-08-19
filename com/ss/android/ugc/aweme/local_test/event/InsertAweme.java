package com.ss.android.ugc.aweme.local_test.event;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InsertAweme {
    public final Aweme aweme;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{this.aweme, Integer.valueOf(this.type)};
    }

    public final InsertAweme copy(Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new InsertAweme(aweme, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsertAweme) {
            return CheckNpe.checkEqual(((InsertAweme) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InsertAweme:%s,%s", getObjects());
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final int getType() {
        return this.type;
    }

    public InsertAweme(Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.aweme = aweme;
        this.type = i;
    }
}
