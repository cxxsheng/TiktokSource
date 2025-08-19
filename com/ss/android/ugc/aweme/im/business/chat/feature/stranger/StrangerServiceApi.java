package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface StrangerServiceApi extends ExposeApi {
    LiveData<Boolean> isStrangerHideAcb();

    LiveData<Boolean> isStrangerHideChannel();
}
