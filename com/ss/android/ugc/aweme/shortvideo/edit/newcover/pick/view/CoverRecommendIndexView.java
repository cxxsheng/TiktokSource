package com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoverRecommendIndexView extends View {
    public final float a;
    public final Paint b;
    public final List<Float> c;
    public final List<Float> d;
    public Function0<Integer> e;

    public final Paint getPaint() {
        return this.b;
    }

    public final float getRadius() {
        return this.a;
    }

    public final List<Float> getRecommendIndexPercet() {
        return this.c;
    }

    public final List<Float> getRecommendIndexX() {
        return this.d;
    }

    public final Function0<Integer> getThumbWidthCallback() {
        return this.e;
    }

    public final void setThumbWidthCallback(Function0<Integer> function0) {
        this.e = function0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Iterator<Float> it = this.d.iterator();
        while (it.hasNext()) {
            canvas.drawCircle(it.next().floatValue(), getHeight() / 2.0f, this.a, this.b);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.CoverRecommendIndexView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_CoverRecommendIndexView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverRecommendIndexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        this.b = paint;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int iIntValue;
        super.onSizeChanged(i, i2, i3, i4);
        Function0<Integer> function0 = this.e;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        int i5 = i - iIntValue;
        ((ArrayList) this.d).clear();
        float f = iIntValue / 2.0f;
        Iterator<Float> it = this.c.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.d).add(Float.valueOf((it.next().floatValue() * i5) + f));
        }
    }
}
