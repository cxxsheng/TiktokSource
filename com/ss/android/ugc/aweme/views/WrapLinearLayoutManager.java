package com.ss.android.ugc.aweme.views;

import Y.ACallableS389S0100000_1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes24.dex */
public class WrapLinearLayoutManager extends LinearLayoutManager {
    public RecyclerView.Adapter a;

    public WrapLinearLayoutManager(Context context) {
        super(context);
    }

    public static void LJIIZILJ(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            return;
        }
        Task.call(new ACallableS389S0100000_1(adapter, 26), Task.UI_THREAD_EXECUTOR);
    }

    public final IndexOutOfBoundsException LJIJ(IndexOutOfBoundsException indexOutOfBoundsException) {
        if (this.a != null) {
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(this.a.getClass().getName());
            indexOutOfBoundsException2.initCause(indexOutOfBoundsException);
            return indexOutOfBoundsException2;
        }
        return indexOutOfBoundsException;
    }

    public WrapLinearLayoutManager(Context context, int i) {
        super(context, i, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IllegalArgumentException e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra1", "olaychi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            if (this.a != null) {
                String name = this.a.getClass().getName();
                if (this.a != null) {
                    e = new IllegalArgumentException(this.a.getClass().getName(), e);
                }
                CrashlyticsWrapper.catchException(name, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.wra1", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), LJIJ(e2));
            }
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.vie3.wra1", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), e3);
                LJIIZILJ(this.a);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra1", "com_ss_android_ugc_aweme_views_WrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra1", "com_ss_android_ugc_aweme_views_WrapLinearLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                if (this.a != null) {
                    CrashlyticsWrapper.catchException(this.a.getClass().getName(), LJIJ(e));
                    return iScrollHorizontallyBy;
                }
                return iScrollHorizontallyBy;
            }
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.wra1", "com_ss_android_ugc_aweme_views_WrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return iScrollHorizontallyBy;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra1", "com_ss_android_ugc_aweme_views_WrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), LJIJ(e));
            }
            return 0;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.wra1", "com_ss_android_ugc_aweme_views_WrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), e2);
                LJIIZILJ(this.a);
            }
            return 0;
        }
    }

    public WrapLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.onFocusSearchFailed(view, i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra1", "ofocseafai", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), LJIJ(e));
                return null;
            }
            return null;
        }
    }
}
