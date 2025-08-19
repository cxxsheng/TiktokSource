package com.bytedance.ies.ugc.aweme.hangout.feed.widget;

import X.C0XNL;
import X.C105Y;
import X.C20293114Lu;
import X.InterfaceC202449143g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CustomSwipeRefreshLayout extends FeedSwipeRefreshLayout {
    public C20293114Lu b1;
    public boolean g1;

    public final void setShowXTab(boolean z) {
        this.g1 = z;
    }

    public final void setPageVM(C20293114Lu pageVM) {
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.b1 = pageVM;
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout
    public void setOnSwipeChangeListener(final InterfaceC202449143g interfaceC202449143g) {
        InterfaceC202449143g interfaceC202449143g2;
        if (interfaceC202449143g != null) {
            interfaceC202449143g2 = new InterfaceC202449143g(interfaceC202449143g) { // from class: X.14GG
                public final InterfaceC202449143g LIZ;

                @Override // X.InterfaceC202449143g
                public final void onRefreshStartManually() {
                    this.LIZ.onRefreshStartManually();
                }

                @Override // X.InterfaceC202449143g
                public final void onRefreshFinish() {
                    C105Y.LIZ(this, "onRefreshFinish");
                    this.LIZ.onRefreshFinish();
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndRefresh() {
                    this.LIZ.onReleaseAndRefresh();
                    C105Y.LIZ(this, "onReleaseAndRefresh");
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndScrollBack() {
                    this.LIZ.onReleaseAndScrollBack();
                    C105Y.LIZ(this, "onReleaseAndScrollBack");
                }

                @Override // X.InterfaceC202449143g
                public final void LIZ(boolean z) {
                    this.LIZ.LIZ(z);
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC202449143g, "original");
                    this.LIZ = interfaceC202449143g;
                }

                @Override // X.InterfaceC202449143g
                public final void onOverScroll(float f, float f2) {
                    this.LIZ.onOverScroll(f, f2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("distance: ");
                    sb.append(f);
                    sb.append(", percent: ");
                    sb.append(f2);
                    C105Y.LIZ(this, StringBuilderCache.release(sb));
                }
            };
        } else {
            interfaceC202449143g2 = null;
        }
        super.setOnSwipeChangeListener(interfaceC202449143g2);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C20293114Lu c20293114Lu = this.b1;
        if (c20293114Lu != null) {
            c20293114Lu.e.setValue(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout, com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.w.CustomSwipeRefreshLayout", "com_bytedance_ies_ugc_aweme_hangout_feed_widget_CustomSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.g1 && super.onStartNestedScroll(child, target, i)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchNestedScroll ");
        sb.append(i2);
        sb.append("  ");
        sb.append(i4);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        return super.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedScroll: ");
        sb.append(i2);
        sb.append(' ');
        sb.append(i4);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        super.onNestedScroll(target, i, i2, i3, i4);
    }
}
