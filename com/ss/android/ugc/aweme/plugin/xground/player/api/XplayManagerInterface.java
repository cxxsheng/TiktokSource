package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface XplayManagerInterface {
    JSONObject getDeviceInfo();

    boolean isBoe();

    boolean isDebug();

    void release();

    void setBoeEvn(boolean z);

    void setMonitorUrl(List<String> list, List<String> list2);
}
