package com.ss.android.ugc.aweme.tools.infini.text.view;

import X.C0X73;
import X.C0XNL;
import X.C847660X6z;
import X.InterfaceC1386040m3z;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.sticker.text.correction.TextErrorConstraintView;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.textcorrection.Replacements;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniTextAutomaticErrorCorrectionView extends FrameLayout {
    public final C0X73 a;
    public TextCorrectResult b;
    public TextErrorConstraintView c;
    public TextStickerEditText d;
    public InterfaceC1386040m3z e;
    public View f;
    public TextView g;
    public TextView h;
    public View i;
    public boolean j;
    public boolean k;

    public final void LIZIZ() {
        InterfaceC1386040m3z interfaceC1386040m3z;
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.e;
        if (interfaceC1386040m3z2 != null && interfaceC1386040m3z2.isShowing() && (interfaceC1386040m3z = this.e) != null) {
            interfaceC1386040m3z.dismiss();
        }
        invalidate();
        this.a.LIZLLL = -1;
        View view = this.i;
        if (view != null) {
            view.setRotationX(0.0f);
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setTranslationX(0.0f);
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
    }

    public final void getTextCorrectConfig() {
        List<ErrorTextDataRes> matches;
        int size;
        int offset;
        int length;
        List<ErrorTextDataRes> matches2;
        ErrorTextDataRes errorTextDataRes;
        List<ErrorTextDataRes> matches3;
        ErrorTextDataRes errorTextDataRes2;
        List<ErrorTextDataRes> matches4;
        List<RectF> list = this.a.LIZIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        C0X73 c0x73 = this.a;
        c0x73.LIZJ = 0;
        c0x73.LIZLLL = -1;
        TextCorrectResult textCorrectResult = this.b;
        if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null && (!matches.isEmpty()) && this.d != null) {
            C0X73 c0x732 = this.a;
            TextCorrectResult textCorrectResult2 = this.b;
            if (textCorrectResult2 != null && (matches4 = textCorrectResult2.getMatches()) != null) {
                size = matches4.size();
            } else {
                size = 0;
            }
            c0x732.LIZJ = size;
            TextStickerEditText textStickerEditText = this.d;
            if (textStickerEditText != null) {
                int i = this.a.LIZJ;
                for (int i2 = 0; i2 < i; i2++) {
                    TextCorrectResult textCorrectResult3 = this.b;
                    if (textCorrectResult3 != null && (matches3 = textCorrectResult3.getMatches()) != null && (errorTextDataRes2 = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches3, i2)) != null) {
                        offset = errorTextDataRes2.getOffset();
                    } else {
                        offset = -1;
                    }
                    TextCorrectResult textCorrectResult4 = this.b;
                    if (textCorrectResult4 != null && (matches2 = textCorrectResult4.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches2, i2)) != null) {
                        length = errorTextDataRes.getLength();
                    } else {
                        length = 0;
                    }
                    RectF rectFLIZ = C847660X6z.LIZ(textStickerEditText, 0, offset, length);
                    List<RectF> list2 = this.a.LIZIZ;
                    if (list2 != null) {
                        ((ArrayList) list2).add(rectFLIZ);
                    }
                }
            }
        }
        invalidate();
    }

    public final void setEditText(TextStickerEditText textStickerEditText) {
        this.d = textStickerEditText;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.v.InfiniTextAutomaticErrorCorrectionView", "com_ss_android_ugc_aweme_tools_infini_text_view_InfiniTextAutomaticErrorCorrectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Number numberValueOf;
        InterfaceC1386040m3z interfaceC1386040m3z;
        RectF rectF;
        int iLJIIL;
        int bottom;
        float height;
        float f;
        float fLJ;
        int i;
        List<ErrorTextDataRes> matches;
        ErrorTextDataRes errorTextDataRes;
        List<Replacements> replacements;
        Replacements replacements2;
        float fLJIIL;
        View view;
        boolean z;
        View view2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        TextErrorConstraintView textErrorConstraintView = this.c;
        if (textErrorConstraintView != null) {
            textErrorConstraintView.invalidate();
        }
        C0X73 c0x73 = this.a;
        if (c0x73.LJ >= 2) {
            c0x73.LIZ = false;
        }
        TextStickerEditText textStickerEditText = this.d;
        if (textStickerEditText == null) {
            return;
        }
        Intrinsics.checkNotNull(textStickerEditText);
        int lineCount = textStickerEditText.getLineCount();
        int i2 = this.a.LJFF;
        TextStickerEditText textStickerEditText2 = this.d;
        boolean z2 = true;
        if (textStickerEditText2 != null) {
            numberValueOf = Float.valueOf(textStickerEditText2.getTextSize());
        } else {
            numberValueOf = 1;
        }
        if (lineCount <= i2 / numberValueOf.intValue() && this.a.LIZ) {
            TextErrorConstraintView textErrorConstraintView2 = this.c;
            String value = null;
            if (textErrorConstraintView2 != null) {
                TextStickerEditText textStickerEditText3 = this.d;
                Intrinsics.checkNotNull(textStickerEditText3);
                C0X73 c0x732 = this.a;
                boolean z3 = this.j;
                boolean z4 = this.k;
                InterfaceC1386040m3z interfaceC1386040m3z2 = this.e;
                if (interfaceC1386040m3z2 != null && interfaceC1386040m3z2.isShowing()) {
                    z = true;
                } else {
                    z = false;
                }
                Object parent = getParent();
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    view2.getBottom();
                }
                textErrorConstraintView2.LIZ(textStickerEditText3, c0x732, z3, z4, z, 0, this.b, null);
            }
            if (this.a.LIZLLL != -1 && (interfaceC1386040m3z = this.e) != null && !interfaceC1386040m3z.isShowing()) {
                C0X73 c0x733 = this.a;
                List<RectF> list = c0x733.LIZIZ;
                if (list == null || (rectF = (RectF) CollectionsKt___CollectionsKt.getOrNull(list, c0x733.LIZLLL)) == null) {
                    rectF = new RectF();
                }
                float f2 = rectF.bottom;
                InterfaceC1386040m3z interfaceC1386040m3z3 = this.e;
                if (interfaceC1386040m3z3 != null) {
                    iLJIIL = interfaceC1386040m3z3.LJIIL();
                } else {
                    iLJIIL = 0;
                }
                float f3 = f2 + iLJIIL;
                Object parent2 = getParent();
                if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                    bottom = view.getBottom();
                } else {
                    bottom = 0;
                }
                if (f3 <= bottom - 16.0f) {
                    z2 = false;
                }
                int iWidth = (int) ((rectF.left + (rectF.width() * 0.5f)) - (getWidth() * 0.5f));
                if (z2) {
                    height = rectF.top;
                    f = 8.0f;
                } else {
                    height = rectF.bottom - getHeight();
                    f = 24.0f;
                }
                int i3 = (int) (height - f);
                float fLJ2 = 0.0f;
                if (z2) {
                    View view3 = this.i;
                    if (view3 != null) {
                        view3.setRotationX(180.0f);
                    }
                    View view4 = this.i;
                    if (view4 != null) {
                        InterfaceC1386040m3z interfaceC1386040m3z4 = this.e;
                        if (interfaceC1386040m3z4 != null) {
                            fLJIIL = interfaceC1386040m3z4.LJIIL();
                        } else {
                            fLJIIL = 0.0f;
                        }
                        view4.setTranslationY(fLJIIL - 2.0f);
                    }
                }
                float fWidth = rectF.left + (rectF.width() * 0.5f);
                if (this.e != null) {
                    fLJ = r2.LJ() * 0.5f;
                } else {
                    fLJ = 0.0f;
                }
                float f4 = fWidth - fLJ;
                float fWidth2 = rectF.left + (rectF.width() * 0.5f);
                if (this.e != null) {
                    fLJ2 = r2.LJ() * 0.5f;
                }
                float f5 = fWidth2 + fLJ2;
                if (f4 < 16.0f) {
                    iWidth += (int) (16.0f - f4);
                    View view5 = this.i;
                    if (view5 != null) {
                        view5.setTranslationX(f4 - 16.0f);
                    }
                } else if (f5 > getWidth() - 16.0f) {
                    iWidth += (int) ((getWidth() - 16.0f) - f5);
                    View view6 = this.i;
                    if (view6 != null) {
                        view6.setTranslationX((f5 + 16.0f) - getWidth());
                    }
                }
                TextView textView = this.g;
                if (textView != null) {
                    TextCorrectResult textCorrectResult = this.b;
                    if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null && (errorTextDataRes = (ErrorTextDataRes) CollectionsKt___CollectionsKt.getOrNull(matches, this.a.LIZLLL)) != null && (replacements = errorTextDataRes.getReplacements()) != null && (replacements2 = (Replacements) CollectionsKt___CollectionsKt.getOrNull(replacements, 0)) != null) {
                        value = replacements2.getValue();
                    }
                    textView.setText(value);
                }
                InterfaceC1386040m3z interfaceC1386040m3z5 = this.e;
                if (interfaceC1386040m3z5 != null) {
                    if (z2) {
                        i = 48;
                    } else {
                        i = 80;
                    }
                    interfaceC1386040m3z5.LJII(this, i, true, 0.0f, iWidth, i3);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniTextAutomaticErrorCorrectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0X73();
    }

    public final boolean LIZ(RectF rectF, MotionEvent motionEvent) {
        int top;
        View view;
        TextStickerEditText textStickerEditText = this.d;
        if (textStickerEditText == null) {
            return false;
        }
        Object parent = textStickerEditText.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            top = view.getTop();
        } else {
            top = 0;
        }
        if (rectF.left >= motionEvent.getRawX() || rectF.right <= motionEvent.getRawX()) {
            return false;
        }
        float f = top;
        if (rectF.top + f >= motionEvent.getRawY() || rectF.bottom + f <= motionEvent.getRawY()) {
            return false;
        }
        return true;
    }
}
