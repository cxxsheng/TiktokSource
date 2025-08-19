package com.ss.android.ugc.aweme.live.distribute;

import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;

/* loaded from: classes16.dex */
public interface ILiveDistributeTagView {
    View getView();

    void updateLiveTag(Room room, boolean z);

    void updatePaidStatus(boolean z, boolean z2, long j);

    void updateReplayTag(Episode episode, boolean z);

    void updateTagByScene(int i);
}
