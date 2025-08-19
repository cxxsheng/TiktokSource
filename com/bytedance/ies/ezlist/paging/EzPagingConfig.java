package com.bytedance.ies.ezlist.paging;

import X.C850170XGq;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzPagingConfig<Key, Value> implements IEzPagingConfig<Key, Value> {
    public final int LIZ;
    public final int LIZIZ;
    public final EzPagingSource<Key, Value> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EzPagingConfig) {
            return CheckNpe.checkEqual(((EzPagingConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EzPagingConfig:%s,%s,%s", LIZIZ());
    }

    @Override // com.bytedance.ies.ezlist.paging.IEzPagingConfig
    public final C850170XGq LIZ() {
        return new C850170XGq(this);
    }

    public EzPagingConfig(int i, int i2, EzPagingSource<Key, Value> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = dataSource;
    }
}
