package com.bytedance.android.livesdk.overscroll;

import android.view.View;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;

/* loaded from: classes52.dex */
public interface IOverScrollDecor {
    void LIZ(float f, float f2, float f3, boolean z);

    boolean getAutoSlide();

    View getFooterView();

    View getHeaderView();

    boolean getLoading();

    boolean getLoadingEnable();

    IOverScrollDecoratorAdapter getOverScrollDecoratorAdapter();

    boolean getRefreshing();

    void setDefaultHeaderEnable(boolean z);

    boolean setLoading(boolean z);

    void setLoadingEnable(boolean z);

    void setOverScrollLoadMoreListener(IOverScrollLoadMoreListener iOverScrollLoadMoreListener);

    void setOverScrollRefreshListener(IOverScrollRefreshListener iOverScrollRefreshListener);

    void setOverScrollStateListener(IOverScrollStateListener iOverScrollStateListener);

    void setOverScrollUpdateListener(IOverScrollUpdateListener iOverScrollUpdateListener);

    void setRefreshEnable(boolean z);

    void setRefreshing(boolean z);
}
