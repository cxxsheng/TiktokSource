package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC2139608Jr;
import X.C0XNL;
import X.InterfaceC1313910kBe;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class FeedSwipeRefreshLayout extends DoubleBallSwipeRefreshLayout {
    public boolean H0;
    public RecyclerView L0;
    public InterfaceC1313910kBe P0;
    public boolean V0;
    public AbstractC2139608Jr W;

    public FeedSwipeRefreshLayout() {
        throw null;
    }

    public void setCanTouch(boolean z) {
        this.H0 = z;
    }

    public void setCanTouchForLimit(boolean z) {
        this.V0 = z;
    }

    public void setInterceptPredicate(InterfaceC1313910kBe interfaceC1313910kBe) {
        this.P0 = interfaceC1313910kBe;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.L0 = recyclerView;
    }

    public void setViewPager(AbstractC2139608Jr abstractC2139608Jr) {
        this.W = abstractC2139608Jr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC2139608Jr abstractC2139608Jr;
        RecyclerView recyclerView;
        InterfaceC1313910kBe interfaceC1313910kBe;
        boolean z = true;
        if (!this.H0 || !this.V0 || (((abstractC2139608Jr = this.W) != null && abstractC2139608Jr.getAdapter() != null && this.W.getAdapter().getCount() != 0 && this.W.getCurrentItem() != 0) || (((recyclerView = this.L0) != null && ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstCompletelyVisibleItemPosition() != 0) || (((interfaceC1313910kBe = this.P0) != null && !interfaceC1313910kBe.enableIntercept()) || !super.onInterceptTouchEvent(motionEvent))))) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.FeedSwipeRefreshLayout", "com_ss_android_ugc_aweme_feed_widget_FeedSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC2139608Jr abstractC2139608Jr;
        int currentItem;
        boolean z = false;
        if (motionEvent.getAction() != 0) {
            if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.u && (abstractC2139608Jr = this.W) != null && abstractC2139608Jr.getCurrentItem() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event: ");
                sb.append(motionEvent.getAction());
                sb.append(" currentItem: ");
                AbstractC2139608Jr abstractC2139608Jr2 = this.W;
                if (abstractC2139608Jr2 != null) {
                    currentItem = abstractC2139608Jr2.getCurrentItem();
                } else {
                    currentItem = -1;
                }
                sb.append(currentItem);
                CrashlyticsWrapper.log(6, "FeedSwipeRefreshLayout", StringBuilderCache.release(sb));
            }
            AbstractC2139608Jr abstractC2139608Jr3 = this.W;
            if ((abstractC2139608Jr3 == null || abstractC2139608Jr3.getCurrentItem() <= 0) && this.H0 && this.V0 && super.onTouchEvent(motionEvent)) {
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.FeedSwipeRefreshLayout", "com_ss_android_ugc_aweme_feed_widget_FeedSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FeedSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H0 = true;
        this.V0 = true;
    }
}
