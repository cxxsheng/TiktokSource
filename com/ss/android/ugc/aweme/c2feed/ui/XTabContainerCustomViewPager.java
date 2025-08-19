package com.ss.android.ugc.aweme.c2feed.ui;

import X.C0XNL;
import X.InterfaceC2205911BFa;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.feed.ui.CustomViewPager;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class XTabContainerCustomViewPager extends CustomViewPager {
    public final Lazy H0;
    public InterfaceC2205911BFa L0;

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager
    public final boolean LIZJ(View view, boolean z, int i, int i2, int i3) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return true;
    }

    private final C2PreviewViewModel getC2PreviewViewModel() {
        return (C2PreviewViewModel) this.H0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager, X.InterfaceC2207861BMn
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        setCurrentItem(i, false);
    }

    public final void setOnCustomViewPagerScrollListener(InterfaceC2205911BFa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.L0 = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C2PreviewViewModel c2PreviewViewModel = getC2PreviewViewModel();
        if (c2PreviewViewModel != null && c2PreviewViewModel.bl1() && ev.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        C2PreviewViewModel c2PreviewViewModel = getC2PreviewViewModel();
        if (c2PreviewViewModel != null && c2PreviewViewModel.bl1()) {
            super.onTouchEvent(motionEvent);
        }
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.ui.XTabContainerCustomViewPager", "com_ss_android_ugc_aweme_c2feed_ui_XTabContainerCustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        C2PreviewViewModel c2PreviewViewModel = getC2PreviewViewModel();
        boolean zOnInterceptTouchEvent = false;
        if (c2PreviewViewModel != null && c2PreviewViewModel.bl1()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.ui.XTabContainerCustomViewPager", "com_ss_android_ugc_aweme_c2feed_ui_XTabContainerCustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XTabContainerCustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setChildrenDrawingOrderEnabled(true);
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(context, 163));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager, android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int currentItem = getCurrentItem();
        if (currentItem >= 0 && currentItem < i) {
            if (i2 == currentItem) {
                return i - 1;
            }
            if (i2 == i - 1) {
                return currentItem;
            }
        }
        return i2;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager
    public final void LJ(float f, float f2, int i) {
        InterfaceC2205911BFa interfaceC2205911BFa = this.L0;
        if (interfaceC2205911BFa != null) {
            interfaceC2205911BFa.LIZ(f, f2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.CustomViewPager
    public final void LJIIJ(int i, int i2, int i3, int i4, boolean z, float f, float f2) {
        InterfaceC2205911BFa interfaceC2205911BFa = this.L0;
        if (interfaceC2205911BFa != null) {
            interfaceC2205911BFa.LIZIZ(i, i2, i3, i4, z, f, f2);
        }
    }
}
