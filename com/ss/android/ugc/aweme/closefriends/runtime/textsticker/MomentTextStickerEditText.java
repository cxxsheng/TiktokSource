package com.ss.android.ugc.aweme.closefriends.runtime.textsticker;

import X.C0XNL;
import X.InterfaceC835460WjF;
import android.content.Context;
import android.text.Editable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MomentTextStickerEditText extends TextStickerEditText {
    public InterfaceC835460WjF A;

    public MomentTextStickerEditText() {
        throw null;
    }

    public final InterfaceC835460WjF getOnBackPressedListener() {
        return this.A;
    }

    public final List<String> getTextStr() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(getText())) {
            return new ArrayList();
        }
        Layout layout = getLayout();
        String strValueOf = String.valueOf(getText());
        int lineCount = getLineCount();
        int i = 0;
        int i2 = 0;
        while (i < lineCount) {
            int lineEnd = layout.getLineEnd(i);
            String strSubstring = strValueOf.substring(i2, lineEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            i++;
            i2 = lineEnd;
        }
        return arrayList;
    }

    public final void setOnBackPressedListener(InterfaceC835460WjF interfaceC835460WjF) {
        this.A = interfaceC835460WjF;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        InterfaceC835460WjF interfaceC835460WjF;
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && (interfaceC835460WjF = this.A) != null) {
            interfaceC835460WjF.onBackPressed();
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.MomentTextStickerEditText", "com_ss_android_ugc_aweme_closefriends_runtime_textsticker_MomentTextStickerEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MomentTextStickerEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int height;
        super.onMeasure(i, i2);
        Editable text = getText();
        if (text != null && text.length() != 0) {
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (layout != null) {
                height = layout.getHeight();
            } else {
                height = 0;
            }
            setMeasuredDimension(measuredWidth, height + getPaddingTop() + getPaddingBottom());
            if (getLayerType() == 1) {
                Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
                int measuredWidth2 = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                if (measuredWidth2 > 0 && measuredHeight > 0 && measuredWidth2 * 4 * measuredHeight > ViewConfiguration.get(r6).getScaledMaximumDrawingCacheSize()) {
                    setLayerType(0, null);
                }
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int height;
        float measuredHeight;
        View view;
        super.onLayout(z, i, i2, i3, i4);
        Object parent = getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            height = (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom();
        } else {
            height = getResources().getDisplayMetrics().heightPixels;
        }
        if (getMeasuredHeight() > 0 && getMeasuredHeight() > height) {
            measuredHeight = height / getMeasuredHeight();
        } else {
            measuredHeight = 1.0f;
        }
        setScaleX(measuredHeight);
        setScaleY(measuredHeight);
    }
}
