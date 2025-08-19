package com.bytedance.android.shopping.api.mall.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes53.dex */
public interface IECMallFeedComponent {
    void LIZ();

    void LIZIZ(Integer num);

    void LIZJ(Long l);

    void LIZLLL();

    RecyclerView getFeedView();

    String getSceneId();

    View getView();

    void initOrRefresh();

    void initOrRefreshWithBehavior(String str);

    void prefetch();

    void refreshLayout();

    void setFeedStateListener(IECMallFeedStateListener iECMallFeedStateListener);
}
