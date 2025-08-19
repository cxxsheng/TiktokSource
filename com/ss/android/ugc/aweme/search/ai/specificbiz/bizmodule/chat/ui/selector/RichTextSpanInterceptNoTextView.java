package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.selector;

import X.C0XNL;
import X.C1209820hTl;
import X.C1209830hTm;
import X.C1210920hVX;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class RichTextSpanInterceptNoTextView extends C1210920hVX {
    public View c;
    public C1209820hTl d;
    public boolean e;

    @Override // X.C1210920hVX
    public final void LJIL() {
        View view = this.c;
        if (view != null) {
            view.performLongClick();
        }
    }

    public void setContentArea(View view) {
        this.c = view;
    }

    public void setForceHighlightForSelection(boolean z) {
        this.e = z;
    }

    @Override // X.C1210920hVX, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.sel.RichTextSpanInterceptNoTextView", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_selector_RichTextSpanInterceptNoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C1209820hTl c1209820hTl = this.d;
        if (c1209820hTl != null) {
            boolean z = this.e;
            c1209820hTl.getClass();
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.save();
            Layout layout = c1209820hTl.LIZ.getLayout();
            if (layout != null) {
                Layout layout2 = c1209820hTl.LIZ.getLayout();
                CharSequence text = null;
                if (layout2 != null) {
                    text = layout2.getText();
                }
                if (!(text instanceof Spannable) && !z) {
                    return;
                }
                C1209830hTm c1209830hTm = c1209820hTl.LIZIZ.LJIIIZ;
                int i = c1209830hTm.LIZ;
                int i2 = c1209830hTm.LIZIZ;
                if (i < 0 || i2 < 0) {
                    return;
                }
                if (c1209820hTl.LIZJ == null) {
                    c1209820hTl.LIZJ = new Path();
                }
                Path path = c1209820hTl.LIZJ;
                if (path != null) {
                    path.reset();
                }
                Layout layout3 = c1209820hTl.LIZ.getLayout();
                if (layout3 != null) {
                    layout3.getSelectionPath(i, i2, c1209820hTl.LIZJ);
                }
                if (c1209820hTl.LIZLLL == null) {
                    Paint paint = new Paint(1);
                    c1209820hTl.LIZLLL = paint;
                    paint.setColor(c1209820hTl.LIZ.getHighlightColor());
                    Paint paint2 = c1209820hTl.LIZLLL;
                    if (paint2 != null) {
                        paint2.setStyle(Paint.Style.FILL);
                    }
                }
                Path path2 = c1209820hTl.LIZJ;
                if (path2 == null) {
                    return;
                }
                canvas.translate(c1209820hTl.LIZ.getTotalPaddingLeft(), c1209820hTl.LIZ.getTotalPaddingTop());
                layout.draw(canvas, path2, c1209820hTl.LIZLLL, 0);
                canvas.restore();
            }
        }
    }

    public RichTextSpanInterceptNoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
