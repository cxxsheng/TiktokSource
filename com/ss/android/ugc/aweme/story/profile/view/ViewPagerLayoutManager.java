package com.ss.android.ugc.aweme.story.profile.view;

import X.C2289141Ec9;
import X.InterfaceC2289151EcA;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.story.profile.view.ViewPagerLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ViewPagerLayoutManager extends LinearLayoutManager {
    public final PagerSnapHelper a;
    public InterfaceC2289151EcA b;
    public RecyclerView c;
    public int d;
    public final C2289141Ec9 e;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ec9] */
    public ViewPagerLayoutManager(Context context) {
        super(context);
        this.a = new PagerSnapHelper();
        this.e = new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.1Ec9
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                InterfaceC2289151EcA interfaceC2289151EcA;
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.a.getChildCount() == 1 && (interfaceC2289151EcA = this.a.b) != null) {
                    interfaceC2289151EcA.onInitComplete();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ViewPagerLayoutManager viewPagerLayoutManager = this.a;
                if (viewPagerLayoutManager.d >= 0) {
                    InterfaceC2289151EcA interfaceC2289151EcA = viewPagerLayoutManager.b;
                    if (interfaceC2289151EcA != null) {
                        viewPagerLayoutManager.getPosition(view);
                        interfaceC2289151EcA.LIZ();
                        return;
                    }
                    return;
                }
                InterfaceC2289151EcA interfaceC2289151EcA2 = viewPagerLayoutManager.b;
                if (interfaceC2289151EcA2 == null) {
                    return;
                }
                viewPagerLayoutManager.getPosition(view);
                interfaceC2289151EcA2.LIZ();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.c = recyclerView;
        this.a.attachToRecyclerView(recyclerView);
        RecyclerView recyclerView2 = this.c;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.addOnChildAttachStateChangeListener(this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        View viewFindSnapView;
        if (i == 0 && (viewFindSnapView = this.a.findSnapView(this)) != null) {
            int position = getPosition(viewFindSnapView);
            InterfaceC2289151EcA interfaceC2289151EcA = this.b;
            if (interfaceC2289151EcA != null) {
                getItemCount();
                interfaceC2289151EcA.onPageSelected(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            this.d = i;
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.pr.v.ViewPagerLayoutManager", "com_ss_android_ugc_aweme_story_profile_view_ViewPagerLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            this.d = i;
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.pr.v.ViewPagerLayoutManager", "com_ss_android_ugc_aweme_story_profile_view_ViewPagerLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }
}
