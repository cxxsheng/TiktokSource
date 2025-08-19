package com.ss.android.ugc.aweme.live;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView;
import com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig;

/* loaded from: classes16.dex */
public interface ILiveDistributeService {
    ILiveDistributePlayerHelper provideLivePlayerHelper(LiveDistributePlayerConfig liveDistributePlayerConfig);

    ILiveDistributeTagView provideLiveTagView(Context context, Room room, boolean z, int i);

    IReplayDistributePlayerHelper provideReplayPlayerHelper(ReplayDistributePlayerConfig replayDistributePlayerConfig);

    ILiveDistributeTagView provideReplayTagView(Context context, Episode episode, boolean z, int i);

    ILiveDistributeTagView provideSingleTag(Context context, int i, int i2);

    LynxUI<View> provideTagLynxView(LynxContext lynxContext);

    void updatePaidCountDownText(ILiveDistributeTagView iLiveDistributeTagView, boolean z, boolean z2, long j);
}
