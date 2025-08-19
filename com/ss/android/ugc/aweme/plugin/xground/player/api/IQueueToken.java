package com.ss.android.ugc.aweme.plugin.xground.player.api;

/* loaded from: classes35.dex */
public interface IQueueToken {

    /* renamed from: com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$getRankTotal(IQueueToken iQueueToken) {
            return 0;
        }
    }

    long getActualWaitingTime();

    long getExpireTime();

    String getGameId();

    Object getOriginGameTokenObject();

    long getQueueEstimatedWaitingTime();

    String getQueueId();

    int getRankTotal();

    int getRanking();

    IQueueState getState();

    String getStateInfo();

    String getSubChannel();

    int getSurpass();

    long getWaitTime();

    boolean isLocalExpire();
}
