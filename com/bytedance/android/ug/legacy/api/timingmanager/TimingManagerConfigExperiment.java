package com.bytedance.android.ug.legacy.api.timingmanager;

import X.C15G5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("timing_manager_list_config")
/* loaded from: classes.dex */
public final class TimingManagerConfigExperiment {

    @Group(isDefault = true, value = "时机管理器调度配置")
    public static final HashMap<String, Object> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TimingManagerConfigExperiment$getConfig$2) new Function0<HashMap<String, C15G5>>() { // from class: com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerConfigExperiment$getConfig$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, C15G5> invoke() {
            C15G5 c15g5;
            HashMap map = (HashMap) ABManager.getInstance().getValueSafely(true, "timing_manager_list_config", 31744, HashMap.class, TimingManagerConfigExperiment.LIZ);
            HashMap<String, C15G5> map2 = new HashMap<>();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    HashMap<String, Object> map3 = TimingManagerConfigExperiment.LIZ;
                    Object value = entry.getValue();
                    try {
                        Gson gson = GsonUtil.getGson();
                        c15g5 = (C15G5) gson.fromJson(gson.toJson(value), C15G5.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.timingmanager.TimingManagerConfigExperiment", "convertTimingTrigger", "java/lang/Exception", ProfileManager.VERSION);
                        c15g5 = null;
                    }
                    if (c15g5 != null) {
                        map2.put(key, c15g5);
                    }
                }
            }
            return map2;
        }
    });
}
