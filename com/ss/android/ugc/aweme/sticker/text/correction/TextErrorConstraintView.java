package com.ss.android.ugc.aweme.sticker.text.correction;

import X.C0X73;
import X.C0XNL;
import X.C847660X6z;
import X.InterfaceC709600Rlj;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextErrorConstraintView extends View {
    public TextStickerEditText a;
    public C0X73 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public TextCorrectResult g;
    public InterfaceC709600Rlj h;
    public final RectF i;
    public final Paint j;

    private final RectF getEditTextLastRect() {
        int length;
        TextStickerEditText textStickerEditText = this.a;
        if (textStickerEditText != null) {
            int i = this.f;
            Editable text = textStickerEditText.getText();
            if (text != null) {
                length = text.length() - 1;
            } else {
                length = 0;
            }
            return C847660X6z.LIZIZ(textStickerEditText, i, length);
        }
        return new RectF();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.correction.TextErrorConstraintView", "com_ss_android_ugc_aweme_sticker_text_correction_TextErrorConstraintView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.correction.TextErrorConstraintView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextErrorConstraintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C0X73();
        this.c = true;
        this.i = new RectF();
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        paint.setAlpha(NitaOptAB.OPEN_ALL);
        this.j = paint;
    }

    public final void LIZ(TextStickerEditText mEditText, C0X73 errorTextData, boolean z, boolean z2, boolean z3, int i, TextCorrectResult textCorrectResult, InterfaceC709600Rlj interfaceC709600Rlj) {
        Intrinsics.checkNotNullParameter(mEditText, "mEditText");
        Intrinsics.checkNotNullParameter(errorTextData, "errorTextData");
        this.a = mEditText;
        this.b = errorTextData;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = i;
        this.g = textCorrectResult;
        this.h = interfaceC709600Rlj;
        invalidate();
    }
}
