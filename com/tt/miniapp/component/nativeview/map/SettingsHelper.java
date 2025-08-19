package com.tt.miniapp.component.nativeview.map;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SettingsHelper {
    public static volatile long lastUpdateTimeMills;
    public static final SettingsHelper INSTANCE = new SettingsHelper();
    public static final Lazy limitTimeMills$delegate = LazyKt__LazyJVMKt.lazy((SettingsHelper$limitTimeMills$2) new Function0<Long>() { // from class: com.tt.miniapp.component.nativeview.map.SettingsHelper$limitTimeMills$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long jOptLong;
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_map_frequency_control_config");
            if (settings != null) {
                jOptLong = settings.optLong("limit_time_mills");
            } else {
                jOptLong = 0;
            }
            return Long.valueOf(jOptLong);
        }
    });
    public static final Lazy markerDiffEnabledAppIdList$delegate = LazyKt__LazyJVMKt.lazy((SettingsHelper$markerDiffEnabledAppIdList$2) new Function0<List<? extends String>>() { // from class: com.tt.miniapp.component.nativeview.map.SettingsHelper$markerDiffEnabledAppIdList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            JSONArray jSONArrayOptJSONArray;
            ArrayList arrayList = new ArrayList();
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_map_component_marker_update_config");
            if (settings != null && (jSONArrayOptJSONArray = settings.optJSONArray("appId")) != null) {
                Iterator<Integer> it = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length()).iterator();
                while (it.hasNext()) {
                    String strOptString = jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt());
                    if (strOptString != null && (!StringsKt__StringsKt.isBlank(strOptString))) {
                        arrayList.add(strOptString);
                    }
                }
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
    });
    public static final Lazy ignoreShowLocation$delegate = LazyKt__LazyJVMKt.lazy((SettingsHelper$ignoreShowLocation$2) new Function0<Boolean>() { // from class: com.tt.miniapp.component.nativeview.map.SettingsHelper$ignoreShowLocation$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean;
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_map_component_marker_update_config");
            if (settings != null) {
                zOptBoolean = settings.optBoolean("ignore_show_location");
            } else {
                zOptBoolean = false;
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy clearMapOnDestroy$delegate = LazyKt__LazyJVMKt.lazy((SettingsHelper$clearMapOnDestroy$2) new Function0<Boolean>() { // from class: com.tt.miniapp.component.nativeview.map.SettingsHelper$clearMapOnDestroy$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_map_component_marker_update_config");
            boolean zOptBoolean = true;
            if (settings != null) {
                zOptBoolean = settings.optBoolean("clear_map_on_destroy", true);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy readOuterLatlng$delegate = LazyKt__LazyJVMKt.lazy((SettingsHelper$readOuterLatlng$2) new Function0<Boolean>() { // from class: com.tt.miniapp.component.nativeview.map.SettingsHelper$readOuterLatlng$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_map_attr_ab");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("read_outer_latlng", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public final boolean shouldClearMapOnDestroy() {
        return getClearMapOnDestroy();
    }

    public final boolean shouldIgnoreShowLocation() {
        return getIgnoreShowLocation();
    }

    public final boolean shouldReadOuterLatlng() {
        return getReadOuterLatlng();
    }

    private final boolean getClearMapOnDestroy() {
        return ((Boolean) clearMapOnDestroy$delegate.getValue()).booleanValue();
    }

    private final boolean getIgnoreShowLocation() {
        return ((Boolean) ignoreShowLocation$delegate.getValue()).booleanValue();
    }

    private final long getLimitTimeMills() {
        return ((Number) limitTimeMills$delegate.getValue()).longValue();
    }

    private final List<String> getMarkerDiffEnabledAppIdList() {
        return (List) markerDiffEnabledAppIdList$delegate.getValue();
    }

    private final boolean getReadOuterLatlng() {
        return ((Boolean) readOuterLatlng$delegate.getValue()).booleanValue();
    }

    public final boolean isFrequencyControlled() {
        boolean z;
        if (getLimitTimeMills() <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastUpdateTimeMills > getLimitTimeMills()) {
            z = true;
            BdpLogger.d("SettingsHelper", "isFrequencyControlled: timeExpired");
            lastUpdateTimeMills = jCurrentTimeMillis;
        } else {
            z = false;
        }
        return !z;
    }

    public final boolean shouldUseMarkerDiffStrategy(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return getMarkerDiffEnabledAppIdList().contains(str);
    }
}
