package com.ss.android.ugc.aweme.commerce.sdk.collection;

import Y.ACallableS389S0100000_1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes24.dex */
public class LocalWrapLinearLayoutManager extends LinearLayoutManager {
    public RecyclerView.Adapter a;

    public LocalWrapLinearLayoutManager(FragmentActivity fragmentActivity) {
        super(fragmentActivity, 1, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.loc12", "olaychi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        } catch (IndexOutOfBoundsException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.col1.loc12", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.col1.loc12", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollHorizontallyBy = 0;
        try {
            try {
                iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
                return iScrollHorizontallyBy;
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.loc12", "com_ss_android_ugc_aweme_commerce_sdk_collection_LocalWrapLinearLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                return iScrollHorizontallyBy;
            }
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.col1.loc12", "com_ss_android_ugc_aweme_commerce_sdk_collection_LocalWrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return iScrollHorizontallyBy;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.loc12", "com_ss_android_ugc_aweme_commerce_sdk_collection_LocalWrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.loc12", "com_ss_android_ugc_aweme_commerce_sdk_collection_LocalWrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return 0;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.col1.loc12", "com_ss_android_ugc_aweme_commerce_sdk_collection_LocalWrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), e2);
                RecyclerView.Adapter adapter = this.a;
                if (adapter != null) {
                    Task.call(new ACallableS389S0100000_1(adapter, 4), Task.UI_THREAD_EXECUTOR);
                }
            }
            return 0;
        }
    }

    public LocalWrapLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.onFocusSearchFailed(view, i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.loc12", "ofocseafai", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return null;
        }
    }
}
