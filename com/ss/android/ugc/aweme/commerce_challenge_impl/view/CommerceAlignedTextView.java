package com.ss.android.ugc.aweme.commerce_challenge_impl.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommerceAlignedTextView extends DmtTextView {
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceAlignedTextView", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceAlignedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float length;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        String string = getText().toString();
        Paint paint = new Paint();
        paint.setTextSize(getTextSize());
        paint.setColor(getCurrentTextColor());
        paint.setAntiAlias(true);
        float f = 2;
        int height = (int) (((getHeight() / 2) - ((paint.descent() + paint.ascent()) / f)) + 4);
        float measuredWidth = getMeasuredWidth();
        float fMeasureText = paint.measureText(string);
        if (!TextUtils.isEmpty(getText()) && getText().length() > 1) {
            length = ((measuredWidth - fMeasureText) / (string.length() - 1)) / paint.getTextSize();
        } else {
            length = 0.0f;
        }
        canvas.translate(((-length) * getTextSize()) / f, 0.0f);
        paint.setLetterSpacing(length);
        canvas.drawText(string, 0.0f, height, paint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceAlignedTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
