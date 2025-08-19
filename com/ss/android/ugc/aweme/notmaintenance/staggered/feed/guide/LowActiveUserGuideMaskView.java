package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide;

import X.C048V;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LowActiveUserGuideMaskView extends View {
    public final Paint a;
    public final PorterDuffXfermode b;
    public final Rect c;
    public final int d;

    public final void onNearbyNetRefreshEvent(C048V c048v) {
        int i;
        Rect rect = this.c;
        int i2 = 0;
        if (c048v != null) {
            i = c048v.LIZ;
        } else {
            i = 0;
        }
        rect.right = i + this.d;
        if (c048v != null) {
            i2 = c048v.LIZIZ;
        }
        rect.bottom = i2;
        postInvalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.gu.LowActiveUserGuideMaskView", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_guide_LowActiveUserGuideMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060183));
        this.a.setXfermode(this.b);
        canvas.drawRect(this.c, this.a);
        this.a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowActiveUserGuideMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        Rect rect = new Rect(0, 0, 0, 0);
        this.c = rect;
        int iDp2px = UnitUtils.dp2px(2.0d);
        this.d = iDp2px;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Transparent));
        paint.setStyle(Paint.Style.FILL);
        rect.left = iDp2px;
    }
}
