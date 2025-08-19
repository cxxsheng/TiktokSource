package com.ss.android.ugc.aweme.teen.commonfeed.photos.widget;

import X.C049U;
import X.C0XNL;
import X.C10927049a;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryProgressBar extends View {
    public static final /* synthetic */ int n = 0;
    public final RectF a;
    public final Path b;
    public final float[] c;
    public int d;
    public float drawPercentProgress;
    public int e;
    public float f;
    public long g;
    public ValueAnimator h;
    public float i;
    public final float j;
    public boolean k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f12927m;

    public final void setProgressBarConfig(C049U c049u) {
    }

    public final float getDrawPercentProgress() {
        return this.drawPercentProgress;
    }

    public final float getMHorizontalMarginTop() {
        return this.i;
    }

    public final int getOrientation() {
        return this.d;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CornerPos {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CornerPos[] $VALUES;
        public static final CornerPos BOTTOM_LEFT;
        public static final CornerPos BOTTOM_RIGHT;
        public static final CornerPos TOP_LEFT;
        public static final CornerPos TOP_RIGHT;

        public static EnumEntries<CornerPos> getEntries() {
            return $ENTRIES;
        }

        public static CornerPos[] values() {
            return (CornerPos[]) $VALUES.clone();
        }

        static {
            CornerPos cornerPos = new CornerPos("TOP_LEFT", 0);
            TOP_LEFT = cornerPos;
            CornerPos cornerPos2 = new CornerPos("TOP_RIGHT", 1);
            TOP_RIGHT = cornerPos2;
            CornerPos cornerPos3 = new CornerPos("BOTTOM_RIGHT", 2);
            BOTTOM_RIGHT = cornerPos3;
            CornerPos cornerPos4 = new CornerPos("BOTTOM_LEFT", 3);
            BOTTOM_LEFT = cornerPos4;
            CornerPos[] cornerPosArr = {cornerPos, cornerPos2, cornerPos3, cornerPos4};
            $VALUES = cornerPosArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cornerPosArr);
        }

        public static CornerPos valueOf(String str) {
            return (CornerPos) Enum.valueOf(CornerPos.class, str);
        }

        public CornerPos(String str, int i) {
        }
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        boolean zPerformLongClick = super.performLongClick();
        if (zPerformLongClick) {
            this.k = true;
        }
        return zPerformLongClick;
    }

    public final void setAnimationInterval(long j) {
        this.g = j;
    }

    public final void setMHorizontalMarginTop(float f) {
        this.i = f;
    }

    public final void setOrientation(int i) {
        this.d = i;
    }

    public final void setDrawPercentProgress(float f) {
        this.drawPercentProgress = f;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryProgressBar(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06008e);
        this.f = UIUtils.dip2Px(context, 1.5f);
        this.g = 300L;
        this.i = UIUtils.dip2Px(context, 7.0f);
        this.j = UIUtils.dip2Px(context, 3.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint.setStyle(Paint.Style.FILL);
        this.l = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.e);
        paint2.setStyle(Paint.Style.FILL);
        this.f12927m = paint2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            zOnTouchEvent = true;
            if (numValueOf.intValue() == 1) {
                if (isEnabled() && isClickable() && !this.k) {
                    performClick();
                }
            } else if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 3)) {
                this.k = false;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.StoryProgressBar", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_StoryProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getOrientation() == 0) {
            this.a.set(0.0f, this.i, getWidth(), this.i + this.j);
        } else {
            this.a.set(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.f12927m.setColor(this.e);
        RectF rectF = this.a;
        float f = this.f;
        canvas.drawRoundRect(rectF, f, f, this.f12927m);
        this.b.reset();
        Arrays.fill(this.c, 0.0f);
        if (getOrientation() == 0) {
            float width = getWidth() * this.drawPercentProgress;
            float width2 = getWidth();
            float f2 = this.f;
            if (width2 > f2) {
                float f3 = this.drawPercentProgress;
                if (f3 != 0.0f) {
                    float width3 = f3 * getWidth();
                    float f4 = this.f;
                    float f5 = 2 * f4;
                    if (width3 <= f5) {
                        RectF rectF2 = this.a;
                        float f6 = this.i;
                        rectF2.set(0.0f, f6, f5, this.j + f6);
                        RectF rectF3 = this.a;
                        float f7 = this.f;
                        canvas.drawRoundRect(rectF3, f7, f7, this.l);
                        Arrays.fill(this.c, 0.0f);
                        return;
                    }
                    LIZ(CornerPos.TOP_LEFT, f4);
                    LIZ(CornerPos.BOTTOM_LEFT, this.f);
                    LIZ(CornerPos.TOP_RIGHT, this.f);
                    LIZ(CornerPos.BOTTOM_RIGHT, this.f);
                    RectF rectF4 = this.a;
                    float f8 = this.i;
                    rectF4.set(0.0f, f8, width, this.j + f8);
                    this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                    canvas.drawPath(this.b, this.l);
                    return;
                }
                return;
            }
            LIZ(CornerPos.TOP_LEFT, f2);
            LIZ(CornerPos.BOTTOM_LEFT, this.f);
            LIZ(CornerPos.TOP_RIGHT, this.f);
            LIZ(CornerPos.BOTTOM_RIGHT, this.f);
            RectF rectF5 = this.a;
            float f9 = this.i;
            rectF5.set(0.0f, f9, width, this.j + f9);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.l);
            return;
        }
        float height = getHeight() * this.drawPercentProgress;
        float height2 = getHeight();
        float f10 = this.f;
        if (height2 > f10) {
            float f11 = this.drawPercentProgress;
            if (f11 == 0.0f) {
                return;
            }
            float height3 = f11 * getHeight();
            float f12 = this.f;
            float f13 = 2;
            if (height3 <= f12 * f13) {
                this.a.set(0.0f, 0.0f, getWidth(), this.f * f13);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.l);
                return;
            }
            LIZ(CornerPos.TOP_LEFT, f12);
            LIZ(CornerPos.TOP_RIGHT, this.f);
            LIZ(CornerPos.BOTTOM_LEFT, this.f);
            LIZ(CornerPos.BOTTOM_RIGHT, this.f);
            this.a.set(0.0f, this.f / f13, getWidth(), height);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.l);
            return;
        }
        LIZ(CornerPos.TOP_LEFT, f10);
        LIZ(CornerPos.BOTTOM_LEFT, this.f);
        LIZ(CornerPos.TOP_RIGHT, this.f);
        LIZ(CornerPos.BOTTOM_RIGHT, this.f);
        this.a.set(0.0f, 0.0f, getWidth(), height);
        this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
        canvas.drawPath(this.b, this.l);
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C10927049a.LIZ[cornerPos.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        float[] fArr = this.c;
                        fArr[6] = f;
                        fArr[7] = f;
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                float[] fArr2 = this.c;
                fArr2[4] = f;
                fArr2[5] = f;
                return;
            }
            float[] fArr3 = this.c;
            fArr3[2] = f;
            fArr3[3] = f;
            return;
        }
        float[] fArr4 = this.c;
        fArr4[0] = f;
        fArr4[1] = f;
    }

    public final void LIZIZ(float f, boolean z) {
        boolean z2;
        float f2 = this.drawPercentProgress;
        if (f > 0.0f && f <= f2) {
            clearAnimation();
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            setDrawPercentProgress(f);
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && f > f2 && f < 1.0f) {
            clearAnimation();
            ValueAnimator valueAnimator2 = this.h;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawPercentProgress", f2, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(this.g);
            objectAnimatorOfFloat.setAutoCancel(true);
            this.h = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        clearAnimation();
        ValueAnimator valueAnimator3 = this.h;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        setDrawPercentProgress(f);
    }
}
