package com.bytedance.timonbase.scene.silenceimpl;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;

/* loaded from: classes32.dex */
public final class TouchEventCallback {
    public static final TouchEventCallback LIZIZ = new TouchEventCallback();
    public static final Function1<? super MotionEvent, Unit> LIZ = AFLambdaS395S0000000_37.get$arr$(48);

    public final void onTouchEvent(MotionEvent motionEvent) {
        LIZ.invoke(motionEvent);
    }
}
