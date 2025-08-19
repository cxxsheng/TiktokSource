package com.bytedance.android.livesdk.player.surfacecontrol;

import X.C622102Oa;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import com.bytedance.common.utility.reflect.ReflectUtils;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SurfaceControlCompat {
    public final SurfaceControl LIZ;

    public static final class Transaction {
        public static final Lazy<Method> LIZIZ = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setFrameRate$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setFrameRate$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                Class cls = Integer.TYPE;
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setFrameRate", new Class[]{SurfaceControl.class, Float.TYPE, cls, cls});
            }
        });
        public static final Lazy<Method> LIZJ = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setPosition$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setPosition$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                Class cls = Float.TYPE;
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setPosition", new Class[]{SurfaceControl.class, cls, cls});
            }
        });
        public static final Lazy<Method> LIZLLL = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setScale$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setScale$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                Class cls = Float.TYPE;
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setScale", new Class[]{SurfaceControl.class, cls, cls});
            }
        });
        public static final Lazy<Method> LJ = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$show$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$show$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "show", new Class[]{SurfaceControl.class});
            }
        });
        public static final Lazy<Method> LJFF = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$hide$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$hide$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "hide", new Class[]{SurfaceControl.class});
            }
        });
        public static final Lazy<Method> LJI = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setCrop$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setCrop$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setCrop", new Class[]{SurfaceControl.class, Rect.class});
            }
        });
        public static final Lazy<Method> LJII = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setBuffer$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setBuffer$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setBuffer", new Class[]{SurfaceControl.class, HardwareBuffer.class});
            }
        });
        public static final Lazy<Method> LJIIIIZZ = LazyKt__LazyJVMKt.lazy((SurfaceControlCompat$Transaction$Companion$setDataSpace$2) new Function0<Method>() { // from class: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat$Transaction$Companion$setDataSpace$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() {
                return ReflectUtils.getMethod(SurfaceControl.Transaction.class, "setDataSpace", new Class[]{SurfaceControl.class, Integer.TYPE});
            }
        });
        public final SurfaceControl.Transaction LIZ = new SurfaceControl.Transaction();

        public final void LIZ() {
            this.LIZ.apply();
        }

        public final void LIZIZ(SurfaceControlCompat surfaceControl, SurfaceControl surfaceControl2) {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                this.LIZ.reparent(surfaceControl.LIZ, surfaceControl2);
            }
        }

        public final void LJI(SurfaceControlCompat surfaceControl, boolean z) {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                this.LIZ.setVisibility(surfaceControl.LIZ, z);
            }
        }

        public final void LIZJ(SurfaceControlCompat surfaceControl, HardwareBuffer hardwareBuffer) throws SecurityException {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                Method value = LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "access$getSetBuffer(...)");
                C622102Oa.LIZ(this.LIZ, value, new Object[]{surfaceControl.LIZ, hardwareBuffer});
            }
        }

        public final void LJ(SurfaceControlCompat surfaceControl, int i) throws SecurityException {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                Method value = LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "access$getSetDataSpace(...)");
                C622102Oa.LIZ(this.LIZ, value, new Object[]{surfaceControl.LIZ, Integer.valueOf(i)});
            }
        }

        public final void LIZLLL(SurfaceControlCompat surfaceControl, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                this.LIZ.setBufferSize(surfaceControl.LIZ, i, i2);
            }
        }

        public final void LJFF(SurfaceControlCompat surfaceControl, float f, float f2) throws SecurityException {
            Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
            if (surfaceControl.LIZ.isValid()) {
                Method value = LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "access$getSetScale(...)");
                C622102Oa.LIZ(this.LIZ, value, new Object[]{surfaceControl.LIZ, Float.valueOf(f), Float.valueOf(f2)});
            }
        }
    }

    public SurfaceControlCompat(SurfaceControl.Builder build) {
        Intrinsics.checkNotNullParameter(build, "build");
        SurfaceControl surfaceControlBuild = build.build();
        Intrinsics.checkNotNullExpressionValue(surfaceControlBuild, "build(...)");
        this.LIZ = surfaceControlBuild;
    }
}
