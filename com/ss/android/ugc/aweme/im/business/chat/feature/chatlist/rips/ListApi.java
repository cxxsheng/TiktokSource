package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips;

import X.InterfaceC1720030ukg;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;

/* loaded from: classes29.dex */
public interface ListApi extends ExposeApi {
    void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener);

    boolean canScrollDown();

    int findFirstCompletelyItemPositionInScreen();

    int findFirstVisibleItemPosition();

    int findFirstVisibleItemPositionInScreen();

    int findLastCompletelyItemPositionInScreen();

    int findLastVisibleItemPosition();

    int findLastVisibleItemPositionInScreen();

    RecyclerView.ViewHolder findViewHolderByPosition(int i);

    Map<String, InterfaceC1720030ukg> getCellShowMap();

    int getRecyclerViewHeight();

    boolean hasFocusedViewInRecyclerView();

    void highLightViewHolderByPosition(int i);

    void scrollToBottom(String str);

    void scrollToPosition(int i);

    void scrollToPositionWithOffset(int i, int i2, String str);

    void smoothScrollBy(int i, int i2);
}
