package com.scwang.smartrefresh.layout.api;

import X.InterfaceC564930Lyy;
import android.view.ViewGroup;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;

/* loaded from: classes7.dex */
public interface RefreshLayout {
    RefreshLayout LIZ(InterfaceC564930Lyy interfaceC564930Lyy);

    SmartRefreshLayout LIZIZ(boolean z);

    RefreshLayout finishLoadMore();

    RefreshLayout finishRefresh(boolean z);

    ViewGroup getLayout();

    RefreshLayout setEnableRefresh(boolean z);
}
