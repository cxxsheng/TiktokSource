package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.C0FTY;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes31.dex */
public interface SessionListUIApi extends ExposeApi {
    void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener);

    List<String> getSessionIdList();

    void removeScrollListener(RecyclerView.OnScrollListener onScrollListener);

    void showRemoveTips(int i, C0FTY c0fty);
}
