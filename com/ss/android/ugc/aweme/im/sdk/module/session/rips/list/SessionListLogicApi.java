package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface SessionListLogicApi extends ExposeApi {
    int getTag();

    void onAttachToWindow(RecyclerView.ViewHolder viewHolder, int i, String str);

    void onBind(String str, int i);

    void onDetachToWindow(RecyclerView.ViewHolder viewHolder, int i, String str);

    void onFirstFrameComplete();

    void openConversation(String str);

    void refreshData();
}
