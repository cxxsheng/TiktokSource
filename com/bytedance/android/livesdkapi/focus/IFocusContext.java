package com.bytedance.android.livesdkapi.focus;

import X.InterfaceC639430Ovq;
import android.view.MotionEvent;

/* loaded from: classes34.dex */
public interface IFocusContext {
    void SM(InterfaceC639430Ovq interfaceC639430Ovq);

    boolean fe(MotionEvent motionEvent);

    boolean isFocusWidgetShow();

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    void setEnable(boolean z);
}
