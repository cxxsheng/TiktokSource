package com.ss.ugc.android.editor.base.view;

import X.C0SU7;
import X.C0SW2;
import X.C0XNL;
import X.InterfaceC726340SUj;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.base.view.ChangeSpeedView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ChangeSpeedView extends View {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final Bitmap G;
    public final Rect H;
    public final RectF I;

    /* renamed from: J, reason: collision with root package name */
    public final float f14127J;
    public final boolean K;
    public boolean L;
    public InterfaceC726340SUj M;
    public final int a;
    public Animator b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public float g;
    public final Rect h;
    public final int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f14128m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14129t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public static int LIZ(int i) {
        if (10 > i) {
            return 10;
        }
        if (i < 201) {
            return i;
        }
        if (200 > i) {
            return i < 10 ? 10 : 10000;
        }
        if (i < 301) {
            return ((i - 200) * 3) + CameraPositionSearchWaitTime.DEFAULT;
        }
        if (i < 401) {
            return ((i - 300) * 5) + LivePhotoEditExperiments.DEFAULT;
        }
        if (i < 501) {
            return ((i - 400) * 90) + 1000;
        }
        return 10000;
    }

    public static /* synthetic */ void getEaseOut$annotations() {
    }

    public final boolean getEnableSliding() {
        return this.L;
    }

    public final float getHandleCenterRelativeY() {
        return this.l;
    }

    public final Boolean getSlideAble() {
        return this.s;
    }

    public final float getHandleRadius() {
        return this.F + this.D;
    }

    private final Interpolator getEaseOut() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.54f, 0.0f, 0.94f, 0.74f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }

    public final Bitmap getSelectBitmap() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(this.E);
        gradientDrawable.setStroke(this.D, this.C);
        int iLIZ = (this.D + this.F) * 2;
        if (iLIZ <= 0) {
            iLIZ = C0SW2.LIZ(15.0f);
        }
        gradientDrawable.setSize(iLIZ, iLIZ);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZ, iLIZ, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        gradientDrawable.setBounds(0, 0, iLIZ, iLIZ);
        gradientDrawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void setEnableSliding(boolean z) {
        this.L = z;
    }

    public final void setOnSliderChangeListener(InterfaceC726340SUj interfaceC726340SUj) {
        this.M = interfaceC726340SUj;
    }

    public final void setSlideAble(Boolean bool) {
        this.s = bool;
    }

    public final int LIZIZ(float f) {
        int i;
        boolean z = this.p;
        if (z) {
            i = 10;
        } else {
            i = 20;
        }
        float f2 = this.j;
        float f3 = i;
        float f4 = this.f14128m;
        float f5 = (f3 * f4) + f2;
        if (f <= this.k && f5 <= f) {
            return (int) Math.ceil((f - f2) / f4);
        }
        if (f < f2 + (f3 * f4)) {
            return i;
        }
        if (z) {
            return LivePhotoEditExperiments.DEFAULT;
        }
        return 400;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC726340SUj interfaceC726340SUj;
        InterfaceC726340SUj interfaceC726340SUj2;
        boolean z = false;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.q) {
                                this.q = false;
                                if ((Intrinsics.areEqual(this.s, Boolean.TRUE) || this.f14129t) && (interfaceC726340SUj2 = this.M) != null) {
                                    interfaceC726340SUj2.LIZ(this.o);
                                }
                            }
                            this.r = false;
                        }
                    } else if (this.q) {
                        this.d.setAlpha(255);
                        LIZJ(motionEvent.getX(), 2);
                        if (Intrinsics.areEqual(this.s, Boolean.TRUE)) {
                            this.f14129t = true;
                        }
                    }
                } else if (this.q) {
                    this.q = false;
                    if ((Intrinsics.areEqual(this.s, Boolean.TRUE) || this.f14129t) && (interfaceC726340SUj = this.M) != null) {
                        interfaceC726340SUj.LIZ(this.o);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 16));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0SUg
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.d.setAlpha(255);
                            this.a.invalidate();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ChangeSpeedView changeSpeedView = this.a;
                            changeSpeedView.r = false;
                            changeSpeedView.d.setAlpha(0);
                            this.a.invalidate();
                        }
                    });
                    valueAnimatorOfFloat.setInterpolator(getEaseOut());
                    valueAnimatorOfFloat.setDuration(2000L);
                    valueAnimatorOfFloat.start();
                    this.b = valueAnimatorOfFloat;
                }
            } else if (this.L) {
                this.f14129t = false;
                this.d.setAlpha(255);
                Animator animator = this.b;
                if (animator != null) {
                    animator.cancel();
                }
                int iLIZIZ = LIZIZ(motionEvent.getX());
                if (this.p) {
                    iLIZIZ = LIZ(iLIZIZ);
                }
                InterfaceC726340SUj interfaceC726340SUj3 = this.M;
                if (interfaceC726340SUj3 != null) {
                    interfaceC726340SUj3.LJIJ();
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = this.l;
                float f2 = this.j;
                if (x <= this.k && f2 <= x) {
                    float f3 = this.f14127J;
                    float f4 = this.i;
                    float f5 = (f - f3) - f4;
                    if (y <= f + f3 + f4 && f5 <= y) {
                        if (LIZJ(motionEvent.getX(), 0)) {
                            this.q = true;
                            this.r = true;
                            InterfaceC726340SUj interfaceC726340SUj4 = this.M;
                            if (interfaceC726340SUj4 != null) {
                                interfaceC726340SUj4.LIZIZ(this.j + (this.f14128m * this.n), 0, iLIZIZ);
                            }
                        }
                    }
                }
            } else {
                C0SU7.LIZJ("当前片段不可调整");
                z = true;
            }
            invalidate();
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.ChangeSpeedView", "com_ss_ugc_android_editor_base_view_ChangeSpeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0184  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r26) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.ChangeSpeedView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.ugc.android.editor.base.view.ChangeSpeedView r3, int r4) {
        /*
            r0 = 1
            r3.p = r0
            r3.o = r4
            r2 = 10
            if (r2 > r4) goto L42
            r0 = 201(0xc9, float:2.82E-43)
            if (r4 < r0) goto L1a
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r4) goto L40
            r0 = 501(0x1f5, float:7.02E-43)
            if (r4 >= r0) goto L2a
            int r0 = r4 + (-200)
            int r4 = r0 / 3
            int r4 = r4 + r1
        L1a:
            r3.n = r4
            float r1 = r3.k
            float r0 = r3.j
            float r1 = r1 - r0
            r0 = 1140457472(0x43fa0000, float:500.0)
            float r1 = r1 / r0
            r3.f14128m = r1
            r3.invalidate()
            return
        L2a:
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r4 >= r0) goto L35
            int r0 = r4 + (-500)
            int r0 = r0 / 5
            int r4 = r0 + 300
            goto L1a
        L35:
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r4 >= r0) goto L45
            int r0 = r4 + (-1000)
            int r0 = r0 / 90
            int r4 = r0 + 400
            goto L1a
        L40:
            if (r4 >= r2) goto L45
        L42:
            r4 = 10
            goto L1a
        L45:
            r4 = 500(0x1f4, float:7.0E-43)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.ChangeSpeedView.LIZLLL(com.ss.ugc.android.editor.base.view.ChangeSpeedView, int):void");
    }

    public final boolean LIZJ(float f, int i) {
        int iLIZ;
        InterfaceC726340SUj interfaceC726340SUj;
        int iLIZIZ = LIZIZ(f);
        if (this.p) {
            iLIZ = LIZ(iLIZIZ);
        } else {
            iLIZ = iLIZIZ;
        }
        this.o = iLIZ;
        if (this.n != iLIZIZ) {
            InterfaceC726340SUj interfaceC726340SUj2 = this.M;
            if (interfaceC726340SUj2 != null) {
                interfaceC726340SUj2.LIZJ();
            }
            this.n = iLIZIZ;
            InterfaceC726340SUj interfaceC726340SUj3 = this.M;
            if (interfaceC726340SUj3 != null) {
                interfaceC726340SUj3.onChange();
            }
            if (i == 2 && (interfaceC726340SUj = this.M) != null) {
                interfaceC726340SUj.LIZIZ(this.j + (this.f14128m * this.n), 2, this.o);
            }
            this.s = Boolean.TRUE;
        }
        Boolean bool = this.s;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r10)
            r8 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L9b
            if (r0 == 0) goto L8c
            if (r0 == r3) goto L9b
            r5 = 0
        L10:
            int r4 = android.view.View.MeasureSpec.getSize(r11)
            android.graphics.Paint r7 = r9.d
            android.graphics.Rect r6 = r9.h
            java.lang.String r1 = "100x"
            r0 = 4
            r7.getTextBounds(r1, r8, r0, r6)
            float r1 = r9.f14127J
            android.graphics.Rect r0 = r9.h
            int r0 = r0.height()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = r9.a
            float r0 = (float) r0
            float r1 = r1 + r0
            r0 = 2
            float r0 = (float) r0
            float r1 = r1 * r0
            int r1 = (int) r1
            int r0 = r9.getPaddingTop()
            int r1 = r1 + r0
            int r0 = r9.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = android.view.View.MeasureSpec.getMode(r11)
            if (r0 == r2) goto L87
            if (r0 == r3) goto L43
            r4 = r1
        L43:
            r9.setMeasuredDimension(r5, r4)
            float r2 = r9.f14127J
            android.graphics.Rect r0 = r9.h
            int r1 = r0.right
            int r0 = r0.left
            int r1 = r1 - r0
            float r0 = (float) r1
            r3 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r3
            float r2 = java.lang.Math.max(r2, r0)
            int r0 = r9.getPaddingLeft()
            float r0 = (float) r0
            float r0 = r0 + r2
            r9.j = r0
            int r1 = r9.getMeasuredWidth()
            int r0 = r9.getPaddingRight()
            int r1 = r1 - r0
            float r0 = (float) r1
            float r0 = r0 - r2
            r9.k = r0
            int r0 = r9.getMeasuredHeight()
            float r0 = (float) r0
            float r0 = r0 / r3
            r9.l = r0
            float r1 = r9.k
            float r0 = r9.j
            float r1 = r1 - r0
            boolean r0 = r9.p
            if (r0 == 0) goto L84
            r0 = 500(0x1f4, float:7.0E-43)
        L7f:
            float r0 = (float) r0
            float r1 = r1 / r0
            r9.f14128m = r1
            return
        L84:
            r0 = 400(0x190, float:5.6E-43)
            goto L7f
        L87:
            int r4 = java.lang.Math.min(r1, r4)
            goto L43
        L8c:
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r5 = X.C0SW2.LIZIZ(r1)
            goto L10
        L9b:
            int r5 = android.view.View.MeasureSpec.getSize(r10)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.base.view.ChangeSpeedView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeSpeedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C0SW2.LIZ(12.5f);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.d = paint3;
        Paint paint4 = new Paint(1);
        this.e = paint4;
        Paint paint5 = new Paint(1);
        this.f = paint5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF");
        this.g = C0SW2.LIZ(12.0f);
        this.h = new Rect();
        this.i = C0SW2.LIZ(10.0f);
        this.f14128m = 1.0f;
        this.n = 10;
        this.o = 10;
        this.p = true;
        this.s = Boolean.TRUE;
        this.u = C0SW2.LIZ(6.0f);
        this.v = C0SW2.LIZ(11.0f);
        this.w = C0SW2.LIZ(1.0f);
        this.x = C0SW2.LIZ(1.0f);
        C0SW2.LIZ(1.0f);
        this.y = C0SW2.LIZ(25.0f);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7FFFFFFF");
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D8D8D8");
        this.B = 9;
        this.C = -1;
        this.D = C0SW2.LIZ(3.0f);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#181718");
        this.F = C0SW2.LIZ(9.0f);
        this.I = new RectF();
        this.K = true;
        this.L = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04020c, R.attr.__res_0x7f04020e, R.attr.__res_0x7f04020f, R.attr.__res_0x7f040509, R.attr.__res_0x7f04050b, R.attr.__res_0x7f040947, R.attr.__res_0x7f040c67, R.attr.__res_0x7f040c68, R.attr.__res_0x7f040c69, R.attr.__res_0x7f040c6a, R.attr.__res_0x7f040c79, R.attr.__res_0x7f040c7a, R.attr.__res_0x7f040c7b, R.attr.__res_0x7f040c7c});
        int color = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, C0SW2.LIZ(1.0f));
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, C0SW2.LIZ(6.0f));
        this.z = typedArrayObtainStyledAttributes.getColor(6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7FFFFFFF"));
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, C0SW2.LIZ(1.0f));
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, C0SW2.LIZ(11.0f));
        this.A = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D8D8D8"));
        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, C0SW2.LIZ(25.0f));
        this.B = typedArrayObtainStyledAttributes.getInteger(8, 9);
        this.E = typedArrayObtainStyledAttributes.getColor(10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#181718"));
        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, C0SW2.LIZ(9.0f));
        this.C = typedArrayObtainStyledAttributes.getColor(12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, ThemeStore.LJIIIIZZ().LIZLLL));
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, C0SW2.LIZ(3.0f));
        this.K = typedArrayObtainStyledAttributes.getBoolean(5, true);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setShadowLayer(C0SW2.LIZ(1.0f), 0.0f, 0.0f, 1073741824);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
        paint4.setAntiAlias(true);
        paint4.setStrokeWidth(C0SW2.LIZ(3.0f));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        paint2.setShadowLayer(C0SW2.LIZ(3.0f), 0.0f, 0.0f, 1073741824);
        paint3.setColor(color);
        paint3.setAntiAlias(true);
        paint3.setTextSize(this.g);
        paint5.setColor(color);
        paint5.setAntiAlias(true);
        paint5.setTextSize(this.g);
        Bitmap selectBitmap = getSelectBitmap();
        this.G = selectBitmap;
        this.H = new Rect(0, 0, selectBitmap.getWidth(), selectBitmap.getHeight());
        this.f14127J = ((selectBitmap.getWidth() + selectBitmap.getHeight()) - 2) / 4.0f;
    }
}
