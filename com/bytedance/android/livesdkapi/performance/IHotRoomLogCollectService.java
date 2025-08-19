package com.bytedance.android.livesdkapi.performance;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.performance.HotRoomCollectLogService")
/* loaded from: classes16.dex */
public interface IHotRoomLogCollectService extends IService {
    void collectPerformance(Performance performance);

    void enterRoom(String str, String str2, String str3, String str4);

    void exitRoom(String str, String str2);

    void sendComment(String str, String str2, String str3, String str4, String str5);
}
