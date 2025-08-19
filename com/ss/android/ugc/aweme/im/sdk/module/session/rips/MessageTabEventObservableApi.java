package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface MessageTabEventObservableApi extends ExposeApi {
    LiveData<Object> getOnMessageTabChange();

    LiveData<Object> getOnMessageTabClick();

    LiveData<Object> getOnMessageTabClickFromOutside();

    LiveData<Object> getOnMessageTabDoubleClick();
}
