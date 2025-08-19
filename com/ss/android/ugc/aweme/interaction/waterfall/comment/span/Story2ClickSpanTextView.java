package com.ss.android.ugc.aweme.interaction.waterfall.comment.span;

import X.AbstractC1069170dou;
import X.C0XNL;
import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class Story2ClickSpanTextView extends DuxTextView {
    public ClickableSpan i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Story2ClickSpanTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, (Object) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        AbstractC1069170dou abstractC1069170dou;
        AbstractC1069170dou abstractC1069170dou2;
        AbstractC1069170dou abstractC1069170dou3;
        ClickableSpan clickableSpan;
        AbstractC1069170dou abstractC1069170dou4;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        int action = event.getAction();
        boolean z = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (clickableSpan = this.i) != null) {
                        if ((clickableSpan instanceof AbstractC1069170dou) && (abstractC1069170dou4 = (AbstractC1069170dou) clickableSpan) != null) {
                            abstractC1069170dou4.LIZ(event.getAction());
                        }
                        this.i = null;
                    }
                } else {
                    ClickableSpan clickableSpan2 = this.i;
                    if (clickableSpan2 != null && clickableSpan2 != LJIJJLI(event, ClickableSpan.class)) {
                        ClickableSpan clickableSpan3 = this.i;
                        if ((clickableSpan3 instanceof AbstractC1069170dou) && (abstractC1069170dou3 = (AbstractC1069170dou) clickableSpan3) != null) {
                            abstractC1069170dou3.LIZ(event.getAction());
                        }
                        this.i = null;
                    }
                }
            } else {
                ClickableSpan clickableSpan4 = this.i;
                if (clickableSpan4 != null && clickableSpan4 == LJIJJLI(event, ClickableSpan.class)) {
                    ClickableSpan clickableSpan5 = this.i;
                    if ((clickableSpan5 instanceof AbstractC1069170dou) && (abstractC1069170dou2 = (AbstractC1069170dou) clickableSpan5) != null) {
                        abstractC1069170dou2.LIZ(event.getAction());
                    }
                    this.i = null;
                }
            }
            z = false;
        } else {
            ClickableSpan clickableSpanLJIJJLI = LJIJJLI(event, ClickableSpan.class);
            if (clickableSpanLJIJJLI != null) {
                if ((clickableSpanLJIJJLI instanceof AbstractC1069170dou) && (abstractC1069170dou = (AbstractC1069170dou) clickableSpanLJIJJLI) != null) {
                    abstractC1069170dou.LIZ(event.getAction());
                }
                this.i = clickableSpanLJIJJLI;
            } else if (LJIJJLI(event, ClickableSpan.class) == null) {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.spa.sto58", "com_ss_android_ugc_aweme_interaction_waterfall_comment_span_Story2ClickSpanTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final <T extends ClickableSpan> T LJIJJLI(MotionEvent event, Class<T> tClass) {
        int offsetForHorizontal;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        if (!(getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int x = (((int) event.getX()) - getTotalPaddingLeft()) + getScrollX();
        int y = (((int) event.getY()) - getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        try {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            if (layout.getLineWidth(lineForVertical) < f) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 28 && (layout.getText() instanceof PrecomputedText)) {
                if (layout.getText() instanceof PrecomputedText) {
                    TextPaint paint = getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    int lineStart = layout.getLineStart(lineForVertical);
                    int lineStart2 = layout.getLineStart(lineForVertical + 1);
                    int i = lineStart + 1;
                    int i2 = lineStart2 + 1;
                    while (true) {
                        if (i >= i2) {
                            break;
                        }
                        if (paint.measureText(layout.getText(), lineStart, i) < f) {
                            i++;
                        } else {
                            lineStart = i;
                            break;
                        }
                    }
                    offsetForHorizontal = lineStart - 1;
                } else {
                    offsetForHorizontal = 0;
                }
            } else {
                offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            }
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, tClass);
            Intrinsics.checkNotNull(clickableSpanArr);
            if (clickableSpanArr.length == 0) {
                return null;
            }
            ClickableSpan clickableSpan = clickableSpanArr[0];
            if (offsetForHorizontal < spanned.getSpanStart(clickableSpan) || offsetForHorizontal > spanned.getSpanEnd(clickableSpan)) {
                return null;
            }
            return (T) clickableSpanArr[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.spa.sto58", "gpre6spa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2ClickSpanTextView(Context context, AttributeSet attributeSet, Object obj) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story2ClickSpanTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
