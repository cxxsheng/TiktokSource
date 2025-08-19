package com.ss.android.ugc.aweme.im.sdk.chat.menu.view;

import X.C0XNL;
import X.C1865790yXm;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MenuBubbleLayout extends IMBubbleLayout {
    public int A;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f10657t;
    public BlurMaskFilter u;
    public int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public final int getRADIUS() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LJFF() {
        super.LJFF();
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0610a7);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LJI() {
        if (!C1865790yXm.LJIILJJIL()) {
            float fDp2px = (UnitUtils.dp2px(8.0d) + 0.5f) / 2;
            Paint paint = this.b;
            if (paint != null) {
                paint.setShadowLayer(this.A, 0.0f, fDp2px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0610a7));
                return;
            }
            return;
        }
        Paint paint2 = this.b;
        if (paint2 == null) {
            return;
        }
        paint2.setShadowLayer(0.0f, 0.0f, 0.0f, -7829368);
    }

    public final void setRADIUS(int i) {
        this.A = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LJ(Context context) {
        Intrinsics.checkNotNull(context);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060117);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LIZIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.p;
        Intrinsics.checkNotNull(rectF);
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        RectF rectF2 = this.p;
        int i = this.A;
        canvas.drawRoundRect(rectF2, i, i, this.a);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.men.v.MenuBubbleLayout", "com_ss_android_ugc_aweme_im_sdk_chat_menu_view_MenuBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int measuredWidth = getMeasuredWidth() / 2;
        if (measuredWidth < 0) {
            return;
        }
        float measuredHeight = getMeasuredHeight() - getPaddingBottom();
        float f = measuredHeight + this.w;
        int i = this.x;
        float f2 = measuredWidth - i;
        int i2 = this.z;
        float f3 = measuredWidth - i2;
        int i3 = this.y;
        float f4 = measuredWidth - i3;
        float f5 = measuredWidth;
        float f6 = i3 + measuredWidth;
        float f7 = i2 + measuredWidth;
        float f8 = measuredWidth + i;
        Path path = new Path();
        path.moveTo(f2, measuredHeight);
        path.cubicTo(f3, measuredHeight, f4, f, f5, f);
        path.cubicTo(f6, f, f7, measuredHeight, f8, measuredHeight);
        path.lineTo(f2, measuredHeight);
        LJI();
        canvas.drawPath(path, this.b);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout
    public final void LIZJ(Canvas canvas) {
        if (this.u == null) {
            this.u = new BlurMaskFilter(this.A, BlurMaskFilter.Blur.SOLID);
        }
        RectF rectF = this.p;
        Intrinsics.checkNotNull(rectF);
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        Paint paint = this.f10657t;
        float f = this.A;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setShadowLayer(f, 0.0f, DuxUnitExtensionKt.LIZIZ(context, 2.0f), this.v);
        this.f10657t.setColor(0);
        this.f10657t.setMaskFilter(this.u);
        if (canvas != null) {
            RectF rectF2 = this.p;
            int i = this.A;
            canvas.drawRoundRect(rectF2, i, i, this.f10657t);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10657t = new Paint(1);
        this.w = ZoomUtils.LJ(context, 7.0d);
        this.x = ZoomUtils.LJ(context, 10.0d);
        this.y = ZoomUtils.LJ(context, 2.5d);
        this.z = ZoomUtils.LJ(context, 4.0d);
        this.A = UnitUtils.dp2px(8.0d);
    }
}
