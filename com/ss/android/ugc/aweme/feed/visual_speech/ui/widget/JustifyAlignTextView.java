package com.ss.android.ugc.aweme.feed.visual_speech.ui.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class JustifyAlignTextView extends AppCompatTextView {
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.w.JustifyAlignTextView", "com_ss_android_ugc_aweme_feed_visual_speech_ui_widget_JustifyAlignTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getText() == null) {
            super.onDraw(canvas);
            return;
        }
        int lineCount = getLayout().getLineCount();
        for (int i2 = 0; i2 < lineCount; i2++) {
            int lineBaseline = getLayout().getLineBaseline(i2) + getPaddingTop();
            int lineStart = getLayout().getLineStart(i2);
            int lineEnd = getLayout().getLineEnd(i2);
            float desiredWidth = StaticLayout.getDesiredWidth(getText(), lineStart, lineEnd, getPaint());
            if (i2 == getLayout().getLineCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            float f = lineBaseline;
            int i3 = lineEnd - lineStart;
            if (i3 > 0) {
                float paddingLeft = getPaddingLeft();
                if (text.charAt(lineEnd - 1) == '\n') {
                    z2 = true;
                    i3--;
                } else {
                    z2 = false;
                }
                if (i3 == 1) {
                    canvas.drawText(text, lineStart, lineStart + 1, paddingLeft, f, getPaint());
                } else {
                    float measuredWidth = ((getMeasuredWidth() - desiredWidth) - getPaddingLeft()) - getPaddingRight();
                    float desiredWidth2 = StaticLayout.getDesiredWidth("我", 0, 1, getPaint());
                    if ((z2 || z) && measuredWidth >= desiredWidth2) {
                        float measuredWidth2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                        int i4 = (int) (measuredWidth2 / desiredWidth2);
                        measuredWidth = measuredWidth2 - (i4 * desiredWidth2);
                        i = i4 - 1;
                    } else {
                        i = i3 - 1;
                    }
                    float f2 = measuredWidth / i;
                    for (int i5 = 0; i5 < i3; i5++) {
                        int i6 = lineStart + i5;
                        int i7 = i6 + 1;
                        float desiredWidth3 = StaticLayout.getDesiredWidth(text, i6, i7, getPaint());
                        canvas.drawText(text, i6, i7, paddingLeft, f, getPaint());
                        paddingLeft += desiredWidth3 + f2;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JustifyAlignTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
