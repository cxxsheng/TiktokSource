package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class FeedSparseConfig {
    public final boolean finish;
    public final boolean header;
    public final boolean skip;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.header), Boolean.valueOf(this.finish), Boolean.valueOf(this.skip)};
    }

    public final FeedSparseConfig copy(boolean z, boolean z2, boolean z3) {
        return new FeedSparseConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedSparseConfig) {
            return CheckNpe.checkEqual(((FeedSparseConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedSparseConfig:%s,%s,%s", getObjects());
    }

    public final boolean getFinish() {
        return this.finish;
    }

    public final boolean getHeader() {
        return this.header;
    }

    public final boolean getSkip() {
        return this.skip;
    }

    public FeedSparseConfig() {
        this(false, false, false);
    }

    public FeedSparseConfig(boolean z, boolean z2, boolean z3) {
        this.header = z;
        this.finish = z2;
        this.skip = z3;
    }
}
