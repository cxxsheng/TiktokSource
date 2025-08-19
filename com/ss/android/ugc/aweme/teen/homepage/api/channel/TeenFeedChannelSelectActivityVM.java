package com.ss.android.ugc.aweme.teen.homepage.api.channel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenFeedChannelSelectActivityVM extends ViewModel {
    public final MutableLiveData<TeenChannel> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    public final MutableLiveData<TeenChannel> getSelectChannel() {
        return this.a;
    }

    public final void selectChannel(TeenChannel teenChannel) {
        String channelId;
        TeenChannel value = this.a.getValue();
        String channelId2 = null;
        if (value != null) {
            channelId = value.getChannelId();
        } else {
            channelId = null;
        }
        if (teenChannel != null) {
            channelId2 = teenChannel.getChannelId();
        }
        if (Intrinsics.areEqual(channelId, channelId2)) {
            return;
        }
        this.a.setValue(teenChannel);
    }
}
