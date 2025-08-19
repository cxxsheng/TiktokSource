package com.ss.android.ugc.aweme.detail.panel;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RefluxFollowUserBtn extends FollowUserButton {
    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.RefluxFollowUserBtn", "com_ss_android_ugc_aweme_detail_panel_RefluxFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefluxFollowUserBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.relation.view.FollowUserButton, X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        final Drawable drawable;
        super.LJIIIZ(i, i2);
        if (i == 0 && i2 == 0 && (drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f081786)) != null) {
            SpannableString spannableString = new SpannableString(" 关注");
            drawable.setBounds(0, 0, (int) UIUtils.dip2Px(getContext(), 12.0f), (int) UIUtils.dip2Px(getContext(), 12.0f));
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 6.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable, iDip2Px) { // from class: X.08af
                public final int d;
                public final int e = -2;

                {
                    this.d = iDip2Px;
                }

                @Override // com.bytedance.ies.dmt.ui.common.CenterImageSpan, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence text, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Intrinsics.checkNotNullParameter(text, "text");
                    return super.getSize(paint, text, i3, i4, fontMetricsInt) + this.d;
                }

                @Override // com.bytedance.ies.dmt.ui.common.CenterImageSpan, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Drawable drawable2 = getDrawable();
                    Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                    int i8 = (((((fontMetricsInt.descent + i6) + i6) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2)) + this.e;
                    canvas.save();
                    canvas.translate(f, i8);
                    drawable2.draw(canvas);
                    canvas.restore();
                }
            }, 0, 1, 34);
            getMTextView().setText(spannableString);
        }
    }
}
