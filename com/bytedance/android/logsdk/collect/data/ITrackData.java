package com.bytedance.android.logsdk.collect.data;

import java.util.Map;

/* loaded from: classes16.dex */
public interface ITrackData extends IEnvData {
    Map<String, Object> getPropertyParams();

    String getSpm();

    boolean isIgnored();
}
