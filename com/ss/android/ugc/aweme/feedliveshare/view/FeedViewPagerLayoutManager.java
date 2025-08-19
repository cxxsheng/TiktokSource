package com.ss.android.ugc.aweme.feedliveshare.view;

import X.C2289121Ec7;
import X.InterfaceC2289131Ec8;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.view.FeedViewPagerLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FeedViewPagerLayoutManager extends LinearLayoutManager {
    public final PagerSnapHelper a;
    public InterfaceC2289131Ec8 b;
    public RecyclerView c;
    public int d;
    public boolean e;
    public final C2289121Ec7 f;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ec7] */
    public FeedViewPagerLayoutManager(Context context) {
        super(context);
        this.a = new PagerSnapHelper();
        this.f = new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.1Ec7
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.a.getChildCount() == 1) {
                    FeedViewPagerLayoutManager feedViewPagerLayoutManager = this.a;
                    if (!feedViewPagerLayoutManager.e) {
                        feedViewPagerLayoutManager.e = true;
                        InterfaceC2289131Ec8 interfaceC2289131Ec8 = feedViewPagerLayoutManager.b;
                        if (interfaceC2289131Ec8 != null) {
                            interfaceC2289131Ec8.onInitComplete();
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                FeedViewPagerLayoutManager feedViewPagerLayoutManager = this.a;
                if (feedViewPagerLayoutManager.d >= 0) {
                    InterfaceC2289131Ec8 interfaceC2289131Ec8 = feedViewPagerLayoutManager.b;
                    if (interfaceC2289131Ec8 != null) {
                        feedViewPagerLayoutManager.getPosition(view);
                        interfaceC2289131Ec8.LIZ();
                        return;
                    }
                    return;
                }
                InterfaceC2289131Ec8 interfaceC2289131Ec82 = feedViewPagerLayoutManager.b;
                if (interfaceC2289131Ec82 == null) {
                    return;
                }
                feedViewPagerLayoutManager.getPosition(view);
                interfaceC2289131Ec82.LIZ();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
        }
        this.a.attachToRecyclerView(recyclerView);
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.addOnChildAttachStateChangeListener(this.f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        View viewFindSnapView;
        if (i == 0 && (viewFindSnapView = this.a.findSnapView(this)) != null) {
            int position = getPosition(viewFindSnapView);
            InterfaceC2289131Ec8 interfaceC2289131Ec8 = this.b;
            if (interfaceC2289131Ec8 != null) {
                boolean z = true;
                if (position != getItemCount() - 1) {
                    z = false;
                }
                interfaceC2289131Ec8.onPageSelected(position, z);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.fee352", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            this.d = i;
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.fee352", "com_ss_android_ugc_aweme_feedliveshare_view_FeedViewPagerLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            this.d = i;
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.fee352", "com_ss_android_ugc_aweme_feedliveshare_view_FeedViewPagerLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }
}
