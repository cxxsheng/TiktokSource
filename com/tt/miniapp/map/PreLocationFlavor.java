package com.tt.miniapp.map;

import android.os.Build;
import android.webkit.ValueCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchSettings;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchVariableUtils;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorage;
import com.tt.miniapphost.util.CoordinateTransformUtil;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreLocationFlavor {
    public static final PreLocationFlavor INSTANCE = new PreLocationFlavor();
    public static final Lazy fuzzyMatchingKeys$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(561));

    private final Set<String> getFuzzyMatchingKeys() {
        return (Set) fuzzyMatchingKeys$delegate.getValue();
    }

    public final Set<String> getFuzzyMatchingKeysFrom(Map<String, String> variableMap) {
        Intrinsics.checkNotNullParameter(variableMap, "variableMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : variableMap.keySet()) {
            if (getFuzzyMatchingKeys().contains(str)) {
                linkedHashSet.add(str);
            }
        }
        return linkedHashSet;
    }

    public final void addIfNotEmpty(Map<String, String> map, String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            map.put(str, str2);
        }
    }

    public final void getVariableMap(BdpAppContext bdpAppContext, String appId, final ValueCallback<Map<String, String>> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ValueCallback<BdpLocation> valueCallback = new ValueCallback() { // from class: com.tt.miniapp.map.PreLocationFlavor$getVariableMap$callbackProxy$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(BdpLocation bdpLocation) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (bdpLocation != null) {
                    linkedHashMap.put("BDP_GCJ02_LONGITUDE", String.valueOf(bdpLocation.getLongitude()));
                    linkedHashMap.put("BDP_GCJ02_LATITUDE", String.valueOf(bdpLocation.getLatitude()));
                    double[] dArrGcj02towgs84 = CoordinateTransformUtil.gcj02towgs84(bdpLocation.getLongitude(), bdpLocation.getLatitude());
                    linkedHashMap.put("BDP_WGS84_LONGITUDE", String.valueOf(dArrGcj02towgs84[0]));
                    linkedHashMap.put("BDP_WGS84_LATITUDE", String.valueOf(dArrGcj02towgs84[1]));
                    linkedHashMap.put("BDP_ALTITUDE", String.valueOf(bdpLocation.getAltitude()));
                    linkedHashMap.put("BDP_SPEED", String.valueOf(bdpLocation.getSpeed()));
                    linkedHashMap.put("BDP_ACCURACY", String.valueOf(bdpLocation.getAccuracy()));
                    if (Build.VERSION.SDK_INT >= 26) {
                        linkedHashMap.put("BDP_VERTICAL_ACCURACY", String.valueOf(bdpLocation.getVerticalAccuracyMeters()));
                    } else {
                        linkedHashMap.put("BDP_VERTICAL_ACCURACY", "0");
                    }
                    linkedHashMap.put("BDP_HORIZONTAL_ACCURACY", String.valueOf(bdpLocation.getHorizontalAccuracy()));
                    PreLocationFlavor preLocationFlavor = PreLocationFlavor.INSTANCE;
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_CITY", bdpLocation.getCity());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_CITY_CODE", bdpLocation.getCityCode());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_COUNTRY", bdpLocation.getCountry());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_COUNTRY_CODE", bdpLocation.getCountryCode());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_PROVINCE", bdpLocation.getProvince());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_PROVINCE_CODE", bdpLocation.getProvinceCode());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_DISTRICT", bdpLocation.getDistrict());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_DISTRICT_CODE", bdpLocation.getDistrictCode());
                    preLocationFlavor.addIfNotEmpty(linkedHashMap, "BDP_ADDRESS", bdpLocation.getAddress());
                }
                callback.onReceiveValue(PrefetchVariableUtils.INSTANCE.formatKeys(linkedHashMap));
            }
        };
        if (PrefetchSettings.INSTANCE.getPreLocationMap().get(appId) != null && (!r0.getPaths().isEmpty())) {
            if (MiniAppAuthStorage.Companion.getAuthStorage(appId).isGranted(MiniAppPermissions.LOCATION, false)) {
                if (bdpAppContext != null) {
                    ((LocationService) bdpAppContext.getService(LocationService.class)).getLocation(false, valueCallback);
                    return;
                } else {
                    LocationCore.Companion.getGlobalInstance().getLocation(false, valueCallback);
                    return;
                }
            }
            valueCallback.onReceiveValue(null);
            return;
        }
        valueCallback.onReceiveValue(null);
    }
}
