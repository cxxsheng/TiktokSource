package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShadowBackView extends View {
    public final Path a;
    public int b;

    public final void setBackground(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.ShadowBackView", "com_ss_android_ugc_aweme_commerce_sdk_mall_trafficsupport_backview_ShadowBackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = new Paint(1);
        paint.setColor(this.b);
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer(8.0f, 0.0f, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060836));
        this.a.reset();
        this.a.quadTo(DuxUnitExtensionKt.dp2px(0.0f), DuxUnitExtensionKt.dp2px(12.0f), DuxUnitExtensionKt.dp2px(12.0f), DuxUnitExtensionKt.dp2px(12.0f));
        this.a.lineTo(DuxUnitExtensionKt.dp2px(28.0f), DuxUnitExtensionKt.dp2px(12.0f));
        this.a.quadTo(DuxUnitExtensionKt.dp2px(40.0f), DuxUnitExtensionKt.dp2px(12.0f), DuxUnitExtensionKt.dp2px(40.0f), DuxUnitExtensionKt.dp2px(24.0f));
        this.a.lineTo(DuxUnitExtensionKt.dp2px(40.0f), DuxUnitExtensionKt.dp2px(36.0f));
        this.a.quadTo(DuxUnitExtensionKt.dp2px(40.0f), DuxUnitExtensionKt.dp2px(48.0f), DuxUnitExtensionKt.dp2px(28.0f), DuxUnitExtensionKt.dp2px(48.0f));
        this.a.lineTo(DuxUnitExtensionKt.dp2px(12.0f), DuxUnitExtensionKt.dp2px(48.0f));
        this.a.quadTo(DuxUnitExtensionKt.dp2px(0.0f), DuxUnitExtensionKt.dp2px(48.0f), DuxUnitExtensionKt.dp2px(0.0f), DuxUnitExtensionKt.dp2px(60.0f));
        this.a.close();
        canvas.drawPath(this.a, paint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowBackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060868);
        setLayerType(1, null);
    }
}
