package com.ss.android.ugc.aweme.rv;

import com.ss.android.ugc.aweme.rv.IPanel;

/* loaded from: classes2.dex */
public interface IFetcherCallback<Panel extends IPanel> {
    void onFetchFailed(LoadType loadType, int i, String str);

    void onFetchSuccess(LoadType loadType, Panel panel);
}
