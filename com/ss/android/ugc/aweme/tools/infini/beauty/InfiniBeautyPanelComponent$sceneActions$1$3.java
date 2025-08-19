package com.ss.android.ugc.aweme.tools.infini.beauty;

import android.view.MotionEvent;
import androidx.core.view.GestureDetectorCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<MotionEvent, Boolean> {
    public InfiniBeautyPanelComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniBeautyPanelComponent.class, "handleGesture", "handleGesture(Landroid/view/MotionEvent;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(MotionEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((GestureDetectorCompat) ((InfiniBeautyPanelComponent) this.receiver).I.getValue()).onTouchEvent(p0);
        return Boolean.TRUE;
    }
}
