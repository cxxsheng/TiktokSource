package com.bytedance.android.shopping.deepfeed.weights.video;

import X.C04ED;
import X.C0XNL;
import X.C1792810we4;
import X.C357840Dtj;
import X.InterfaceC1792830we6;
import X.InterfaceC1792860we9;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.weights.video.VideoCoverLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes30.dex */
public final class VideoCoverLayout extends FrameLayout {
    public static final int i = C357840Dtj.LIZ(60);
    public static final int j = C357840Dtj.LIZ(110);
    public InterfaceC1792860we9 a;
    public final Paint b;
    public final RectF c;
    public float d;
    public int e;
    public final C04ED f;
    public final C1792810we4 g;
    public boolean h;

    public final void setAudioState(boolean z) {
    }

    public final void setPlayState(boolean z) {
    }

    public final InterfaceC1792860we9 getCallback() {
        return this.a;
    }

    public final void setCallback(InterfaceC1792860we9 interfaceC1792860we9) {
        this.a = interfaceC1792860we9;
    }

    public final void setTotalDuration(long j2) {
        this.e = (int) (j2 / 1000);
    }

    public final void setProgress(float f) {
        C1792810we4 c1792810we4 = this.g;
        c1792810we4.getClass();
        c1792810we4.c = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(f, 1.0f), 0.0f);
        c1792810we4.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i2 = j;
        float f = ((i2 - r1) * this.d) + i;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        float dp = f + eCDensityUtil.getDp(12);
        if (this.c.height() != dp || this.c.width() != getWidth() || this.c.bottom != getBottom()) {
            float height = getHeight() + eCDensityUtil.getDp(12);
            this.c.set(0.0f, height - dp, getWidth(), height);
            Paint paint = this.b;
            RectF rectF = this.c;
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, 0, 520093696, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(this.c, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zOnTouchEvent = true;
        if (this.g.getVisibility() == 0) {
            C1792810we4 c1792810we4 = this.g;
            c1792810we4.getClass();
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    if (motionEvent.getY() < c1792810we4.getBottom() - C357840Dtj.LIZ(15)) {
                        c1792810we4.i = false;
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        c1792810we4.i = true;
                        c1792810we4.g = motionEvent.getX();
                        c1792810we4.h = false;
                        ViewParent parent = c1792810we4.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        c1792810we4.d = c1792810we4.c;
                    }
                } else if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                    if (numValueOf.intValue() == 2 && c1792810we4.i) {
                        if (!c1792810we4.h) {
                            c1792810we4.h = true;
                            c1792810we4.LIZ(true);
                        }
                        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(c1792810we4.d + ((motionEvent.getX() - c1792810we4.g) / c1792810we4.getWidth()), 1.0f), 0.0f);
                        c1792810we4.d = fCoerceAtLeast;
                        InterfaceC1792830we6 interfaceC1792830we6 = c1792810we4.j;
                        if (interfaceC1792830we6 != null) {
                            interfaceC1792830we6.LIZLLL(fCoerceAtLeast);
                        }
                        c1792810we4.invalidate();
                        c1792810we4.g = motionEvent.getX();
                    }
                } else if (c1792810we4.h) {
                    c1792810we4.h = false;
                    c1792810we4.LIZ(false);
                    float f = c1792810we4.d;
                    c1792810we4.c = f;
                    InterfaceC1792830we6 interfaceC1792830we62 = c1792810we4.j;
                    if (interfaceC1792830we62 != null) {
                        interfaceC1792830we62.LIZJ(f);
                    }
                }
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.vi.VideoCoverLayout", "com_bytedance_android_shopping_deepfeed_weights_video_VideoCoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCoverLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = new RectF();
        C04ED c04ed = new C04ED(context);
        c04ed.setAlpha(0.0f);
        this.f = c04ed;
        C1792810we4 c1792810we4 = new C1792810we4(context);
        c1792810we4.j = new InterfaceC1792830we6() { // from class: X.0we8
            @Override // X.InterfaceC1792830we6
            public final void LIZIZ() {
                InterfaceC1792860we9 interfaceC1792860we9 = this.LIZ.a;
                if (interfaceC1792860we9 != null) {
                    interfaceC1792860we9.LIZ();
                }
            }

            @Override // X.InterfaceC1792830we6
            public final void LIZ() {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                InterfaceC1792860we9 interfaceC1792860we9 = videoCoverLayout.a;
                if (interfaceC1792860we9 != null) {
                    interfaceC1792860we9.LIZIZ();
                }
                float dragProgress = videoCoverLayout.g.getDragProgress();
                C04ED c04ed2 = videoCoverLayout.f;
                int i2 = videoCoverLayout.e;
                c04ed2.a.setText(C04ED.LIZ((int) (dragProgress * i2)));
                c04ed2.b.setText(C04ED.LIZ(i2));
            }

            @Override // X.InterfaceC1792830we6
            public final void LIZJ(float f) {
                InterfaceC1792860we9 callback = this.LIZ.getCallback();
                if (callback != null) {
                    callback.LIZJ(f);
                }
            }

            @Override // X.InterfaceC1792830we6
            public final void LJ(float f) {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                videoCoverLayout.d = f;
                videoCoverLayout.f.setAlpha(f);
                this.LIZ.invalidate();
            }

            @Override // X.InterfaceC1792830we6
            public final void LIZLLL(float f) {
                VideoCoverLayout videoCoverLayout = this.LIZ;
                C04ED c04ed2 = videoCoverLayout.f;
                int i2 = videoCoverLayout.e;
                c04ed2.a.setText(C04ED.LIZ((int) (f * i2)));
                c04ed2.b.setText(C04ED.LIZ(i2));
            }
        };
        c1792810we4.k = false;
        this.g = c1792810we4;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(12);
        layoutParams.bottomMargin = C357840Dtj.LIZ(42);
        layoutParams.rightMargin = C357840Dtj.LIZ(12);
        layoutParams.gravity = 80;
        addView(c1792810we4, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = C357840Dtj.LIZ(70);
        addView(c04ed, layoutParams2);
        setClipChildren(false);
        ExtensionsKt.gone(c1792810we4);
        c1792810we4.b = 0.0f;
        InterfaceC1792830we6 interfaceC1792830we6 = c1792810we4.j;
        if (interfaceC1792830we6 != null) {
            interfaceC1792830we6.LJ(0.0f);
        }
        c1792810we4.invalidate();
        ExtensionsKt.gone(c04ed);
        setPlayState(false);
    }
}
