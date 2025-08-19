package com.bytedance.ies.ugc.aweme.fmp.core;

import android.view.View;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public interface FmpCallback {

    /* loaded from: classes17.dex */
    public static final class DefaultImpls {
        public static boolean canStartCalculate(FmpCallback fmpCallback) {
            return true;
        }

        public static String getViewGroupName(FmpCallback fmpCallback, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return null;
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
        public static boolean isViewValid(FmpCallback fmpCallback, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return true;
        }

        public static boolean needCalculateCardFmp(FmpCallback fmpCallback, View targetCard) {
            Intrinsics.checkNotNullParameter(targetCard, "targetCard");
            return false;
        }

        public static void onCalculateLayoutChange(FmpCallback fmpCallback, long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
        }

        public static void onCalculateLayoutChange(FmpCallback fmpCallback, long j, long j2, byte[] widthResult, byte[] heightResult, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
            Intrinsics.checkNotNullParameter(widthResult, "widthResult");
            Intrinsics.checkNotNullParameter(heightResult, "heightResult");
        }

        public static void onCardStateChange(FmpCallback fmpCallback, View view, boolean z, boolean z2, long j, long j2) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void onFmpResult(FmpCallback fmpCallback, Type type, long j, long j2, Metrics metrics) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(metrics, "metrics");
        }
    }

    public enum Type {
        Normal,
        Touch,
        Timeout
    }

    boolean canStartCalculate();

    String getViewGroupName(View view);

    @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
    boolean isViewValid(View view);

    boolean needCalculateCardFmp(View view);

    void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z);

    void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult);

    void onCardStateChange(View view, boolean z, boolean z2, long j, long j2);

    void onFmpResult(Type type, long j, long j2, Metrics metrics);

    /* loaded from: classes17.dex */
    public static final class Metrics {
        public final long LIZ;
        public final long LIZIZ;
        public final long LIZJ;

        public final Object[] LIZ() {
            return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Metrics) {
                return CheckNpe.checkEqual(((Metrics) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("FmpCallback$Metrics:%s,%s,%s", LIZ());
        }

        public Metrics(long j, long j2, long j3) {
            this.LIZ = j;
            this.LIZIZ = j2;
            this.LIZJ = j3;
        }
    }
}
