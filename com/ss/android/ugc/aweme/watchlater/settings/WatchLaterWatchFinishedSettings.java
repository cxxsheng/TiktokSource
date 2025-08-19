package com.ss.android.ugc.aweme.watchlater.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("watch_later_watch_finished_config")
/* loaded from: classes.dex */
public final class WatchLaterWatchFinishedSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WatchLaterWatchFinishedSettings$config$2) new Function0<Map<String, Integer>>() { // from class: com.ss.android.ugc.aweme.watchlater.settings.WatchLaterWatchFinishedSettings$config$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Integer> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = WatchLaterWatchFinishedSettings.LIZ;
            T sortedMap = 0;
            HashMap map = (HashMap) settingsManager.getValueSafely("watch_later_watch_finished_config", HashMap.class, null);
            if (map != null) {
                sortedMap = MapsKt__MapsJVMKt.toSortedMap(map, new Comparator((WatchLaterWatchFinishedSettings$config$2$sortedMap$1) new Function2<String, String, Integer>() { // from class: com.ss.android.ugc.aweme.watchlater.settings.WatchLaterWatchFinishedSettings$config$2$sortedMap$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Integer invoke(String str, String str2) throws NumberFormatException {
                        String str3 = str;
                        String str4 = str2;
                        Intrinsics.checkNotNull(str3);
                        int i = Integer.parseInt(str3);
                        Intrinsics.checkNotNull(str4);
                        return Integer.valueOf(i - Integer.parseInt(str4));
                    }
                }) { // from class: X.026c
                    public final /* synthetic */ Function2 a;

                    {
                        Intrinsics.checkNotNullParameter(function, "function");
                        this.a = function;
                    }

                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(Object obj, Object obj2) {
                        return ((Number) this.a.invoke(obj, obj2)).intValue();
                    }
                });
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = sortedMap;
            }
            return (Map) callScope.getCallResult().value;
        }
    });
}
