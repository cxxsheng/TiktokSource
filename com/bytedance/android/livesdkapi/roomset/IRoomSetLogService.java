package com.bytedance.android.livesdkapi.roomset;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;

/* loaded from: classes23.dex */
public interface IRoomSetLogService extends IService {
    String getRealTag();

    void logCore(ITrackData iTrackData, String str, int i, Throwable th, Map<String, ? extends Object> map);

    void logFull(ITrackData iTrackData, String str, int i, Throwable th, Map<String, ? extends Object> map);
}
