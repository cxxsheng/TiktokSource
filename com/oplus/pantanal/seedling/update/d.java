package com.oplus.pantanal.seedling.update;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class d {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.LIZ == dVar.LIZ && Intrinsics.areEqual(this.LIZIZ, dVar.LIZIZ) && this.LIZJ == dVar.LIZJ && this.LIZLLL == dVar.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        boolean z = this.LIZLLL;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingUpdateData(cardId=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", compress=");
        sb.append(this.LIZJ);
        sb.append(", forceUpdate=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public d(int i, int i2, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = data;
        this.LIZJ = i2;
        this.LIZLLL = true;
    }
}
