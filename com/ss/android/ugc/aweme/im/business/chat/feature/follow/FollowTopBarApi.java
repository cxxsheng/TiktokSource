package com.ss.android.ugc.aweme.im.business.chat.feature.follow;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes6.dex */
public interface FollowTopBarApi extends ExposeApi {
    MutableLiveData<Boolean> canShowFollowBtn();

    void refreshFollowBar();
}
