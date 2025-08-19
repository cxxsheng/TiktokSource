package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus;

import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface LoadingStatusApi extends ExposeApi {
    void reset();

    void showEmpty();

    void showError();

    void showLoading(long j);
}
