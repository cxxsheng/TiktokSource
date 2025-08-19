package com.bytedance.android.livesdkapi.service.vs;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import io.reactivex.Observable;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.vs.cache.VSHistoryProgressServiceImp")
/* loaded from: classes16.dex */
public interface IVSHistoryProgressService extends IService {
    Long getFirstShowTime(Object obj);

    long getLocalPlayProgress(long j);

    Observable<Long> getServerPlayProgress(long j);

    void leave(long j, long j2);

    void saveFirstShowProgressToLocal(long j, long j2, boolean z);

    void saveProgressToLocal(long j, long j2);

    void saveProgressToServer(long j, long j2);

    Observable<Object> synPlayHistory(long j, long j2, int i);
}
