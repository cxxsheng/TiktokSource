package com.bytedance.locallife.poi.newdetail.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiDetailBgView extends View {
    public int a;
    public final Paint b;
    public boolean c;
    public final Paint d;
    public int e;

    public final void setBgTop(int i) {
        if (i >= 0 && this.a != i) {
            this.a = i;
            invalidate();
        }
    }

    public final void setHeadOptSwitch(boolean z) {
        if (this.c != z) {
            this.c = z;
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.PoiDetailBgView", "com_bytedance_locallife_poi_newdetail_widget_PoiDetailBgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        if (this.a == -1) {
            return;
        }
        int top = getTop();
        int bottom = getBottom();
        if (top >= 0 && bottom > top && (i = this.a) >= top && i < bottom) {
            canvas.drawRect(getLeft(), this.a, getRight(), bottom, this.b);
            if (this.c && this.e > 0) {
                canvas.drawRect(getLeft(), this.a, getRight(), this.a + this.e, this.d);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
        Paint paint = new Paint();
        this.b = paint;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226);
        Paint paint2 = new Paint();
        this.d = paint2;
        this.e = (int) UIUtils.dip2Px(context, 12.0f);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }
}
