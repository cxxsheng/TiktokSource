package com.ss.android.ugc.aweme.teen.homepage.api.channel;

import X.C1304330jwC;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;

/* loaded from: classes22.dex */
public final class TeenFeedChannelSelectActivityVMKt {
    public static final boolean isRecommendChannel(TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM) {
        TeenChannel value;
        MutableLiveData<TeenChannel> selectChannel;
        if (teenFeedChannelSelectActivityVM != null && (selectChannel = teenFeedChannelSelectActivityVM.getSelectChannel()) != null) {
            value = selectChannel.getValue();
        } else {
            value = null;
        }
        return C1304330jwC.LIZ(value);
    }
}
