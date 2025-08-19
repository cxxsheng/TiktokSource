package com.bytedance.android.livesdkapi.drawer;

import android.view.ViewGroup;

/* loaded from: classes49.dex */
public interface ILiveDoubleBallSwipeRefreshLayout {

    /* loaded from: classes46.dex */
    public interface OnRefreshListener {
        void onRefresh();
    }

    ViewGroup getView();

    boolean isRefreshing();

    void setEnabledPull(boolean z);

    void setOnRefreshListener(OnRefreshListener onRefreshListener);

    void setRefreshing(boolean z);
}
