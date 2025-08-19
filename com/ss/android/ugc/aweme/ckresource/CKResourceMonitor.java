package com.ss.android.ugc.aweme.ckresource;

import X.C1G59;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.android.davinciresource.jni.CKMonitorParams;
import com.ss.ugc.android.davinciresource.jni.ICKMonitor;
import com.ss.ugc.android.davinciresource.jni.MapStringBool;
import com.ss.ugc.android.davinciresource.jni.MapStringDouble;
import com.ss.ugc.android.davinciresource.jni.MapStringInt64;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CKResourceMonitor extends ICKMonitor {
    @Override // com.ss.ugc.android.davinciresource.jni.ICKMonitor
    public void onEvent(String str, final int i, String str2, CKMonitorParams cKMonitorParams) {
        if (str == null) {
            return;
        }
        try {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (cKMonitorParams != null) {
                MapStringBool boolMap = cKMonitorParams.getBoolMap();
                if (boolMap != null) {
                    for (Map.Entry<String, Boolean> entry : boolMap.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                    }
                }
                MapStringInt64 int64Map = cKMonitorParams.getInt64Map();
                if (int64Map != null) {
                    for (Map.Entry<String, Long> entry2 : int64Map.entrySet()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue().toString());
                    }
                }
                MapStringDouble doubleMap = cKMonitorParams.getDoubleMap();
                if (doubleMap != null) {
                    for (Map.Entry<String, Double> entry3 : doubleMap.entrySet()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue().toString());
                    }
                }
                MapStringString stringMap = cKMonitorParams.getStringMap();
                if (stringMap != null) {
                    for (Map.Entry<String, String> entry4 : stringMap.entrySet()) {
                        linkedHashMap.put(entry4.getKey(), entry4.getValue());
                    }
                }
            }
            CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.ckresource.CKResourceMonitor.onEvent.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("status", i);
                    creativeMobEvent.appendParam(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ckr3.ckr4", "oe", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(ToolsLogBusiness.CKResource.INSTANCE, e);
        }
    }
}
