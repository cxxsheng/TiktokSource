package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("search_memory_monitor")
/* loaded from: classes13.dex */
public final class SearchMemoryMonitorSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(938));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (((Number) LIZ.getValue()).intValue() != 1) {
                return false;
            }
            return true;
        }
        if (SettingsManager.getInstance().getIntValue("search_memory_monitor", 0) != 1) {
            return false;
        }
        return true;
    }
}
