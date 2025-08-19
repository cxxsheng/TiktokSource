package com.bytedance.android.shopping.anchorv3.detail.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.ECHorizontalScrollView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHorizontalScrollView extends HorizontalScrollView {
    public boolean a;
    public Function0<Unit> b;
    public int c;
    public OverScroller d;

    public final void setOnScrollBeginListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.a = true;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.ECHorizontalScrollView", "com_bytedance_android_shopping_anchorv3_detail_widget_ECHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0O2V
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                int scrollX = this.a.getScrollX();
                ECHorizontalScrollView eCHorizontalScrollView = this.a;
                if (scrollX != eCHorizontalScrollView.c && eCHorizontalScrollView.a) {
                    eCHorizontalScrollView.c = eCHorizontalScrollView.getScrollX();
                    ECHorizontalScrollView eCHorizontalScrollView2 = this.a;
                    eCHorizontalScrollView2.a = false;
                    Function0<Unit> function0 = eCHorizontalScrollView2.b;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        });
    }
}
