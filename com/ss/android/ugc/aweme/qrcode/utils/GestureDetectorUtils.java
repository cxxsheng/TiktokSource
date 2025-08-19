package com.ss.android.ugc.aweme.qrcode.utils;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GestureDetectorUtils {
    public final Context LIZ;
    public float LIZIZ;
    public GestureDetector LIZJ;
    public ScaleGestureDetector LIZLLL;
    public GestureDetector LJ;

    public GestureDetectorUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 1.0f;
    }

    public final void LIZ(MotionEvent motionEvent, final Function1<? super Float, Unit> zoomDelta, final Function2<? super Float, ? super Float, Unit> singleTapUp) {
        Intrinsics.checkNotNullParameter(zoomDelta, "zoomDelta");
        Intrinsics.checkNotNullParameter(singleTapUp, "singleTapUp");
        GestureDetector gestureDetector = this.LIZJ;
        if (gestureDetector != null) {
            Intrinsics.checkNotNull(motionEvent);
            gestureDetector.onTouchEvent(motionEvent);
        } else {
            final Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils$processEvent$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    zoomDelta.invoke(Float.valueOf(f.floatValue()));
                    return Unit.INSTANCE;
                }
            };
            this.LIZJ = new GestureDetector(this.LIZ, new GestureDetector.SimpleOnGestureListener() { // from class: X.0WRq
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public final boolean onDoubleTap(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (this.a.LIZIZ > 1.0f) {
                        while (true) {
                            GestureDetectorUtils gestureDetectorUtils = this.a;
                            float f = gestureDetectorUtils.LIZIZ;
                            if (f > 1.0f) {
                                float f2 = f - 0.03f;
                                gestureDetectorUtils.LIZIZ = f2;
                                function1.invoke(Float.valueOf(f2));
                            } else {
                                return false;
                            }
                        }
                    } else {
                        while (true) {
                            GestureDetectorUtils gestureDetectorUtils2 = this.a;
                            float f3 = gestureDetectorUtils2.LIZIZ;
                            if (f3 < 3.0f) {
                                float f4 = f3 + 0.03f;
                                gestureDetectorUtils2.LIZIZ = f4;
                                function1.invoke(Float.valueOf(f4));
                            } else {
                                return false;
                            }
                        }
                    }
                }
            });
        }
        GestureDetector gestureDetector2 = this.LJ;
        if (gestureDetector2 != null) {
            Intrinsics.checkNotNull(motionEvent);
            gestureDetector2.onTouchEvent(motionEvent);
        } else {
            final Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils$processEvent$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                    singleTapUp.invoke(Float.valueOf(f.floatValue()), Float.valueOf(f2.floatValue()));
                    return Unit.INSTANCE;
                }
            };
            this.LJ = new GestureDetector(this.LIZ, new GestureDetector.OnGestureListener() { // from class: X.0WUR
                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent2, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent2, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    return false;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onShowPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ScreenUtils.getScreenWidth(this.a.LIZ);
                    ScreenUtils.getScreenHeight(this.a.LIZ);
                    function2.invoke(Float.valueOf(e.getX()), Float.valueOf(e.getY()));
                    return true;
                }
            });
        }
        ScaleGestureDetector scaleGestureDetector = this.LIZLLL;
        if (scaleGestureDetector != null) {
            Intrinsics.checkNotNull(motionEvent);
            scaleGestureDetector.onTouchEvent(motionEvent);
        } else {
            final Function1<Float, Unit> function12 = new Function1<Float, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils$processEvent$6$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    zoomDelta.invoke(Float.valueOf(f.floatValue()));
                    return Unit.INSTANCE;
                }
            };
            this.LIZLLL = new ScaleGestureDetector(this.LIZ, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0WUS
                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public final boolean onScaleBegin(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    return true;
                }

                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public final void onScaleEnd(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onScale(android.view.ScaleGestureDetector r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "detector"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        float r0 = r6.getScaleFactor()
                        r4 = 1065353216(0x3f800000, float:1.0)
                        int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                        r3 = 1028443341(0x3d4ccccd, float:0.05)
                        if (r0 < 0) goto L2e
                        com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils r2 = r5.a
                        float r1 = r2.LIZIZ
                        r0 = 1077936128(0x40400000, float:3.0)
                        int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                        if (r0 > 0) goto L2e
                        float r1 = r1 + r3
                        r2.LIZIZ = r1
                    L1f:
                        kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r1 = r2
                        com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils r0 = r5.a
                        float r0 = r0.LIZIZ
                        java.lang.Float r0 = java.lang.Float.valueOf(r0)
                        r1.invoke(r0)
                        r0 = 0
                        return r0
                    L2e:
                        com.ss.android.ugc.aweme.qrcode.utils.GestureDetectorUtils r2 = r5.a
                        float r1 = r2.LIZIZ
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 < 0) goto L1f
                        float r1 = r1 - r3
                        r2.LIZIZ = r1
                        goto L1f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0WUS.onScale(android.view.ScaleGestureDetector):boolean");
                }
            });
        }
    }
}
