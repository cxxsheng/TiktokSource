package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("aidouble_loading_sample_rate")
/* loaded from: classes.dex */
public final class GroupAIDoubleLoadingMobSetting {

    @Group(isDefault = true)
    public static final Map<String, Double> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GroupAIDoubleLoadingMobSetting$config$2) new Function0<Map<String, ? extends Double>>() { // from class: com.ss.android.ugc.aweme.im.abtest.GroupAIDoubleLoadingMobSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Double> invoke() {
            Map<String, Double> map;
            try {
                map = (Map) SettingsManager.getInstance().getValueSafely("aidouble_loading_sample_rate", Map.class, GroupAIDoubleLoadingMobSetting.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.GroupAIDoubleLoadingMobSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Map<String, Double> map2 = GroupAIDoubleLoadingMobSetting.LIZ;
                map = GroupAIDoubleLoadingMobSetting.LIZ;
            }
            if (map == null) {
                Map<String, Double> map3 = GroupAIDoubleLoadingMobSetting.LIZ;
                return GroupAIDoubleLoadingMobSetting.LIZ;
            }
            return map;
        }
    });
}
