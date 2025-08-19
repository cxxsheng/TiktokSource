package com.bytedance.android.livesdkapi.livestate;

import X.C1163204a3;
import X.C1GLC;
import X.C1GLD;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.base.IService;

/* loaded from: classes48.dex */
public interface ILiveStateService extends IService {
    /* synthetic */ void cancelLoop(String str);

    /* synthetic */ void checkRoomStatus(C1GLD c1gld);

    /* synthetic */ Long getRoomIdFromCache(long j, String str);

    /* synthetic */ C1163204a3 getUserLiveStatusFromCache(long j, String str);

    /* synthetic */ void removeAllCache();

    /* synthetic */ void removeCache(long j);

    /* synthetic */ void removeCache(long j, String str);

    /* synthetic */ void runInLoop(String str, LifecycleRegistry lifecycleRegistry, C1GLC c1glc);

    /* synthetic */ void setCachePeriod(long j, long j2);
}
