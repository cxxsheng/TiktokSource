package com.ss.android.ugc.aweme.container.full.ui;

import X.C0XNL;
import X.C833940Wgn;
import X.ViewTreeObserverOnDrawListenerC833950Wgo;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class NearbyHighlightMaskView extends View {
    public final Paint a;
    public final int b;
    public View c;
    public C833940Wgn d;
    public final int[] e;
    public final int[] f;
    public final int[] g;
    public final ViewTreeObserverOnDrawListenerC833950Wgo h;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.e);
            zOnTouchEvent = false;
            if (event.getRawX() < this.e[0] || event.getRawX() > this.e[0] + view.getWidth() || event.getRawY() < this.e[1] || event.getRawY() > this.e[1] + view.getHeight()) {
                zOnTouchEvent = super.onTouchEvent(event);
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.ful2.ui.NearbyHighlightMaskView", "com_ss_android_ugc_aweme_container_full_ui_NearbyHighlightMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        View view = this.c;
        if (view != null) {
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.d.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            this.a.setXfermode(null);
            this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), this.b));
            Canvas canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.f);
            int[] iArr = this.g;
            int[] iArr2 = this.e;
            int i = iArr2[0];
            int[] iArr3 = this.f;
            iArr[0] = i - iArr3[0];
            iArr[1] = iArr2[1] - iArr3[1];
            this.a.setColor(-1);
            this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            int[] iArr4 = this.g;
            int i2 = iArr4[0];
            float f = i2;
            float f2 = iArr4[1];
            float width = i2 + view.getWidth();
            float height = this.g[1] + view.getHeight();
            canvas2.drawRoundRect(f, f2, width, height, fRoundToInt, fRoundToInt, this.a);
            C833940Wgn c833940Wgn = this.d;
            if (c833940Wgn.LIZ > 0 && (!c833940Wgn.LIZIZ || !c833940Wgn.LIZJ || !c833940Wgn.LIZLLL || !c833940Wgn.LJ)) {
                if (!c833940Wgn.LIZIZ) {
                    canvas2.drawRect(f, f2, f + fRoundToInt, f2 + fRoundToInt, this.a);
                }
                if (!c833940Wgn.LIZJ) {
                    canvas2.drawRect(f, height - fRoundToInt, f + fRoundToInt, height, this.a);
                }
                if (!c833940Wgn.LIZLLL) {
                    canvas2 = canvas2;
                    canvas2.drawRect(width - fRoundToInt, f2, width, f2 + fRoundToInt, this.a);
                }
                if (!c833940Wgn.LJ) {
                    canvas2.drawRect(width - fRoundToInt, height - fRoundToInt, width, height, this.a);
                }
            }
            this.a.setXfermode(null);
            canvas2.restoreToCount(iSaveLayer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Wgo] */
    public NearbyHighlightMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
        this.b = R.color.__res_0x7f060183;
        this.d = new C833940Wgn(0, 31);
        this.e = new int[]{0, 0};
        this.f = new int[]{0, 0};
        this.g = new int[]{0, 0};
        this.h = new ViewTreeObserver.OnDrawListener() { // from class: X.0Wgo
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                this.a.invalidate();
            }
        };
    }
}
