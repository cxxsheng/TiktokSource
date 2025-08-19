package com.ss.android.ugc.aweme.im.sdk.msgdetail.view;

import X.C0XNL;
import X.C1112804Gt;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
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
public final class VideoProgressBar extends View {
    public final RectF a;
    public final Path b;
    public final float[] c;
    public final int d;
    public float drawPercentProgress;
    public final float e;
    public long f;
    public ValueAnimator g;
    public final float h;
    public final float i;
    public final Paint j;
    public final Paint k;

    public final long getAnimationInterval() {
        return this.f;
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

    public final float getDrawPercentProgress() {
        float f = this.drawPercentProgress;
        if (f != 1.0f) {
            return f % 1;
        }
        return f;
    }

    public final void setAnimationInterval(long j) {
        this.f = j;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.v.VideoProgressBar", "com_ss_android_ugc_aweme_im_sdk_msgdetail_view_VideoProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.set(0.0f, this.h, getWidth(), this.h + this.i);
        this.k.setColor(this.d);
        RectF rectF = this.a;
        float f = this.e;
        canvas.drawRoundRect(rectF, f, f, this.k);
        this.b.reset();
        Arrays.fill(this.c, 0.0f);
        float width = getWidth() * getDrawPercentProgress();
        float width2 = getWidth();
        float f2 = this.e;
        if (width2 > f2) {
            if (getDrawPercentProgress() == 0.0f) {
                RectF rectF2 = this.a;
                float f3 = this.h;
                rectF2.set(0.0f, f3, width, this.i + f3);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.j);
                return;
            }
            RectF rectF3 = this.a;
            float f4 = this.h;
            rectF3.set(0.0f, f4, this.e * 2, this.i + f4);
            RectF rectF4 = this.a;
            float f5 = this.e;
            canvas.drawRoundRect(rectF4, f5, f5, this.j);
            Arrays.fill(this.c, 0.0f);
            LIZ(CornerPos.TOP_RIGHT, this.e);
            LIZ(CornerPos.BOTTOM_RIGHT, this.e);
            RectF rectF5 = this.a;
            float f6 = this.e;
            float f7 = this.h;
            rectF5.set(f6, f7, width, this.i + f7);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.j);
            return;
        }
        LIZ(CornerPos.TOP_LEFT, f2);
        LIZ(CornerPos.BOTTOM_LEFT, this.e);
        LIZ(CornerPos.TOP_RIGHT, this.e);
        LIZ(CornerPos.BOTTOM_RIGHT, this.e);
        RectF rectF6 = this.a;
        float f8 = this.h;
        rectF6.set(0.0f, f8, width, this.i + f8);
        this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
        canvas.drawPath(this.b, this.j);
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C1112804Gt.LIZ[cornerPos.ordinal()];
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060098);
        this.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.e = UIUtils.dip2Px(context, 1.5f);
        this.f = 300L;
        this.h = UIUtils.dip2Px(context, 0.0f);
        this.i = UIUtils.dip2Px(context, 3.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint2.setStyle(Paint.Style.FILL);
        this.k = paint2;
    }

    public static void LIZIZ(VideoProgressBar videoProgressBar, float f) {
        float drawPercentProgress = videoProgressBar.getDrawPercentProgress();
        if (f > 0.0f && f <= drawPercentProgress) {
            videoProgressBar.setDrawPercentProgress(f);
            return;
        }
        if (videoProgressBar.getWidth() > 0 && videoProgressBar.getHeight() > 0 && f > drawPercentProgress) {
            videoProgressBar.clearAnimation();
            ValueAnimator valueAnimator = videoProgressBar.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(videoProgressBar, "drawPercentProgress", drawPercentProgress, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(videoProgressBar.f);
            objectAnimatorOfFloat.setAutoCancel(true);
            videoProgressBar.g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimator2 = videoProgressBar.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        videoProgressBar.setDrawPercentProgress(f);
    }
}
