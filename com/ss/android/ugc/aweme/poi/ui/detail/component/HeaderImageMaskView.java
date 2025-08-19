package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HeaderImageMaskView extends View {
    public Drawable a;
    public final Drawable b;
    public int c;

    public final void LIZ() {
        this.a = getCityImageMask();
    }

    private final Drawable getCityImageMask() {
        return DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(353));
    }

    public final void setHalfMaskHeight(int i) {
        if (i >= 0 && this.c != i) {
            this.c = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.hea21", "com_ss_android_ugc_aweme_poi_ui_detail_component_HeaderImageMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            try {
                Drawable drawable = this.a;
                if (drawable != null) {
                    drawable.setBounds(0, 0, measuredWidth, measuredHeight);
                }
                Drawable drawable2 = this.a;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
                int i = this.c;
                if (i > 0 && measuredHeight > i) {
                    Drawable drawable3 = this.b;
                    if (drawable3 != null) {
                        drawable3.setBounds(0, measuredHeight - i, measuredWidth, measuredHeight);
                    }
                    Drawable drawable4 = this.b;
                    if (drawable4 != null) {
                        drawable4.draw(canvas);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.hea21", "odra", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderImageMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = (int) UIUtils.dip2Px(context, 0.0f);
        this.a = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084c90);
        this.b = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084c8f);
    }
}
