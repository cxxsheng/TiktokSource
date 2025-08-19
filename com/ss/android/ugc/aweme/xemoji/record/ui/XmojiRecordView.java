package com.ss.android.ugc.aweme.xemoji.record.ui;

import X.C0XNL;
import X.InterfaceC1421105aY;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XmojiRecordView extends View {
    public long a;
    public int b;
    public final Paint c;
    public final Paint d;
    public int e;
    public final int f;
    public boolean g;
    public int h;
    public int i;
    public final Lazy j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1421105aY f13719m;

    public final int getMCenterMinRadius() {
        return this.i;
    }

    public final int getMOriginRadius() {
        return this.h;
    }

    public final int getMStatus() {
        return this.b;
    }

    public final long getMStatusChangeTime() {
        return this.a;
    }

    public final boolean getNeedDrawCircle() {
        return this.l;
    }

    public final InterfaceC1421105aY getRecordListener() {
        return this.f13719m;
    }

    public final int getSize() {
        return this.k;
    }

    private final int getInnerColorGrey() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF");
    }

    private final int getInnerColorWhite() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
    }

    private final DashPathEffect getMDashPathEffect() {
        return (DashPathEffect) this.j.getValue();
    }

    public final void LIZ() {
        this.e = getInnerColorGrey();
        setClickable(false);
        invalidate();
    }

    public final void LIZIZ() {
        this.e = getInnerColorWhite();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4406));
        invalidate();
    }

    public final void setMCenterMinRadius(int i) {
        this.i = i;
    }

    public final void setMOriginRadius(int i) {
        this.h = i;
    }

    public final void setMStatus(int i) {
        this.b = i;
    }

    public final void setMStatusChangeTime(long j) {
        this.a = j;
    }

    public final void setNeedDrawCircle(boolean z) {
        this.l = z;
    }

    public final void setRecordListener(InterfaceC1421105aY interfaceC1421105aY) {
        this.f13719m = interfaceC1421105aY;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xem.rec.ui.XmojiRecordView", "com_ss_android_ugc_aweme_xemoji_record_ui_XmojiRecordView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        float f = this.h * 0.85f;
        float f2 = this.i;
        float f3 = 0.95f * f2;
        float f4 = f2 * 0.8f;
        if (this.g) {
            i = this.f;
        } else {
            i = this.e;
        }
        this.d.setColor(i);
        this.d.setStrokeWidth(f3 - f);
        this.d.setPathEffect(null);
        float f5 = f3 + f;
        float f6 = 2;
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, f5 / f6, this.d);
        this.c.setStrokeWidth(f4);
        this.c.setColor(i);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, f4 / f6, this.c);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = this.k;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.k;
        }
        super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XmojiRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        this.e = getInnerColorGrey();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(192));
        this.k = (int) UIUtils.dip2Px(getContext(), 100.0f);
        this.l = true;
        paint.setColor(this.e);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint2.setColor(this.e);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.h = (int) UIUtils.dip2Px(context, 40.0f);
        this.i = (int) UIUtils.dip2Px(context, 40.0f);
    }
}
