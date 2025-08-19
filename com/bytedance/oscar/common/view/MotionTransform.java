package com.bytedance.oscar.common.view;

import X.C0G0J;
import X.C0WE2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class MotionTransform {
    public static final /* synthetic */ KProperty[] LJIIIZ;
    public boolean LIZ;
    public final Matrix LIZIZ;
    public final Matrix LIZJ;
    public final Matrix LIZLLL;
    public final Lazy LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MotionTransform.class), "scale", "getScale()F");
        Reflection.property1(propertyReference1Impl);
        LJIIIZ = new KProperty[]{propertyReference1Impl};
    }

    public final float LIZ() {
        Lazy lazy = this.LJ;
        KProperty[] kPropertyArr = LJIIIZ;
        return ((Number) lazy.getValue()).floatValue();
    }

    public final boolean LIZIZ() {
        int i = this.LJFF;
        int i2 = this.LJII;
        if (i != i2 || this.LJI != this.LJIIIIZZ) {
            if (i == this.LJIIIIZZ && this.LJI == i2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public MotionTransform(int i, int i2, int i3, int i4, final float f) {
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        Matrix matrix = new Matrix();
        this.LIZIZ = matrix;
        Matrix matrix2 = new Matrix();
        this.LIZJ = matrix2;
        this.LIZLLL = new Matrix();
        this.LJ = C0G0J.LIZ(new Function0<Float>() { // from class: com.bytedance.oscar.common.view.MotionTransform$scale$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                Resources resources;
                Context context = C0WE2.LIZIZ;
                if (context != null) {
                    resources = context.getResources();
                    if (resources == null) {
                    }
                    return Float.valueOf(resources.getDisplayMetrics().density / f);
                }
                resources = null;
                Intrinsics.throwNpe();
                return Float.valueOf(resources.getDisplayMetrics().density / f);
            }
        });
        if (!LIZIZ()) {
            matrix.postScale(LIZ(), LIZ(), 0.0f, 0.0f);
            matrix2.postScale(LIZ(), LIZ(), 0.0f, 0.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widthScale:");
            sb.append(LIZ());
            LLog.LIZIZ("MotionTransform", StringBuilderCache.release(sb), new Object[0]);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("heightScale:");
            sb2.append(LIZ());
            LLog.LIZIZ("MotionTransform", StringBuilderCache.release(sb2), new Object[0]);
        }
    }
}
