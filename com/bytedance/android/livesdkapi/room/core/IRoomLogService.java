package com.bytedance.android.livesdkapi.room.core;

import X.C1135504Pm;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;

/* loaded from: classes23.dex */
public interface IRoomLogService extends IService {
    public static final C1135504Pm Companion = new Object() { // from class: X.04Pm
    };

    void logCore(ITrackData iTrackData, String str, int i, Throwable th, Map<String, ? extends Object> map);

    void logFull(ITrackData iTrackData, String str, int i, Throwable th, Map<String, ? extends Object> map);
}
