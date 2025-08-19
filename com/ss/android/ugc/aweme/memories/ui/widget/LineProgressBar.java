package com.ss.android.ugc.aweme.memories.ui.widget;

import X.C0XNL;
import X.C736230Sna;
import X.C836610Wl6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.model.ProgressBarConfig;
import defpackage.v2;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LineProgressBar extends View {
    public final RectF a;
    public final Path b;
    public final float[] c;
    public int d;
    public float drawPercentProgress;
    public int e;
    public final int f;
    public final int g;
    public final float h;
    public float i;
    public final float j;
    public final int[] k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f11237m;
    public final Paint n;

    public final void setAnimationInterval(long j) {
    }

    public final void setProgressBarConfig(ProgressBarConfig progressBarConfig) {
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

    public final void setProgressColor(int i) {
        this.e = i;
        this.l.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.w.LineProgressBar", "com_ss_android_ugc_aweme_memories_ui_widget_LineProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        int i = this.g;
        if (i != 0) {
            this.f11237m.setColor(i);
            RectF rectF = this.a;
            float f = this.h;
            canvas.drawRoundRect(rectF, f, f, this.f11237m);
        }
        this.f11237m.setColor(this.f);
        RectF rectF2 = this.a;
        float f2 = this.h;
        canvas.drawRoundRect(rectF2, f2, f2, this.f11237m);
        RectF rectF3 = this.a;
        float f3 = this.h;
        canvas.drawRoundRect(rectF3, f3, f3, this.n);
        this.b.reset();
        Arrays.fill(this.c, 0.0f);
        if (getOrientation() == 0) {
            float width = getWidth() * this.drawPercentProgress;
            this.l.setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, this.k, (float[]) null, Shader.TileMode.CLAMP));
            float width2 = getWidth();
            float f4 = this.h;
            if (width2 > f4) {
                float f5 = this.drawPercentProgress;
                if (f5 != 0.0f) {
                    float width3 = f5 * getWidth();
                    float f6 = this.h;
                    float f7 = 2 * f6;
                    if (width3 <= f7) {
                        RectF rectF4 = this.a;
                        float f8 = this.i;
                        rectF4.set(0.0f, f8, f7, this.j + f8);
                        RectF rectF5 = this.a;
                        float f9 = this.h;
                        canvas.drawRoundRect(rectF5, f9, f9, this.l);
                        Arrays.fill(this.c, 0.0f);
                        return;
                    }
                    LIZ(CornerPos.TOP_LEFT, f6);
                    LIZ(CornerPos.BOTTOM_LEFT, this.h);
                    LIZ(CornerPos.TOP_RIGHT, this.h);
                    LIZ(CornerPos.BOTTOM_RIGHT, this.h);
                    RectF rectF6 = this.a;
                    float f10 = this.i;
                    rectF6.set(0.0f, f10, width, this.j + f10);
                    this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                    canvas.drawPath(this.b, this.l);
                    return;
                }
                return;
            }
            LIZ(CornerPos.TOP_LEFT, f4);
            LIZ(CornerPos.BOTTOM_LEFT, this.h);
            LIZ(CornerPos.TOP_RIGHT, this.h);
            LIZ(CornerPos.BOTTOM_RIGHT, this.h);
            RectF rectF7 = this.a;
            float f11 = this.i;
            rectF7.set(0.0f, f11, width, this.j + f11);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.l);
            return;
        }
        float height = getHeight() * this.drawPercentProgress;
        float height2 = getHeight();
        float f12 = this.h;
        if (height2 > f12) {
            float f13 = this.drawPercentProgress;
            if (f13 == 0.0f) {
                return;
            }
            float height3 = f13 * getHeight();
            float f14 = this.h;
            float f15 = 2;
            if (height3 <= f14 * f15) {
                this.a.set(0.0f, 0.0f, getWidth(), this.h * f15);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.l);
                return;
            }
            LIZ(CornerPos.TOP_LEFT, f14);
            LIZ(CornerPos.TOP_RIGHT, this.h);
            LIZ(CornerPos.BOTTOM_LEFT, this.h);
            LIZ(CornerPos.BOTTOM_RIGHT, this.h);
            this.a.set(0.0f, this.h / f15, getWidth(), height);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.l);
            return;
        }
        LIZ(CornerPos.TOP_LEFT, f12);
        LIZ(CornerPos.BOTTOM_LEFT, this.h);
        LIZ(CornerPos.TOP_RIGHT, this.h);
        LIZ(CornerPos.BOTTOM_RIGHT, this.h);
        this.a.set(0.0f, 0.0f, getWidth(), height);
        this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
        canvas.drawPath(this.b, this.l);
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C836610Wl6.LIZ[cornerPos.ordinal()];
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
    public LineProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1e000000");
        this.f = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4CFFFFFF");
        this.h = UIUtils.dip2Px(context, 10.0f);
        this.j = UIUtils.dip2Px(context, 12.0f);
        this.k = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF")};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4CFFFFFF");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E000000");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.e);
        paint.setStyle(Paint.Style.FILL);
        this.l = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint2.setStyle(Paint.Style.FILL);
        this.f11237m = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(C736230Sna.LIZ(1.0f));
        this.n = paint3;
    }
}
