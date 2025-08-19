package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import X.C174300ew;
import X.C1919370zwC;
import X.C21594819Wl;
import X.C2234771CSa;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABOptLongClickSpecialString;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class RichTextSpanInterceptNoTextView extends SpanInterceptNoTextView {
    public View c;
    public C2234771CSa d;
    public boolean e;
    public boolean f;
    public String g;

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.SpanInterceptNoTextView
    public final void LJIL() {
        View view = this.c;
        if (view != null) {
            view.performLongClick();
        }
    }

    private int getMaxAdaptEllipseWidth() {
        Integer num;
        Map<String, Integer> maxAdaptEllipsizeEndWidthMap = IMKevaConfig.get().getMaxAdaptEllipsizeEndWidthMap();
        if (maxAdaptEllipsizeEndWidthMap == null || (num = maxAdaptEllipsizeEndWidthMap.get(this.g)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return num.intValue();
    }

    public void setContentArea(View view) {
        this.c = view;
    }

    public void setForceHighlightForSelection(boolean z) {
        this.e = z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.SpanInterceptNoTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.RichTextSpanInterceptNoTextView", "com_ss_android_ugc_aweme_im_sdk_widget_RichTextSpanInterceptNoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C2234771CSa c2234771CSa = this.d;
        if (c2234771CSa != null) {
            boolean z = this.e;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.save();
            Layout layout = c2234771CSa.LIZ.getLayout();
            if (layout != null) {
                if (!((C1919370zwC) ABOptLongClickSpecialString.LIZIZ.getValue()).LIZ() || c2234771CSa.LIZIZ.LJIILIIL) {
                    Layout layout2 = c2234771CSa.LIZ.getLayout();
                    CharSequence text = null;
                    if (layout2 != null) {
                        text = layout2.getText();
                    }
                    if (!(text instanceof Spannable) && !z) {
                        return;
                    }
                    int i = c2234771CSa.LIZIZ.getSelectionInfo().start;
                    int i2 = c2234771CSa.LIZIZ.getSelectionInfo().end;
                    if (i < 0 || i2 < 0) {
                        return;
                    }
                    if (c2234771CSa.LIZJ == null) {
                        c2234771CSa.LIZJ = new Path();
                    }
                    Path path = c2234771CSa.LIZJ;
                    if (path != null) {
                        path.reset();
                    }
                    c2234771CSa.LIZ.getLayout().getSelectionPath(i, i2, c2234771CSa.LIZJ);
                    if (c2234771CSa.LIZLLL == null) {
                        Paint paint = new Paint(1);
                        c2234771CSa.LIZLLL = paint;
                        paint.setColor(c2234771CSa.LIZ.getHighlightColor());
                        Paint paint2 = c2234771CSa.LIZLLL;
                        if (paint2 != null) {
                            paint2.setStyle(Paint.Style.FILL);
                        }
                    }
                    Path path2 = c2234771CSa.LIZJ;
                    if (path2 == null) {
                        return;
                    }
                    canvas.translate(c2234771CSa.LIZ.getTotalPaddingLeft(), c2234771CSa.LIZ.getTotalPaddingTop());
                    if (C174300ew.LIZ) {
                        Paint paint3 = c2234771CSa.LIZLLL;
                        Intrinsics.checkNotNull(paint3);
                        canvas.drawPath(path2, paint3);
                    } else {
                        layout.draw(canvas, path2, c2234771CSa.LIZLLL, 0);
                    }
                }
                canvas.restore();
            }
        }
    }

    public RichTextSpanInterceptNoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.SpanInterceptNoTextView
    public final boolean LJJ(int i, MotionEvent motionEvent) {
        return super.LJJ(i, motionEvent);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (ABIMExperienceOptPart1.LJIILLIIL().LIZ().LJFF()) {
            Layout layout = getLayout();
            int lineCount = layout.getLineCount();
            float f = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                float lineMax = layout.getLineMax(i3);
                if (lineMax > f) {
                    f = lineMax;
                }
            }
            setMeasuredDimension(((int) Math.ceil(f)) + getCompoundPaddingLeft() + getCompoundPaddingRight(), getMeasuredHeight());
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence != null && this.f) {
            Layout layout = getLayout();
            if (layout != null && this.f && layout.getLineCount() > 1) {
                Map<String, Integer> maxAdaptEllipsizeEndWidthMap = IMKevaConfig.get().getMaxAdaptEllipsizeEndWidthMap();
                if (maxAdaptEllipsizeEndWidthMap == null) {
                    maxAdaptEllipsizeEndWidthMap = new HashMap<>();
                }
                Integer num = maxAdaptEllipsizeEndWidthMap.get(this.g);
                if (num == null || !num.equals(Integer.valueOf(getWidth()))) {
                    maxAdaptEllipsizeEndWidthMap.put(this.g, Integer.valueOf(getWidth()));
                    IMKevaConfig.get().setMaxAdaptEllipsizeEndWidthMap(maxAdaptEllipsizeEndWidthMap);
                }
            }
            super.setText(C21594819Wl.LIZIZ(SpannableStringBuilder.valueOf(charSequence), getPaint(), getMaxAdaptEllipseWidth(), getMaxLines(), 0, 0), bufferType);
            return;
        }
        super.setText(charSequence, bufferType);
    }

    public RichTextSpanInterceptNoTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.g = "";
    }
}
