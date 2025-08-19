package com.ss.android.ugc.cut_ui_impl.process.clip.gesture;

import X.C2384931IHo;
import X.C2384941IHp;
import X.C2384961IHr;
import X.C2384991IHu;
import X.InterfaceC2384981IHt;
import X.InterfaceC2385001IHv;
import X.InterfaceC2385021IHx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class VideoEditorGestureLayout extends FrameLayout implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, InterfaceC2385021IHx, View.OnTouchListener {
    public InterfaceC2384981IHt a;
    public GestureDetectorCompat b;
    public C2384991IHu c;
    public C2384941IHp d;
    public C2384961IHr e;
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

    public final InterfaceC2384981IHt getMOnGestureListener() {
        return this.a;
    }

    public final void setMOnGestureListener(InterfaceC2384981IHt interfaceC2384981IHt) {
        this.a = interfaceC2384981IHt;
    }

    public final void setOnGestureListener(InterfaceC2384981IHt interfaceC2384981IHt) {
        this.a = interfaceC2384981IHt;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            interfaceC2384981IHt.onLongPress(e);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            Intrinsics.checkNotNull(interfaceC2384981IHt);
            interfaceC2384981IHt.LJ();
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
                    InterfaceC2384981IHt interfaceC2384981IHt = this.a;
                    Intrinsics.checkNotNull(interfaceC2384981IHt);
                    interfaceC2384981IHt.LIZLLL();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_ui_impl.process.clip.gesture.VideoEditorGestureLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC2385021IHx
    public final boolean LIZ(View view, C2384991IHu detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            Intrinsics.checkNotNull(interfaceC2384981IHt);
            boolean zLJIIJ = interfaceC2384981IHt.LJIIJ(detector);
            if (zLJIIJ) {
                detector.LIZIZ();
            }
            return zLJIIJ;
        }
        return false;
    }

    @Override // X.InterfaceC2385021IHx
    public final void LIZIZ(View view, C2384991IHu detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            interfaceC2384981IHt.LIZJ();
        }
    }

    @Override // X.InterfaceC2385021IHx
    public final boolean LIZJ(View view, C2384991IHu detector) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detector, "detector");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt == null) {
            return false;
        }
        interfaceC2384981IHt.LIZIZ();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1IHs] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IHn] */
    public VideoEditorGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r2 = new C2384931IHo() { // from class: X.1IHn
            @Override // X.C2384931IHo, X.InterfaceC2385011IHw
            public final boolean LIZIZ(C2384941IHp detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJII();
                    return true;
                }
                return true;
            }

            @Override // X.C2384931IHo, X.InterfaceC2385011IHw
            public final boolean LIZ(C2384941IHp detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                Math.atan2(detector.LJIIJ, detector.LJIIIZ);
                Math.atan2(detector.LJIIL, detector.LJIIJJI);
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJIIIIZZ();
                    return true;
                }
                return true;
            }

            @Override // X.C2384931IHo, X.InterfaceC2385011IHw
            public final void LIZJ(C2384941IHp detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                Math.atan2(detector.LJIIJ, detector.LJIIIZ);
                Math.atan2(detector.LJIIL, detector.LJIIJJI);
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJIIIZ();
                }
            }
        };
        ?? r1 = new InterfaceC2385001IHv() { // from class: X.1IHs
            @Override // X.InterfaceC2385001IHv
            public final void LJI(C2384961IHr detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJI(detector);
                }
            }

            @Override // X.InterfaceC2385001IHv
            public final void LJIIIIZZ(C2384961IHr detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.onMoveEnd();
                }
            }

            @Override // X.InterfaceC2385001IHv
            public final void LJII(C2384961IHr detector, float f, float f2) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (this.LIZ.getMOnGestureListener() != null) {
                    InterfaceC2384981IHt mOnGestureListener = this.LIZ.getMOnGestureListener();
                    Intrinsics.checkNotNull(mOnGestureListener);
                    mOnGestureListener.LJFF();
                }
            }
        };
        this.d = new C2384941IHp(context, r2);
        this.e = new C2384961IHr(context, r1);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, this);
        this.b = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(this);
        this.c = new C2384991IHu(this);
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.f = scaledDoubleTapSlop * scaledDoubleTapSlop;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        new LinkedHashMap();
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
                        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
                        Intrinsics.checkNotNull(interfaceC2384981IHt);
                        interfaceC2384981IHt.onPointerUp();
                    }
                    return false;
                }
                InterfaceC2384981IHt interfaceC2384981IHt2 = this.a;
                Intrinsics.checkNotNull(interfaceC2384981IHt2);
                interfaceC2384981IHt2.onPointerDown();
                return false;
            }
            InterfaceC2384981IHt interfaceC2384981IHt3 = this.a;
            Intrinsics.checkNotNull(interfaceC2384981IHt3);
            interfaceC2384981IHt3.onUp(motionEvent);
            return false;
        }
        InterfaceC2384981IHt interfaceC2384981IHt4 = this.a;
        Intrinsics.checkNotNull(interfaceC2384981IHt4);
        interfaceC2384981IHt4.onDown(motionEvent);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            Intrinsics.checkNotNull(interfaceC2384981IHt);
            interfaceC2384981IHt.onFling();
            return false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        InterfaceC2384981IHt interfaceC2384981IHt = this.a;
        if (interfaceC2384981IHt != null) {
            Intrinsics.checkNotNull(interfaceC2384981IHt);
            interfaceC2384981IHt.LIZ();
            return true;
        }
        return false;
    }
}
