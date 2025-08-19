package com.ss.android.ugc.aweme.closefriends.other.msgpull;

import X.C0XNL;
import X.C1771150w58;
import X.C8284035j;
import X.InterfaceC1404360mXX;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.story.circleview.StoryColorRingAdapter;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentShootButtonView extends View {
    public final Paint a;
    public final Paint b;
    public int c;
    public float d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c > 0) {
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, this.c, this.b);
        }
        canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, this.d, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.oth.msgpull.MomentShootButtonView", "com_ss_android_ugc_aweme_closefriends_other_msgpull_MomentShootButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentShootButtonView(Context context, AttributeSet attributeSet) {
        float f;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        C1771150w58 c1771150w58LIZIZ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060bd2);
        if (C8284035j.LIZ()) {
            f = 38.0f;
        } else {
            f = 40.0f;
        }
        float fDip2Px = UIUtils.dip2Px(context, f);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(UIUtils.dip2Px(context, 4.0f));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null && (c1771150w58LIZIZ = momentComponentService.LIZIZ()) != null) {
            c1771150w58LIZIZ.useNewCircleSpace();
            z = true;
        }
        if (z) {
            this.c = (int) (0.98f * fDip2Px);
            this.d = fDip2Px * 0.8f;
        } else {
            this.c = (int) (0.95f * fDip2Px);
            this.d = fDip2Px * 0.8f;
        }
        this.c -= (int) (paint2.getStrokeWidth() / 2);
        if (!C8284035j.LIZ()) {
            StoryColorRingAdapter.LIZ(StoryColorRingAdapter.LIZ, context, paint2, true);
        }
    }
}
