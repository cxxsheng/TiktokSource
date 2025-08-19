package com.bytedance.ruler.baseecom.models;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ExprResponse {
    public final Object LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final Throwable LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExprResponse) {
            return CheckNpe.checkEqual(((ExprResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExprResponse:%s,%s,%s,%s", LIZ());
    }

    public final Object getResult() {
        return this.LIZ;
    }

    public ExprResponse() {
        this(null, null, 0, null);
    }

    public ExprResponse(Object obj, Throwable th, int i, String str) {
        this.LIZ = obj;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = th;
    }
}
