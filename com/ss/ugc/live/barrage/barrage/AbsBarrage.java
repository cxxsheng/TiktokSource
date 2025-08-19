package com.ss.ugc.live.barrage.barrage;

import X.C07T3;
import X.C1607110roY;
import X.C1607160rod;
import X.C1607170roe;
import X.C1607200roh;
import X.RunnableC1607180rof;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public abstract class AbsBarrage {
    public static final /* synthetic */ KProperty[] LJIILIIL;
    public static float LJIILJJIL;
    public static final C1607200roh LJIILL;
    public final Lazy LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public C07T3 LIZLLL;
    public boolean LJ;
    public final RectF LJFF;
    public volatile State LJI;
    public float LJII;
    public float LJIIIIZZ;
    public final long LJIIIZ;
    public boolean LJIIJ;
    public final RunnableC1607180rof LJIIJJI;
    public final C1607110roY LJIIL;

    public enum State {
        CREATED,
        ADDED,
        PREPARING,
        VISIBLE,
        HIDDEN
    }

    public abstract Bitmap LJII();

    public final Paint LJIIIIZZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LJIILIIL;
        return (Paint) lazy.getValue();
    }

    public void LJIIIZ() {
    }

    public AbsBarrage() {
        this(new C1607110roY(0, 0, null, 31));
    }

    public final void LJIIL() {
        LJIILJJIL = 1.0f;
        LJIIIIZZ().setAlpha(this.LJIIL.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0roh] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsBarrage.class), "paint", "getPaint()Landroid/graphics/Paint;");
        Reflection.property1(propertyReference1Impl);
        LJIILIIL = new KProperty[]{propertyReference1Impl};
        LJIILL = new Object() { // from class: X.0roh
        };
        LJIILJJIL = 1.0f;
    }

    public void LJIIJ() {
        if (LJII() != null) {
            LJIILJJIL(r1.getWidth() + (this.LJIIL.LIZIZ * 2), r1.getHeight() + (this.LJIIL.LIZJ * 2));
        }
        this.LIZIZ = true;
    }

    public final void LJIILIIL(float f) {
        LJIILJJIL = f;
        LJIIIIZZ().setAlpha((int) (LJIILJJIL * this.LJIIL.LIZ));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rof] */
    public AbsBarrage(C1607110roY c1607110roY) {
        this.LJIIL = c1607110roY;
        this.LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS863S0100000_32(this, 388));
        this.LIZJ = -1;
        this.LJFF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.LJI = State.CREATED;
        this.LJIIIZ = 500L;
        this.LJIIJJI = new Runnable() { // from class: X.0rof
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsBarrage absBarrage = this.a;
                absBarrage.LJIIJ = true;
                C07T3 c07t3 = absBarrage.LIZLLL;
            }
        };
    }

    public void LJI(Canvas canvas) {
        Bitmap bitmapLJII = LJII();
        if (bitmapLJII != null && this.LJI == State.VISIBLE && !bitmapLJII.isRecycled()) {
            RectF rectF = this.LJFF;
            float f = rectF.left;
            C1607110roY c1607110roY = this.LJIIL;
            canvas.drawBitmap(bitmapLJII, f + c1607110roY.LIZIZ, rectF.top + c1607110roY.LIZJ, LJIIIIZZ());
        }
    }

    public final void LJIILL(State state) {
        State state2 = this.LJI;
        this.LJI = state;
        if (state2 != state) {
            if (state2.compareTo(state) < 0) {
                int i = C1607160rod.LIZ[state.ordinal()];
                if (i != 1) {
                    if (i != 3) {
                        if (i == 5) {
                            LJIIIZ();
                            return;
                        }
                        return;
                    }
                    LJIIJ();
                    return;
                }
                throw new IllegalStateException("Shouldn't set state to CREATED.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Wrong state! Prev: ");
            sb.append(state2);
            sb.append(", Target: ");
            sb.append(state);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    public final void LJIILJJIL(float f, float f2) {
        RectF rectF = this.LJFF;
        float f3 = rectF.left + f;
        C1607110roY c1607110roY = this.LJIIL;
        rectF.right = f3 + (c1607110roY.LIZIZ * 2);
        rectF.bottom = rectF.top + f2 + (c1607110roY.LIZJ * 2);
    }

    public final boolean LJIIJJI(MotionEvent motionEvent, View view) {
        C07T3 c07t3;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                    TimonTransmit.android_view_View_removeCallbacks(view, this.LJIIJJI);
                    this.LJIIJ = false;
                } else {
                    float f = 10;
                    if (Math.abs(motionEvent.getX() - this.LJII) > f || Math.abs(motionEvent.getY() - this.LJIIIIZZ) > f) {
                        TimonTransmit.android_view_View_removeCallbacks(view, this.LJIIJJI);
                    }
                }
            } else {
                if (!this.LJIIJ && (c07t3 = this.LIZLLL) != null) {
                    float f2 = this.LJII;
                    float f3 = this.LJIIIIZZ;
                    C1607170roe c1607170roe = (C1607170roe) c07t3;
                    View view2 = c1607170roe.LIZ;
                    if (view2 != null && c1607170roe.LIZJ) {
                        c1607170roe.LIZJ = false;
                        TimonTransmit.android_view_View_postDelayed(view2, c1607170roe.LIZLLL, 800L);
                        c1607170roe.LIZIZ.invoke(this, new PointF(f2, f3));
                    }
                }
                TimonTransmit.android_view_View_removeCallbacks(view, this.LJIIJJI);
                this.LJIIJ = false;
            }
        } else {
            this.LJII = motionEvent.getX();
            this.LJIIIIZZ = motionEvent.getY();
            this.LJIIJ = false;
            TimonTransmit.android_view_View_postDelayed(view, this.LJIIJJI, this.LJIIIZ);
        }
        return true;
    }
}
