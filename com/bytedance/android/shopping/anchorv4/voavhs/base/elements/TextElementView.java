package com.bytedance.android.shopping.anchorv4.voavhs.base.elements;

import X.C04WG;
import X.C0CTL;
import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.base.Highlight;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TextElementView extends AppCompatTextView implements ActionHubAccessor, C0CTL {
    public InterfaceC319430CXi a;
    public String b;
    public TextElement c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextElementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final TextElement getDescriptionVO() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        TextElement textElement = this.c;
        if (textElement != null) {
            return textElement.getAction();
        }
        return null;
    }

    @Override // X.C0CTL
    public String getViewTag() {
        TextElement textElement = this.c;
        if (textElement != null) {
            return textElement.getTag();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float fFloatValue;
        FontStyle fontStyle;
        Float verticalOffSet;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        TextElement textElement = this.c;
        if (textElement != null && (fontStyle = textElement.getFontStyle()) != null && (verticalOffSet = fontStyle.getVerticalOffSet()) != null) {
            fFloatValue = verticalOffSet.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        canvas.translate(0.0f, fFloatValue);
        super.onDraw(canvas);
        canvas.restore();
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.tex42", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_TextElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTextWithHighlight(TextElement textElement) {
        Object objCreateFailure;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        List<Highlight> highlights = textElement.getHighlights();
        if (highlights != null && !highlights.isEmpty()) {
            try {
                SpannableString spannableString = new SpannableString(textElement.getText());
                for (Highlight highlight : textElement.getHighlights()) {
                    FontStyle highlightStyle = highlight.getHighlightStyle();
                    if (highlightStyle != null) {
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C04WG.LIZ(0, highlightStyle.getTextColor()));
                        Integer start = highlight.getStart();
                        if (start != null) {
                            iIntValue = start.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer end = highlight.getEnd();
                        if (end != null) {
                            iIntValue2 = end.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIntValue, iIntValue2 + 1, 18);
                        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(C357840Dtj.LIZIZ(Float.valueOf(highlightStyle.getFontSize())));
                        Integer start2 = highlight.getStart();
                        if (start2 != null) {
                            iIntValue3 = start2.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        Integer end2 = highlight.getEnd();
                        if (end2 != null) {
                            iIntValue4 = end2.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, absoluteSizeSpan, iIntValue3, iIntValue4 + 1, 18);
                    }
                }
                setText(spannableString);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.ba.ele.tex42", "setewhig1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                setText(textElement.getText());
                return;
            }
            return;
        }
        setText(textElement.getText());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r11) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView.LJIJJ(com.bytedance.android.shopping.anchorv4.dto.elements.TextElement):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextElementView(Context context, AttributeSet attributeSet, String str, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        str = (i & 16) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = null;
        this.b = str;
        setIncludeFontPadding(false);
        setGravity(16);
    }
}
