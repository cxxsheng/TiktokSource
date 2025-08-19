package com.bytedance.android.livesdkapi.roomplayer;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface ILivePlayerMonitor {
    void assemblePlayerParams(String str, Map<String, String> map);

    void assembleStabilityParams(HashMap<String, String> map);

    void assembleVolumeParams(String str, Map<String, String> map);
}
