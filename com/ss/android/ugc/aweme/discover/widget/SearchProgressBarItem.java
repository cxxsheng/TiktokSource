package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C836550Wl0;
import X.C850710XIs;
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

/* loaded from: classes14.dex */
public final class SearchProgressBarItem extends View {
    public static final /* synthetic */ int l = 0;
    public final RectF a;
    public final Path b;
    public final float[] c;
    public int d;
    public float drawPercentProgress;
    public int e;
    public final float f;
    public long g;
    public ValueAnimator h;
    public final float i;
    public final Paint j;
    public final Paint k;

    public final float getDrawPercentProgress() {
        return this.drawPercentProgress;
    }

    public final int getProgressBgColor() {
        return this.e;
    }

    public final int getProgressColor() {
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

    public final void setAnimationInterval(long j) {
        this.g = j;
    }

    public final void setProgressBgColor(int i) {
        this.e = i;
    }

    public final void setProgressColor(int i) {
        this.d = i;
    }

    public final void setDrawPercentProgress(float f) {
        this.drawPercentProgress = f;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchProgressBarItem", "com_ss_android_ugc_aweme_discover_widget_SearchProgressBarItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchProgressBarItem(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061886);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061884);
        this.f = UIUtils.dip2Px(context, 1.5f);
        this.g = 2500L;
        this.i = C850710XIs.LIZIZ(2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.d);
        paint.setStyle(Paint.Style.FILL);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.e);
        paint2.setStyle(Paint.Style.FILL);
        this.k = paint2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.set(0.0f, 0.0f, getWidth(), this.i);
        this.k.setColor(this.e);
        RectF rectF = this.a;
        float f = this.f;
        canvas.drawRoundRect(rectF, f, f, this.k);
        this.b.reset();
        this.j.setColor(this.d);
        Arrays.fill(this.c, 0.0f);
        float width = getWidth() * this.drawPercentProgress;
        float width2 = getWidth();
        float f2 = this.f;
        if (width2 > f2) {
            if (this.drawPercentProgress == 0.0f) {
                this.a.set(0.0f, 0.0f, width, this.i);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.j);
                return;
            }
            this.a.set(0.0f, 0.0f, 0.0f, this.i);
            RectF rectF2 = this.a;
            float f3 = this.f;
            canvas.drawRoundRect(rectF2, f3, f3, this.j);
            Arrays.fill(this.c, 0.0f);
            LIZ(CornerPos.TOP_RIGHT, this.f);
            LIZ(CornerPos.BOTTOM_RIGHT, this.f);
            this.a.set(0.0f, 0.0f, width, this.i);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.j);
            return;
        }
        LIZ(CornerPos.TOP_LEFT, f2);
        LIZ(CornerPos.BOTTOM_LEFT, this.f);
        LIZ(CornerPos.TOP_RIGHT, this.f);
        LIZ(CornerPos.BOTTOM_RIGHT, this.f);
        this.a.set(0.0f, 0.0f, width, this.i);
        this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
        canvas.drawPath(this.b, this.j);
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C836550Wl0.LIZ[cornerPos.ordinal()];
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

    public final void LIZIZ(float f, boolean z, boolean z2) {
        boolean z3;
        long j;
        float f2 = this.drawPercentProgress;
        if (f > 0.0f && f <= f2) {
            setDrawPercentProgress(f);
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z && z3 && f > f2) {
            clearAnimation();
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawPercentProgress", f2, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            if (z2) {
                j = this.g;
            } else {
                j = this.g + 1000;
            }
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat.setAutoCancel(true);
            this.h = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        setDrawPercentProgress(f);
    }

    public final void LIZJ(float f, long j, boolean z) {
        boolean z2;
        float f2 = this.drawPercentProgress;
        if (f > 0.0f && f <= f2) {
            setDrawPercentProgress(f);
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && f > f2) {
            clearAnimation();
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawPercentProgress", f2, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat.setAutoCancel(true);
            this.h = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        setDrawPercentProgress(f);
    }
}
