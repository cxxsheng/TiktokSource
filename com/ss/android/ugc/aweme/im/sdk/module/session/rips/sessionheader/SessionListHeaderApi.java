package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface SessionListHeaderApi extends ExposeApi {
    LiveData<Float> getAppBarYLiveData();

    void setHeaderContainerVisibilityGone();
}
