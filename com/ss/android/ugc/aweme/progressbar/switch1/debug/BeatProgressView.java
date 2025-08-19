package com.ss.android.ugc.aweme.progressbar.switch1.debug;

import X.C0XNL;
import X.C1370670lfC;
import X.C1G59;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BeatProgressView extends View {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public int g;
    public int h;
    public List<Integer> i;
    public int j;
    public int k;

    public final List<Integer> getBeatPoints() {
        return this.i;
    }

    public final int getEndTime() {
        return this.h;
    }

    public final int getNextPoint() {
        return this.j;
    }

    public final int getProgress() {
        return this.k;
    }

    public final int getStartTime() {
        return this.g;
    }

    public final int getTotalDuration() {
        return this.f;
    }

    private final Paint getBgPaint() {
        return (Paint) this.a.getValue();
    }

    private final Paint getHeadTailPaint() {
        return (Paint) this.b.getValue();
    }

    private final Paint getNextPointPaint() {
        return (Paint) this.e.getValue();
    }

    private final Paint getPointPaint() {
        return (Paint) this.d.getValue();
    }

    private final Paint getProgressPaint() {
        return (Paint) this.c.getValue();
    }

    public final void setEndTime(int i) {
        this.h = i;
    }

    public final void setNextPoint(int i) {
        this.j = i;
    }

    public final void setStartTime(int i) {
        this.g = i;
    }

    public final void setTotalDuration(int i) {
        this.f = i;
    }

    public final void setBeatPoints(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.i = list;
    }

    public final void setProgress(int i) {
        this.k = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro35.switch1.deb.BeatProgressView", "com_ss_android_ugc_aweme_progressbar_switch1_debug_BeatProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getBgPaint());
        if (this.f > 0 && (i = this.g) >= 0 && this.h >= i) {
            canvas.drawRect(0.0f, 0.0f, getWidth() * (this.k / this.f), getHeight(), getProgressPaint());
            Iterator<Integer> it = this.i.iterator();
            while (it.hasNext()) {
                float width = getWidth() * (it.next().intValue() / this.f);
                canvas.drawLine(width, 0.0f, width, getHeight(), getPointPaint());
            }
            float width2 = getWidth() * (this.j / this.f);
            canvas.drawLine(width2, 0.0f, width2, getHeight(), getNextPointPaint());
            float width3 = (getWidth() * (this.g / this.f)) + 4.0f;
            canvas.drawLine(width3, 0.0f, width3, getHeight(), getHeadTailPaint());
            float width4 = (getWidth() * (this.h / this.f)) - 4.0f;
            canvas.drawLine(width4, 0.0f, width4, getHeight(), getHeadTailPaint());
            return;
        }
        C1370670lfC c1370670lfC = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BeatProgressView:onDraw] invalid params: totalDuration: ");
        sb.append(this.f);
        sb.append(", startTime: ");
        sb.append(this.g);
        sb.append(", endTime: ");
        sb.append(this.h);
        C1G59.LJI(c1370670lfC, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeatProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(837));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(838));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(841));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(840));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(839));
        this.f = UserPublishActiveness.INVALID_VALUE;
        this.h = UserPublishActiveness.INVALID_VALUE;
        this.i = new ArrayList();
        this.k = 1;
    }
}
