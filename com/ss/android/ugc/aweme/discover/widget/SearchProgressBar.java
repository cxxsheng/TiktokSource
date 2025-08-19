package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C850710XIs;
import X.C864700XpJ;
import X.C866070XrW;
import X.RunnableC866060XrV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBarItem;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchProgressBar extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9558m = 0;
    public HorizontalScrollView a;
    public final float b;
    public C864700XpJ c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public boolean i;
    public boolean j;
    public final int k;
    public final C866070XrW l;

    public final int getCurrentPosition() {
        return this.h;
    }

    public final void LIZJ() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            SearchProgressBarItem searchProgressBarItemLIZ = LIZ(i);
            if (searchProgressBarItemLIZ != null) {
                searchProgressBarItemLIZ.LIZIZ(0.0f, false, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        C866070XrW c866070XrW;
        ConcurrentLinkedQueue<SearchProgressBarItem> concurrentLinkedQueue;
        if (SearchMixVideoViewHolderContentOptimize.LIZ()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SearchProgressBarItem) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (c866070XrW = this.l) != null && (concurrentLinkedQueue = c866070XrW.a) != 0) {
                    concurrentLinkedQueue.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeAllViews();
    }

    public final void setCurrentPosition(int i) {
        this.h = i;
    }

    public final void setContainer(HorizontalScrollView container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    public final void setProgressItemHeight(int i) {
        if (i > 0) {
            this.f = i;
        }
    }

    public final void setProgressBarConfig(C864700XpJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.c = config;
        this.i = config.LIZJ;
    }

    public final SearchProgressBarItem LIZ(int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.SearchProgressBarItem");
            return (SearchProgressBarItem) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        return null;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchProgressBar", "com_ss_android_ugc_aweme_discover_widget_SearchProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchProgressBar(Context ctx, AttributeSet attributeSet) {
        FragmentActivity fragmentActivity;
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        getContext();
        this.b = C850710XIs.LIZIZ(5);
        this.c = new C864700XpJ(0, 0, 7);
        this.f = (int) C850710XIs.LIZIZ(2);
        this.g = (int) C850710XIs.LIZIZ(20);
        this.i = true;
        this.k = 7;
        if (SearchMixVideoViewHolderContentOptimize.LIZ()) {
            Context context = getContext();
            if ((context instanceof SearchResultActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                this.l = (C866070XrW) ViewModelProviders.of(fragmentActivity).get(C866070XrW.class);
            }
        }
    }

    public final void LIZLLL(final int i, final boolean z, final boolean z2) {
        SearchProgressBarItem searchProgressBarItemLIZ;
        if (this.d > 0 && getChildCount() != this.d) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Xii
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(i, z, z2);
                }
            });
            return;
        }
        if (i == 0) {
            LIZJ();
            if (this.j) {
                TimonTransmit.android_view_View_post(this, new RunnableC866060XrV(this));
            }
        }
        boolean z3 = false;
        Iterator<Integer> it = RangesKt___RangesKt.until(0, i).iterator();
        while (it.hasNext()) {
            SearchProgressBarItem searchProgressBarItemLIZ2 = LIZ(((IntIterator) it).nextInt());
            if (searchProgressBarItemLIZ2 != null) {
                searchProgressBarItemLIZ2.LIZIZ(1.0f, false, false);
            }
        }
        Iterator<Integer> it2 = RangesKt___RangesKt.until(i + 1, getChildCount()).iterator();
        while (it2.hasNext()) {
            SearchProgressBarItem searchProgressBarItemLIZ3 = LIZ(((IntIterator) it2).nextInt());
            if (searchProgressBarItemLIZ3 != null) {
                searchProgressBarItemLIZ3.LIZIZ(0.0f, false, false);
            }
        }
        SearchProgressBarItem searchProgressBarItemLIZ4 = LIZ(i);
        if (searchProgressBarItemLIZ4 != null) {
            searchProgressBarItemLIZ4.setDrawPercentProgress(0.0f);
        }
        if (z2 && (searchProgressBarItemLIZ = LIZ(i)) != null) {
            if (i == 0) {
                z3 = true;
            }
            searchProgressBarItemLIZ.LIZIZ(1.0f, z, z3);
        }
        if (this.j && i >= this.k) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0XrU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchProgressBarItem searchProgressBarItemLIZ5 = this.a.LIZ(i);
                    if (searchProgressBarItemLIZ5 != null) {
                        SearchProgressBar searchProgressBar = this.a;
                        int i2 = i;
                        searchProgressBar.getClass();
                        int width = (searchProgressBarItemLIZ5.getWidth() + ((int) searchProgressBar.b)) * ((i2 - searchProgressBar.k) + 1);
                        HorizontalScrollView horizontalScrollView = searchProgressBar.a;
                        if (horizontalScrollView != null) {
                            horizontalScrollView.smoothScrollTo(width, 0);
                        }
                    }
                }
            });
        }
        this.h = i;
    }

    public final void LIZIZ(final int i, final float f, final long j, final boolean z) {
        float f2;
        float f3;
        if (this.d > 0 && getChildCount() != this.d) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Fws
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(i, f, j, z);
                }
            });
            return;
        }
        if (i == 0 && f == 0.0f) {
            LIZJ();
            if (this.j) {
                TimonTransmit.android_view_View_post(this, new RunnableC866060XrV(this));
            }
        }
        if (this.h != i) {
            if (f == 1.0f) {
                LIZIZ(i, 0.0f, 300L, true);
                LIZIZ(i, f, 300L, true);
            } else {
                int childCount = getChildCount();
                if (i > this.h) {
                    for (int i2 = 0; i2 < i; i2++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SearchProgressBarItem) {
                            if (i2 < i) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ((SearchProgressBarItem) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ(f3, false, false);
                        }
                    }
                } else {
                    for (int i3 = childCount - 1; -1 < i3; i3--) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof SearchProgressBarItem) {
                            if (i3 >= i) {
                                f2 = 0.0f;
                            } else {
                                f2 = 1.0f;
                            }
                            ((SearchProgressBarItem) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).LIZIZ(f2, false, false);
                        }
                    }
                }
            }
        } else {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, i).iterator();
            while (it.hasNext()) {
                SearchProgressBarItem searchProgressBarItemLIZ = LIZ(((IntIterator) it).nextInt());
                if (searchProgressBarItemLIZ != null) {
                    searchProgressBarItemLIZ.LIZIZ(1.0f, false, false);
                }
            }
            SearchProgressBarItem searchProgressBarItemLIZ2 = LIZ(i);
            if (searchProgressBarItemLIZ2 != null) {
                searchProgressBarItemLIZ2.LIZJ(f, j, z);
            }
        }
        if (this.j) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0XrT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchProgressBarItem searchProgressBarItemLIZ3 = this.a.LIZ(i);
                    if (searchProgressBarItemLIZ3 != null) {
                        SearchProgressBar searchProgressBar = this.a;
                        int i4 = i;
                        searchProgressBar.getClass();
                        int width = (searchProgressBarItemLIZ3.getWidth() + ((int) searchProgressBar.b)) * ((i4 - searchProgressBar.k) + 1);
                        HorizontalScrollView horizontalScrollView = searchProgressBar.a;
                        if (horizontalScrollView != null) {
                            horizontalScrollView.smoothScrollTo(width, 0);
                        }
                    }
                }
            });
        }
        this.h = i;
    }
}
