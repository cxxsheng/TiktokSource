package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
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
public final class GroupAvatarColorSelectView extends View {
    public boolean a;
    public Integer b;
    public final Paint c;
    public final Paint d;

    public final Integer getColor() {
        return this.b;
    }

    public final void setColor(Integer num) {
        this.b = num;
    }

    public final void setViewSelected(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarColorSelectView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarColorSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
        if (this.a) {
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, UIUtils.dip2Px(getContext(), 3.0f) + fDip2Px, this.c);
        }
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, fDip2Px, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAvatarColorSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403c9});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")));
        paint2.setStyle(Paint.Style.FILL);
        Integer num = this.b;
        Intrinsics.checkNotNull(num);
        paint2.setColor(num.intValue());
        paint.setStyle(Paint.Style.STROKE);
        Integer num2 = this.b;
        Intrinsics.checkNotNull(num2);
        paint.setColor(num2.intValue());
        paint.setStrokeWidth(UIUtils.dip2Px(context, 2.0f));
    }
}
