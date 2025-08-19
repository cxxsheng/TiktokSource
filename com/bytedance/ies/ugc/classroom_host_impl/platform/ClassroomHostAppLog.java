package com.bytedance.ies.ugc.classroom_host_impl.platform;

import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ClassroomHostAppLog implements IHostAppLog {
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostAppLog
    public void onEventV3(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog", "com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostAppLog
    public void onEventV3(String str, Map<String, String> map) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog", "com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
