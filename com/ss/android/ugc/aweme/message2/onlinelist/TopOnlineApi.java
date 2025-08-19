package com.ss.android.ugc.aweme.message2.onlinelist;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes31.dex */
public interface TopOnlineApi extends ExposeApi {
    void changeFoldStatus(boolean z);

    List<BaseInfo> getData();

    void postStateToRefreshList(List<BaseInfo> list, boolean z, int i, String str, boolean z2);

    void refreshForce();
}
