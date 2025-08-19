package com.ss.android.ugc.aweme.music.uipack.view.helper;

import X.C1DQS;
import Y.ARunnableS365S0100000_29;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;

/* loaded from: classes24.dex */
public class WrapLinearLayoutManager extends LinearLayoutManager {
    public RecyclerView.Adapter a;

    public WrapLinearLayoutManager(Context context) {
        super(context, 0, false);
    }

    public static void LJIJ(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WrapLinearLayoutManager_notifyDataChangeAsync");
        transmitHandler.post(new ARunnableS365S0100000_29(adapter, 5));
    }

    public final IndexOutOfBoundsException LJIJI(IndexOutOfBoundsException indexOutOfBoundsException) {
        if (this.a != null) {
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(this.a.getClass().getName());
            indexOutOfBoundsException2.initCause(indexOutOfBoundsException);
            return indexOutOfBoundsException2;
        }
        return indexOutOfBoundsException;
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
            e = e;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "olaychi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            if (this.a != null) {
                C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb = new StringBuilder();
                sb.append(this.a.getClass().getName());
                sb.append(" : ");
                if (this.a != null) {
                    e = new IllegalArgumentException(this.a.getClass().getName(), e);
                }
                sb.append(e);
                c1dqsLJIIJ.LIZ(sb.toString());
            }
        } catch (IndexOutOfBoundsException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.uip.v.h.wra1", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(this.a.getClass().getName() + " : " + LJIJI(e2));
            }
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mu.uip.v.h.wra1", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(this.a.getClass().getName() + " : " + e3);
                LJIJ(this.a);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "com_ss_android_ugc_aweme_music_uipack_view_helper_WrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "com_ss_android_ugc_aweme_music_uipack_view_helper_WrapLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "com_ss_android_ugc_aweme_music_uipack_view_helper_WrapLinearLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(this.a.getClass().getName() + " : " + LJIJI(e));
                return 0;
            }
            return 0;
        }
    }

    public final int LJIIZILJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "com_ss_android_ugc_aweme_music_uipack_view_helper_WrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(this.a.getClass().getName() + " : " + LJIJI(e));
            }
            return 0;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.uip.v.h.wra1", "com_ss_android_ugc_aweme_music_uipack_view_helper_WrapLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(this.a.getClass().getName() + " : " + e2);
                LJIJ(this.a);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "ofocseafai", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (this.a != null) {
                C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getClass().getName());
                sb.append(" : ");
                sb.append(LJIJI(e));
                c1dqsLJIIJ.LIZ(StringBuilderCache.release(sb));
                return null;
            }
            return null;
        }
    }
}
