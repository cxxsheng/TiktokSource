package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.gesture;

import X.C1II0;
import X.C1II2;
import X.C1II5;
import X.C1II7;
import X.C1II9;
import X.C1IIA;
import X.C2385041IHz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class VideoEditorGestureLayout extends FrameLayout implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, C1II9, View.OnTouchListener {
    public C1II5 a;
    public GestureDetectorCompat b;
    public C2385041IHz c;
    public C1II2 d;
    public C1II0 e;
    public float f;
    public float g;
    public float h;
    public boolean i;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public final C1II5 getMOnGestureListener() {
        return this.a;
    }

    public final void setMOnGestureListener(C1II5 c1ii5) {
        this.a = c1ii5;
    }

    public final void setOnGestureListener(C1II5 c1ii5) {
        this.a = c1ii5;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            c1ii5.onLongPress(e);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            Intrinsics.checkNotNull(c1ii5);
            c1ii5.LJ();
            return false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.g = e.getX();
        this.h = e.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getAction() == 1) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int i = measuredWidth / 10;
            int i2 = measuredHeight / 10;
            if (this.a == null) {
                return false;
            }
            float x = e.getX() - this.g;
            float y = e.getY() - this.h;
            if ((x * x) + (y * y) >= this.f) {
                return false;
            }
            float f = i;
            if (e.getX() >= f && measuredWidth - e.getX() >= f) {
                float f2 = i2;
                if (e.getY() >= f2 && measuredHeight - e.getY() >= f2) {
                    C1II5 c1ii5 = this.a;
                    Intrinsics.checkNotNull(c1ii5);
                    c1ii5.LIZLLL();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0134  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.gesture.VideoEditorGestureLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C1II9
    public final void LIZ(View view, C2385041IHz detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            c1ii5.LIZJ();
        }
    }

    @Override // X.C1II9
    public final boolean LIZIZ(View view, C2385041IHz detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            Intrinsics.checkNotNull(c1ii5);
            boolean zLJIIJ = c1ii5.LJIIJ(detector);
            if (zLJIIJ) {
                detector.LIZIZ();
            }
            return zLJIIJ;
        }
        return false;
    }

    @Override // X.C1II9
    public final boolean LIZJ(View view, C2385041IHz detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            c1ii5.LIZIZ();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1II6] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1II4] */
    public VideoEditorGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r2 = new C1IIA() { // from class: X.1II4
            @Override // X.C1IIA, X.C1II8
            public final boolean LIZIZ(C1II2 detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJII();
                    return true;
                }
                return true;
            }

            @Override // X.C1IIA, X.C1II8
            public final boolean LIZ(C1II2 detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                Math.atan2(detector.LJIIJ, detector.LJIIIZ);
                Math.atan2(detector.LJIIL, detector.LJIIJJI);
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJIIIIZZ();
                    return true;
                }
                return true;
            }

            @Override // X.C1IIA, X.C1II8
            public final void LIZJ(C1II2 detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                Math.atan2(detector.LJIIJ, detector.LJIIIZ);
                Math.atan2(detector.LJIIL, detector.LJIIJJI);
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJIIIZ();
                }
            }
        };
        ?? r1 = new C1II7() { // from class: X.1II6
            @Override // X.C1II7
            public final void LJI(C1II0 detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJI(detector);
                }
            }

            @Override // X.C1II7
            public final void LJIIIIZZ(C1II0 detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.onMoveEnd();
                }
            }

            @Override // X.C1II7
            public final void LJII(C1II0 detector, float f, float f2) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    C1II5 mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJFF();
                }
            }
        };
        this.d = new C1II2(context, r2);
        this.e = new C1II0(context, r1);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, this);
        this.b = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(this);
        this.c = new C2385041IHz(this);
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.f = scaledDoubleTapSlop * scaledDoubleTapSlop;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (this.a == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 5) {
                    if (action == 6) {
                        C1II5 c1ii5 = this.a;
                        Intrinsics.checkNotNull(c1ii5);
                        c1ii5.onPointerUp();
                    }
                    return false;
                }
                C1II5 c1ii52 = this.a;
                Intrinsics.checkNotNull(c1ii52);
                c1ii52.onPointerDown();
                return false;
            }
            C1II5 c1ii53 = this.a;
            Intrinsics.checkNotNull(c1ii53);
            c1ii53.onUp(motionEvent);
            return false;
        }
        C1II5 c1ii54 = this.a;
        Intrinsics.checkNotNull(c1ii54);
        c1ii54.onDown(motionEvent);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        C1II5 c1ii5 = this.a;
        if (c1ii5 != null) {
            Intrinsics.checkNotNull(c1ii5);
            c1ii5.onFling();
            return false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        C1II5 c1ii5;
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null || (c1ii5 = this.a) == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1ii5);
        c1ii5.LIZ();
        return true;
    }
}
