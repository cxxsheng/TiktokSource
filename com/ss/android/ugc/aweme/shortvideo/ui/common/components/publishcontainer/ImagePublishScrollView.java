package com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer;

import X.InterfaceC1749906mU;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import androidx.core.view.GestureDetectorCompat;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ImagePublishScrollView extends ScrollView {
    public float a;
    public float b;
    public float c;
    public boolean d;
    public final Lazy e;
    public InterfaceC1749906mU f;
    public boolean g;
    public GestureDetectorCompat h;

    public final GestureDetectorCompat getGestureDetector() {
        return this.h;
    }

    private final int getMTouchSlop() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final void setGestureDetector(GestureDetectorCompat gestureDetectorCompat) {
        this.h = gestureDetectorCompat;
    }

    public final void setOnScrollListener(InterfaceC1749906mU interfaceC1749906mU) {
        this.f = interfaceC1749906mU;
    }

    @Override // android.widget.ScrollView
    public final int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        super.computeScrollDeltaToGetChildRectOnScreen(rect);
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.core.view.GestureDetectorCompat r0 = r6.h
            if (r0 == 0) goto Lc
            r0.onTouchEvent(r7)
        Lc:
            boolean r0 = r6.g
            java.lang.String r4 = "c.s.a.u.aw.sho.ui.com.com7.pub22.ima96"
            java.lang.String r3 = "1"
            r5 = 0
            if (r0 != 0) goto Lb9
            int r2 = r7.getAction()
            r1 = 1
            if (r2 == r1) goto L8e
            r0 = 2
            if (r2 == r0) goto L23
            r0 = 3
            if (r2 == r0) goto L8e
            goto L90
        L23:
            boolean r0 = r6.d
            if (r0 == 0) goto L3e
            float r0 = r7.getX()
            r6.a = r0
            float r0 = r7.getY()
            r6.b = r0
            r7.getX()
            float r0 = r7.getY()
            r6.c = r0
            r6.d = r5
        L3e:
            float r1 = r7.getX()
            float r0 = r6.a
            float r1 = r1 - r0
            float r5 = java.lang.Math.abs(r1)
            float r2 = r7.getY()
            float r0 = r6.b
            float r0 = r2 - r0
            float r1 = java.lang.Math.abs(r0)
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L6f
            float r1 = r6.b
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7c
            float r0 = r6.c
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L7c
            X.06mU r0 = r6.f
            if (r0 == 0) goto L6f
            r0.LJIJI()
        L6f:
            float r0 = r7.getX()
            r6.a = r0
            float r0 = r7.getY()
            r6.b = r0
            goto L90
        L7c:
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L6f
            float r0 = r6.c
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6f
            X.06mU r0 = r6.f
            if (r0 == 0) goto L6f
            r0.LJJIJIIJI()
            goto L6f
        L8e:
            r6.d = r1
        L90:
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Throwable -> L9c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L9c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9c
            goto Lab
        L9c:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_ImagePublishScrollView__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r1)
        Lab:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto Lb3
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        Lb3:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r5 = r1.booleanValue()
        Lb9:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto Lde
            boolean r5 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld5
            if (r0 == 0) goto Ldd
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld5
            if (r0 == 0) goto Ldd
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Ld5
            return r5
        Ld5:
            r2 = move-exception
            java.lang.String r1 = "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_ImagePublishScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
        Ldd:
            return r5
        Lde:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer.ImagePublishScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePublishScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 537));
    }
}
