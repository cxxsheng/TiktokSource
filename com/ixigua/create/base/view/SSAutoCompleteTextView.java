package com.ixigua.create.base.view;

import X.C0XNL;
import X.C2233111CLq;
import X.InterfaceC2232311CIo;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes43.dex */
public class SSAutoCompleteTextView extends C2233111CLq {
    public boolean d;
    public boolean e;

    public void setOnShowListener(InterfaceC2232311CIo interfaceC2232311CIo) {
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        super.showDropDown();
    }

    @Override // android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        if (!this.d && !TextUtils.isEmpty(getText().toString().trim())) {
            if (getText() != null && getText().length() != 0) {
                return super.enoughToFilter();
            }
            return true;
        }
        if (isPopupShowing()) {
            dismissDropDown();
            return false;
        }
        return false;
    }

    public void setDropDownAlwaysVisiable(boolean z) {
        this.e = z;
    }

    public void setIsLoading(boolean z) {
        this.d = z;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (!this.e || z) {
            super.onWindowFocusChanged(z);
        }
    }

    @Override // X.C2233111CLq, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SSAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (z && (getText() == null || getText().length() == 0)) {
            setText("");
        }
        super.onFocusChanged(z, i, rect);
    }
}
