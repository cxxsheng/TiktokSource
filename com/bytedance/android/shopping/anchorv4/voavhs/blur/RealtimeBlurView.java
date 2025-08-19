package com.bytedance.android.shopping.anchorv4.voavhs.blur;

import X.C0D6G;
import X.C0XNL;
import X.C337140D3l;
import X.InterfaceC336630D1m;
import X.ViewTreeObserverOnPreDrawListenerC344880DXf;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class RealtimeBlurView extends View {
    public static int p;
    public static final StopException q = new StopException();
    public float a;
    public int b;
    public float c;
    public InterfaceC336630D1m d;
    public boolean e;
    public Bitmap f;
    public Bitmap g;
    public Canvas h;
    public boolean i;
    public final Paint j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public View f7060m;
    public boolean n;
    public final ViewTreeObserverOnPreDrawListenerC344880DXf o;

    public static class StopException extends RuntimeException {
        public StopException() {
        }
    }

    public final void LIZ() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f = null;
        }
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.g = null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f7060m;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this.o);
        }
        LIZ();
        InterfaceC336630D1m interfaceC336630D1m = this.d;
        if (interfaceC336630D1m != null) {
            interfaceC336630D1m.release();
        }
        super.onDetachedFromWindow();
    }

    public View getActivityDecorView() {
        Context context = getContext();
        int i = 0;
        while (context != null && !(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
            i++;
            if (i >= 4) {
                break;
            }
        }
        if (context instanceof Activity) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        }
        return null;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (parent instanceof View) {
            this.f7060m = (View) parent;
        }
        View view = this.f7060m;
        boolean z = false;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), this.o);
            if (this.f7060m.getRootView() != getRootView()) {
                z = true;
            }
            this.n = z;
            if (z) {
                this.f7060m.postInvalidate();
                return;
            }
            return;
        }
        this.n = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.i) {
            if (p <= 0) {
                super.draw(canvas);
                return;
            }
            return;
        }
        throw q;
    }

    public void setBlurRadius(float f) {
        if (this.c != f) {
            this.c = f;
            this.e = true;
            invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.b != i) {
            this.b = i;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f) {
        if (f > 0.0f) {
            if (this.a != f) {
                this.a = f;
                this.e = true;
                LIZ();
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Downsample factor must be greater than 0.");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.g;
        int i = this.b;
        if (bitmap != null) {
            this.k.right = bitmap.getWidth();
            this.k.bottom = bitmap.getHeight();
            this.l.right = getWidth();
            this.l.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.k, this.l, (Paint) null);
        }
        this.j.setColor(i);
        canvas.drawRect(this.l, this.j);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.blu2.rea8", "com_bytedance_android_shopping_anchorv4_voavhs_blur_RealtimeBlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0DXf] */
    public RealtimeBlurView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new Rect();
        this.l = new Rect();
        this.o = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0DXf
            /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0133 A[Catch: StopException -> 0x0146, all -> 0x017a, TryCatch #1 {StopException -> 0x0146, blocks: (B:50:0x00f9, B:52:0x0133, B:53:0x013e), top: B:67:0x00f9, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0173  */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onPreDraw() {
                /*
                    Method dump skipped, instructions count: 394
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC344880DXf.onPreDraw():boolean");
            }
        };
        if (C337140D3l.LIZLLL()) {
            ThreadUtilKt.LIZIZ(new Function0<Unit>() { // from class: X.0D1n
                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    this.b.d = C0D6G.LIZ(context);
                    return null;
                }
            });
        } else {
            this.d = C0D6G.LIZ(context);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ac3, R.attr.__res_0x7f040ac4, R.attr.__res_0x7f040ac5});
        this.c = typedArrayObtainStyledAttributes.getDimension(0, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.a = typedArrayObtainStyledAttributes.getFloat(1, 4.0f);
        this.b = typedArrayObtainStyledAttributes.getColor(2, -1426063361);
        typedArrayObtainStyledAttributes.recycle();
        this.j = new Paint();
    }
}
