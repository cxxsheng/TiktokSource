package com.ss.android.ugc.aweme.tools.imagetemplate.widget;

import X.C0XNL;
import X.C841510Wt0;
import X.InterfaceC841520Wt1;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TextWatcherEditText extends AppCompatEditText {
    public final Lazy a;
    public final C841510Wt0 b;
    public InterfaceC841520Wt1 c;

    public final InterfaceC841520Wt1 getOnTextChangeListener() {
        return this.c;
    }

    private final InputMethodManager getMIMManager() {
        return (InputMethodManager) this.a.getValue();
    }

    public final void LIZ() {
        clearFocus();
        getMIMManager().hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final void LIZIZ() {
        requestFocus();
        getMIMManager().showSoftInput(this, 0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeTextChangedListener(this.b);
    }

    public final void setOnTextChangeListener(InterfaceC841520Wt1 interfaceC841520Wt1) {
        this.c = interfaceC841520Wt1;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.w.TextWatcherEditText", "com_ss_android_ugc_aweme_tools_imagetemplate_widget_TextWatcherEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Wt0, android.text.TextWatcher] */
    public TextWatcherEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 810));
        ?? r0 = new TextWatcher() { // from class: X.0Wt0
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                InterfaceC841520Wt1 onTextChangeListener = this.a.getOnTextChangeListener();
                if (onTextChangeListener != null) {
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    onTextChangeListener.LIZ(string);
                }
            }
        };
        this.b = r0;
        addTextChangedListener(r0);
    }
}
