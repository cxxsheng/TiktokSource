package com.ss.android.ugc.aweme.comment.audiocomment;

import X.C0XNL;
import X.InterfaceC1076600e0t;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAudioWaveProgress extends ProgressBar {
    public final float A;
    public final int a;
    public final List<Float> b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final float k;
    public final Float[] l;

    /* renamed from: m, reason: collision with root package name */
    public Long f8957m;
    public Integer n;
    public int o;
    public List<Float> p;
    public Integer q;
    public InterfaceC1076600e0t r;
    public Float s;

    /* renamed from: t, reason: collision with root package name */
    public float f8958t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    public final Long getDuration() {
        return this.f8957m;
    }

    public final InterfaceC1076600e0t getListener() {
        return this.r;
    }

    public final int getMAX_PROGRESS() {
        return this.a;
    }

    public final int getMaxWaveSize() {
        return this.o;
    }

    public final List<Float> getOptFakeWaveHeightList() {
        return this.b;
    }

    public final Float getPlayProgress() {
        return this.s;
    }

    public final Paint getReachedPaint() {
        return this.h;
    }

    public final Paint getStrengthenLinePaint() {
        return this.j;
    }

    public final Paint getUnReachedPaint() {
        return this.i;
    }

    public final float getWaveInterval() {
        return this.f;
    }

    public final List<Float> getWaveList() {
        return this.p;
    }

    public final float getWaveMaxHeight() {
        return this.d;
    }

    public final float getWaveMinHeight() {
        return this.e;
    }

    public final Float getWaveProgress() {
        return this.s;
    }

    public final float getWaveRadius() {
        return this.g;
    }

    public final Integer getWaveSize() {
        return this.n;
    }

    public final Integer getWaveTotalWidth() {
        return this.q;
    }

    public final float getWaveViewHeight() {
        return this.k;
    }

    public final float getWaveWidth() {
        return this.c;
    }

    /* renamed from: getWaveWidth, reason: collision with other method in class */
    public final int m813getWaveWidth() {
        Integer num = this.n;
        if (num == null) {
            return 0;
        }
        if (this.q == null) {
            Intrinsics.checkNotNull(num);
            float fIntValue = num.intValue();
            float f = this.c;
            float f2 = this.f;
            this.q = Integer.valueOf((int) (((fIntValue * (f + f2)) - f2) + (f / 2)));
        }
        Integer num2 = this.q;
        Intrinsics.checkNotNull(num2);
        return num2.intValue();
    }

    public final void setDuration(Long l) {
        this.f8957m = l;
    }

    public final void setListener(InterfaceC1076600e0t interfaceC1076600e0t) {
        this.r = interfaceC1076600e0t;
    }

    public final void setMaxWaveSize(int i) {
        this.o = i;
    }

    public final void setWaveList(List<Float> list) {
        this.p = list;
    }

    public final void setWaveProgress(Float f) {
        this.s = f;
    }

    public final void setWaveSize(Integer num) {
        this.n = num;
    }

    public final void setWaveTotalWidth(Integer num) {
        this.q = num;
    }

    public final void setPlayProgress(float f) {
        int i;
        this.s = Float.valueOf(f);
        if (f < 0.0f) {
            i = 0;
        } else if (f > 1.0f) {
            i = this.a;
        } else {
            i = (int) (this.a * f);
        }
        setProgress(i);
    }

    public final float LIZLLL(MotionEvent motionEvent) {
        if (motionEvent.getRawX() <= this.w) {
            return 0.0f;
        }
        if (motionEvent.getRawX() >= this.x) {
            return 1.0f;
        }
        return (motionEvent.getRawX() - this.w) / getWidth();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.CommentAudioWaveProgress", "com_ss_android_ugc_aweme_comment_audiocomment_CommentAudioWaveProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Integer LIZ(Integer num) {
        if (num != null && num.intValue() >= 0) {
            if (num.intValue() <= 10) {
                return Integer.valueOf(num.intValue() + 4);
            }
            if (num.intValue() <= 20) {
                return Integer.valueOf(((num.intValue() - 10) / 2) + 14);
            }
            if (num.intValue() <= 60) {
                return Integer.valueOf(((num.intValue() - 20) / 8) + 19);
            }
            return 22;
        }
        return null;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<Float> list = this.p;
        if (list != null && !list.isEmpty()) {
            getWidth();
            getPaddingLeft();
            getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            float fM813getWaveWidth = m813getWaveWidth();
            float progress = fM813getWaveWidth - ((1 - ((getProgress() * 1.0f) / getMax())) * fM813getWaveWidth);
            if (progress < fM813getWaveWidth) {
                canvas.drawLine(progress, this.k, progress, 0.0f, this.j);
            }
            List<Float> list2 = this.p;
            if (list2 != null) {
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    float fFloatValue = ((Number) obj).floatValue();
                    Integer num = this.n;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (i >= iIntValue) {
                        return;
                    }
                    float f = i;
                    float f2 = this.c;
                    float f3 = this.f;
                    float f4 = f * (f2 + f3);
                    float f5 = (f * (f3 + f2)) + f2;
                    float f6 = height;
                    float fDip2Px = (f6 - UIUtils.dip2Px(getContext(), fFloatValue)) / 2.0f;
                    float f7 = f6 - fDip2Px;
                    if (f5 <= progress) {
                        LIZIZ(canvas, f4, fDip2Px, f5, f7, this.h);
                    } else if (f4 > progress) {
                        LIZIZ(canvas, f4, fDip2Px, f5, f7, this.i);
                    } else {
                        LIZIZ(canvas, f4, fDip2Px, f5, f7, this.i);
                        double dAcos = Math.acos((((f4 + f5) / 2) - progress) / this.g);
                        double d = (dAcos / 3.141592653589793d) * 180.0f;
                        float fSin = (float) (this.g * Math.sin(dAcos));
                        Path path = new Path();
                        RectF rectF = new RectF(f4, fDip2Px, f5, (this.g * 2.0f) + fDip2Px);
                        RectF rectF2 = new RectF(f4, f7 - (this.g * 2.0f), f5, f7);
                        path.moveTo(f4, this.g + fDip2Px);
                        float f8 = (float) d;
                        path.arcTo(rectF, -180.0f, f8, false);
                        path.lineTo(progress, (this.g + fDip2Px) - fSin);
                        path.lineTo(progress, (f7 - this.g) + fSin);
                        path.arcTo(rectF2, 180.0f - f8, f8, false);
                        path.lineTo(f4, f7 - this.g);
                        path.lineTo(f4, fDip2Px + this.g);
                        path.close();
                        canvas.drawPath(path, this.h);
                    }
                    i = i2;
                }
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Integer num = this.n;
        if (num != null) {
            num.intValue();
            setMeasuredDimension(m813getWaveWidth(), i2);
        }
    }

    public static List LIZJ(int i, List list) {
        if (list.size() <= i) {
            return list;
        }
        double dFloatValue = 0.0d;
        while (list.iterator().hasNext()) {
            dFloatValue += ((Number) ((Pair) r2.next()).getSecond()).floatValue();
        }
        double size = dFloatValue / list.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) ((Pair) obj).getSecond()).floatValue() > size) {
                arrayList.add(obj);
            }
        }
        return LIZJ(i, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAudioWaveProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 100;
        Float fValueOf = Float.valueOf(6.0f);
        Float fValueOf2 = Float.valueOf(8.0f);
        Float fValueOf3 = Float.valueOf(10.0f);
        Float fValueOf4 = Float.valueOf(12.0f);
        Float fValueOf5 = Float.valueOf(14.0f);
        Float fValueOf6 = Float.valueOf(16.0f);
        Float fValueOf7 = Float.valueOf(4.0f);
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf5, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf7, fValueOf7, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6});
        float fDip2Px = UIUtils.dip2Px(context, 2.0f);
        this.c = fDip2Px;
        this.d = 16.0f;
        this.e = 3.0f;
        this.f = UIUtils.dip2Px(context, 2.5f);
        this.g = fDip2Px / 2;
        Paint paint = new Paint();
        this.h = paint;
        Paint paint2 = new Paint();
        this.i = paint2;
        Paint paint3 = new Paint();
        this.j = paint3;
        this.k = UIUtils.dip2Px(context, 40.0f);
        this.l = new Float[]{Float.valueOf(0.0f), Float.valueOf(0.52f), Float.valueOf(1.0f)};
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS630S0100000_24(this, 11));
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.A = 5.0f;
    }

    public final void LIZIZ(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        Path path = new Path();
        RectF rectF = new RectF(f, f2, f3, (this.g * 2.0f) + f2);
        RectF rectF2 = new RectF(f, f4 - (this.g * 2.0f), f3, f4);
        path.moveTo(f, this.g + f2);
        path.arcTo(rectF, -180.0f, 180.0f, true);
        path.lineTo(f3, f4 - this.g);
        path.arcTo(rectF2, 0.0f, 180.0f, true);
        path.lineTo(f, f2 + this.g);
        path.close();
        if (canvas != null) {
            canvas.drawPath(path, paint);
        }
    }
}
