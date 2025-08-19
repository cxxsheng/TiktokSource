package com.ixigua.commonui.view.recyclerview;

import X.AnonymousClass1056;
import X.C0XNL;
import X.C20287614Jr;
import X.C20287914Ju;
import X.InterfaceC20288014Jv;
import X.InterfaceC2289161EcB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ixigua.utility.MathUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ExtendRecyclerView extends RecyclerView {
    public final ArrayList<C20287914Ju> a;
    public final ArrayList<C20287914Ju> b;
    public int[] c;
    public CopyOnWriteArrayList<InterfaceC2289161EcB> d;

    public int getFooterViewsCount() {
        return this.b.size();
    }

    public int getHeaderViewsCount() {
        return this.a.size();
    }

    public int getCount() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public int getFirstVisiblePosition() {
        if (getChildCount() > 0) {
            return getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0));
        }
        return -1;
    }

    public RecyclerView.Adapter getOriginAdapter() {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter;
        RecyclerView.Adapter adapter2 = super.getAdapter();
        if (C20287614Jr.class.isInstance(adapter2) && (adapter = ((C20287614Jr) adapter2).a) != null) {
            return adapter;
        }
        return adapter2;
    }

    public int getFirstVisiblePositionWithoutHideItem() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            if (spanCount <= 0) {
                return -1;
            }
            int[] iArr = this.c;
            if (iArr == null || iArr.length < spanCount) {
                this.c = new int[spanCount];
            }
            staggeredGridLayoutManager.findFirstVisibleItemPositions(this.c);
            return MathUtils.findMin(this.c);
        }
        if (getChildCount() <= 0) {
            return -1;
        }
        return getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0));
    }

    public int getLastVisiblePosition() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            if (spanCount <= 0) {
                return -1;
            }
            int[] iArr = this.c;
            if (iArr == null || iArr.length < spanCount) {
                this.c = new int[spanCount];
            }
            staggeredGridLayoutManager.findLastVisibleItemPositions(this.c);
            return MathUtils.findMax(this.c);
        }
        if (getChildCount() <= 0) {
            return -1;
        }
        return getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, getChildCount() - 1));
    }

    public final void addFooterView(View view) {
        this.b.add(new C20287914Ju(view));
        RecyclerView.Adapter adapter = super.getAdapter();
        if (adapter != null) {
            if (!C20287614Jr.class.isInstance(adapter)) {
                setAdapter(adapter);
            }
            if (isComputingLayout()) {
                TimonTransmit.android_view_View_post(this, new AnonymousClass1056(adapter));
            } else {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public final void addHeaderView(View view) {
        this.a.add(new C20287914Ju(view));
        RecyclerView.Adapter adapter = super.getAdapter();
        if (adapter != null) {
            if (!C20287614Jr.class.isInstance(adapter)) {
                setAdapter(adapter);
            }
            if (isComputingLayout()) {
                TimonTransmit.android_view_View_post(this, new AnonymousClass1056(adapter));
            } else {
                adapter.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if ((this.a.size() > 0 || this.b.size() > 0) && !C20287614Jr.class.isInstance(adapter)) {
            adapter = new C20287614Jr(adapter, this.a, this.b);
        }
        super.setAdapter(adapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager != 0) {
            layoutManager.setItemPrefetchEnabled(false);
        }
        super.setLayoutManager(layoutManager);
        if ((layoutManager instanceof InterfaceC20288014Jv) && !CollectionUtils.isEmpty(this.d)) {
            Iterator<InterfaceC2289161EcB> it = this.d.iterator();
            while (it.hasNext()) {
                ((InterfaceC20288014Jv) layoutManager).LJIIIIZZ(it.next());
            }
            this.d.clear();
        }
    }

    public ExtendRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
    }
}
