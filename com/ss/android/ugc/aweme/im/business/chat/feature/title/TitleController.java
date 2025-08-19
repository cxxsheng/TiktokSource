package com.ss.android.ugc.aweme.im.business.chat.feature.title;

import X.AbstractC1721230umc;
import X.C1721250ume;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public interface TitleController extends ExposeApi {
    SharedFlow<C1721250ume> getActiveStatusEvent();

    LiveData<C1721250ume> getActiveStatusEventLiveData();

    StateFlow<Boolean> getCustomBackground();

    SharedFlow<Boolean> getMarkHideIncentiveEvent();

    StateFlow<AbstractC1721230umc> getTitleScene();

    void onSetFullScreen();
}
