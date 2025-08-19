package com.bytedance.ruler.base.models;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ExprResponse {
    public boolean LIZ;
    public final Object LIZIZ;
    public int LIZJ;
    public final String LIZLLL;
    public final Throwable LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExprResponse() {
        Throwable th = null;
        this(th, th, 0, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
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

    public final int getCode() {
        return this.LIZJ;
    }

    public final Object getResult() {
        return this.LIZIZ;
    }

    public ExprResponse(Object obj, Throwable th, int i, String str) {
        this.LIZIZ = obj;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = th;
    }

    public /* synthetic */ ExprResponse(Object obj, Throwable th, int i, int i2) {
        this((i2 & 1) != 0 ? null : obj, (i2 & 8) != 0 ? null : th, (i2 & 2) != 0 ? 0 : i, (String) null);
    }
}
