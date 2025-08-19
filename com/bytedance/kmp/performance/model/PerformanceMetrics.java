package com.bytedance.kmp.performance.model;

import X.C2394261IhJ;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes48.dex */
public final class PerformanceMetrics extends KPerfFrameTraceData {
    public static final Companion Companion = new Companion();
    public String LJJIII;
    public final List<KPerfFrameTraceData> LJJIIJ;
    public double LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public double LJJIJIL;
    public int LJJIJL;
    public int LJJIJLIJ;
    public float LJJIL;

    public PerformanceMetrics() {
        this(null);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LJJIII, this.LJJIIJ, Double.valueOf(this.LJJIIJZLJL), Integer.valueOf(this.LJJIIZ), Integer.valueOf(this.LJJIIZI), Integer.valueOf(this.LJJIJ), Integer.valueOf(this.LJJIJIIJI), Integer.valueOf(this.LJJIJIIJIL), Double.valueOf(this.LJJIJIL), Integer.valueOf(this.LJJIJL), Integer.valueOf(this.LJJIJLIJ), Float.valueOf(this.LJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PerformanceMetrics) {
            return CheckNpe.checkEqual(((PerformanceMetrics) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceMetrics:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<PerformanceMetrics> serializer() {
            return C2394261IhJ.LIZ;
        }
    }

    public PerformanceMetrics(Object obj) {
        ArrayList arrayList = new ArrayList();
        super(0);
        this.LJJIII = "";
        this.LJJIIJ = arrayList;
        this.LJJIIJZLJL = 0.0d;
        this.LJJIIZ = 0;
        this.LJJIIZI = 0;
        this.LJJIJ = 0;
        this.LJJIJIIJI = 0;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = 0.0d;
        this.LJJIJL = 0;
        this.LJJIJLIJ = 0;
        this.LJJIL = 0.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceMetrics(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, String str, double d, int i29, int i30, int i31, int i32, int i33, double d2, int i34, int i35, float f) {
        int i36;
        super(i, j, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28);
        float f2 = f;
        String str2 = str;
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C2394261IhJ.LIZIZ);
        }
        this.LJJIII = (134217728 & i) == 0 ? "" : str2;
        this.LJJIIJ = new ArrayList();
        if ((268435456 & i) == 0) {
            this.LJJIIJZLJL = 0.0d;
        } else {
            this.LJJIIJZLJL = d;
        }
        if ((536870912 & i) == 0) {
            i36 = 0;
            this.LJJIIZ = 0;
        } else {
            i36 = 0;
            this.LJJIIZ = i29;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZI = i36;
        } else {
            this.LJJIIZI = i30;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIJ = i36;
        } else {
            this.LJJIJ = i31;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJIIJI = i36;
        } else {
            this.LJJIJIIJI = i32;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJIL = i36;
        } else {
            this.LJJIJIIJIL = i33;
        }
        this.LJJIJIL = (i2 & 4) != 0 ? d2 : 0.0d;
        if ((i2 & 8) == 0) {
            this.LJJIJL = i36;
        } else {
            this.LJJIJL = i34;
        }
        this.LJJIJLIJ = (i2 & 16) != 0 ? i35 : i36;
        this.LJJIL = (i2 & 32) == 0 ? 0.0f : f2;
    }
}
