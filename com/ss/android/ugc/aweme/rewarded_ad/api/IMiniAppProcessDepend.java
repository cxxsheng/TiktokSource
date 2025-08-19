package com.ss.android.ugc.aweme.rewarded_ad.api;

import android.content.Context;

/* loaded from: classes26.dex */
public interface IMiniAppProcessDepend {
    void enableMobClickCombinerIpc(boolean z);

    Object getDownloadListener();

    Object getLiveService();

    boolean router(Context context, Object obj);
}
