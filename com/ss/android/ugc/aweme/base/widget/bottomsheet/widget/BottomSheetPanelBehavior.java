package com.ss.android.ugc.aweme.base.widget.bottomsheet.widget;

import X.InterfaceC1227100hvd;
import X.InterfaceC1228820hyP;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BottomSheetPanelBehavior<V extends View> extends ViewPagerBottomSheetBehavior<V> {
    public static final /* synthetic */ int C = 0;
    public InterfaceC1228820hyP A;
    public InterfaceC1227100hvd B;
    public boolean w;
    public final boolean x;
    public RectF y;
    public boolean z;

    public BottomSheetPanelBehavior() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior
    public final void setStateInternal(int i) {
        if (!this.w && i != this.i && i == 3) {
            return;
        }
        super.setStateInternal(i);
    }

    public BottomSheetPanelBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.w = true;
        this.x = true;
        this.B = new InterfaceC1227100hvd() { // from class: X.0hyQ
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0hyR
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2 = f - 1.0f;
                        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior
    public final ViewDragHelper LJI(CoordinatorLayout parent, ViewDragHelper.Callback callback) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1227100hvd interpolatorFactory = this.B;
        Intrinsics.checkNotNullParameter(interpolatorFactory, "interpolatorFactory");
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(parent, callback);
        try {
            Field declaredField = viewDragHelperCreate.getClass().getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(viewDragHelperCreate, new OverScroller(parent.getContext(), interpolatorFactory.create()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.bot2.w.bot35", "c", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Intrinsics.checkNotNull(viewDragHelperCreate);
        return viewDragHelperCreate;
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.w) {
            float y = event.getY();
            int i = this.f8659t;
            if (y - i < 0.0f && Math.abs(i - event.getY()) > this.j.getTouchSlop()) {
                return true;
            }
        }
        return super.onTouchEvent(parent, child, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ee  */
    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r18, V r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.widget.bottomsheet.widget.BottomSheetPanelBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }
}
