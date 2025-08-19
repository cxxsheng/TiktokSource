package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import kotlin.Deprecated;

@Deprecated(message = "不要使用！ 获取播放器能力请使用[LivePlayer]")
/* loaded from: classes16.dex */
public interface ILivePlayerClientPool extends IService {
    ILivePlayerClient createClient(long j, PlayerClientType playerClientType, PlayerClientScene playerClientScene);

    AbsLivePlayerView createPlayerView(Context context, long j, PlayerClientType playerClientType, PlayerClientScene playerClientScene);

    boolean destroyClient(ILivePlayerClient iLivePlayerClient);

    @Deprecated(message = "")
    ILivePlayerClient getClient(long j);

    @Deprecated(message = "")
    ILivePlayerClient getClient(long j, long j2);

    @Deprecated(message = "")
    ILivePlayerClient getClient(long j, long j2, boolean z, boolean z2, boolean z3);

    ILivePlayerClient getClient(long j, PlayerClientScene playerClientScene);

    boolean isPlaying(PlayerClientScene playerClientScene);
}
