package com.bytedance.kmp.performance.model;

import X.C2394271IhK;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class KPerfPageLoadMetrics extends KPerfFrameTraceData {
    public static final Companion Companion = new Companion();
    public final String LJJIII;
    public final int LJJIIJ;
    public final int LJJIIJZLJL;
    public final int LJJIIZ;
    public final int LJJIIZI;
    public final int LJJIJ;
    public final int LJJIJIIJI;
    public final long LJJIJIIJIL;

    /* JADX WARN: Illegal instructions before constructor call */
    public KPerfPageLoadMetrics() {
        int i = 0;
        this(null, i, i, i, i, 0L, 255);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LJJIII, Integer.valueOf(this.LJJIIJ), Integer.valueOf(this.LJJIIJZLJL), Integer.valueOf(this.LJJIIZ), Integer.valueOf(this.LJJIIZI), Integer.valueOf(this.LJJIJ), Integer.valueOf(this.LJJIJIIJI), Long.valueOf(this.LJJIJIIJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KPerfPageLoadMetrics) {
            return CheckNpe.checkEqual(((KPerfPageLoadMetrics) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KPerfPageLoadMetrics:%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public static final class Companion {
        public final KSerializer<KPerfPageLoadMetrics> serializer() {
            return C2394271IhK.LIZ;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KPerfPageLoadMetrics(String str, int i, int i2, int i3, int i4, long j, int i5) {
        long j2 = j;
        int i6 = i3;
        int i7 = i2;
        int i8 = i;
        int i9 = i4;
        String str2 = (i5 & 1) != 0 ? "" : str;
        this((i5 & 128) != 0 ? 0L : j2, (i5 & 2) != 0 ? 0 : i8, (i5 & 4) != 0 ? 0 : i7, 0, 0, str2, (i5 & 32) != 0 ? 0 : i6, (i5 & 64) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPerfPageLoadMetrics(long j, int i, int i2, int i3, int i4, String scene, int i5, int i6) {
        super(0);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJJIII = scene;
        this.LJJIIJ = i;
        this.LJJIIJZLJL = i2;
        this.LJJIIZ = i3;
        this.LJJIIZI = i4;
        this.LJJIJ = i5;
        this.LJJIJIIJI = i6;
        this.LJJIJIIJIL = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPerfPageLoadMetrics(int i, int i2, long j, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, String str, int i29, int i30, int i31, int i32, int i33, int i34) {
        int i35;
        super(i, j, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28);
        String str2 = str;
        if (0 != 0 && (true | false)) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C2394271IhK.LIZIZ);
        }
        this.LJJIII = (134217728 & i) == 0 ? "" : str2;
        if ((268435456 & i) == 0) {
            i35 = 0;
            this.LJJIIJ = 0;
        } else {
            i35 = 0;
            this.LJJIIJ = i29;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = i35;
        } else {
            this.LJJIIJZLJL = i30;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = i35;
        } else {
            this.LJJIIZ = i31;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = i35;
        } else {
            this.LJJIIZI = i32;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = i35;
        } else {
            this.LJJIJ = i33;
        }
        this.LJJIJIIJI = (i2 & 2) != 0 ? i34 : i35;
        this.LJJIJIIJIL = 0L;
    }
}
