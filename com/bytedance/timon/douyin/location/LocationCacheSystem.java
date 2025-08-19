package com.bytedance.timon.douyin.location;

import X.C0ITF;
import X.C1245210iOq;
import X.C1246130iQK;
import X.C1249000iUx;
import X.C1249040iV1;
import X.C1249060iV3;
import X.C833220Wfd;
import X.C833280Wfj;
import X.InterfaceC1249020iUz;
import android.location.Location;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.report.TMDataCollector;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LocationCacheSystem implements TimonSystem {
    public static final C1249060iV3 Companion = new Object() { // from class: X.0iV3
    };
    public final C1249000iUx frequencyStrategy;
    public final List<String> fuseCerts;
    public final int fuseType;
    public final boolean isEnable;
    public final List<Integer> locationApiList;
    public final List<Integer> locationCallbackApiList;
    public final List<Integer> locationSDKApiList;
    public final List<Integer> locationSensitiveApiList;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public String name() {
        return "LocationCacheSystem";
    }

    private final void addLocationChangeCallBack() {
        C1249040iV1.LJIIJ.add(new InterfaceC1249020iUz() { // from class: X.0iUy
            @Override // X.InterfaceC1249020iUz
            public final void LIZ() {
                C1249000iUx c1249000iUx = this.LIZ.frequencyStrategy;
                c1249000iUx.LIZ = 0L;
                c1249000iUx.LIZIZ = 0L;
            }
        });
    }

    public LocationCacheSystem() {
        this(false, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bpea-bdlocation_poll_upload_location", "bpea-locate_after_hot_boot_or_warm_boot", "bpea-try_to_locate_during_cold_boot"}), CollectionsKt__CollectionsJVMKt.listOf(100000), CollectionsKt__CollectionsJVMKt.listOf(101331), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100038, 101329, 101330}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 102300, 100909, 100910, 100011, 102302, 100001, 100911, 100900, 100002}), new C1249000iUx(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 1800000L));
    }

    private final void monitorAPI(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i2 = C1249040iV1.LIZ;
        jSONObject.put("is_stay", C1249040iV1.LIZLLL);
        jSONObject.put("is_wifi_connected", C1249040iV1.LJ);
        jSONObject.put("is_location_valid", C1249040iV1.LJII);
        jSONObject.put("is_frequency_valid", this.frequencyStrategy.LIZ());
        jSONObject.put("wifi_type", C1249040iV1.LIZIZ);
        jSONObject.put("api_id", i);
        TMDataCollector.INSTANCE.reportAppLog("location_speed_verify", jSONObject, false, null);
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean postInvoke(TimonEntity timonEntity) throws JSONException {
        int iLIZ;
        Object obj;
        if (!this.isEnable) {
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C833280Wfj.class);
            if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                c0itfLIZIZ = null;
            }
            C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
            if (c833280Wfj != null) {
                iLIZ = c833280Wfj.a;
            } else {
                iLIZ = c1246130iQK.LIZ();
            }
            if (this.locationApiList.contains(Integer.valueOf(iLIZ))) {
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ2 instanceof C1245210iOq)) {
                    c0itfLIZIZ2 = null;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ2;
                if (c1245210iOq != null && (obj = c1245210iOq.b) != null) {
                    processLocation((Location) obj, iLIZ);
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean preInvoke(TimonEntity timonEntity) throws JSONException {
        int iLIZ;
        Object obj;
        if (!this.isEnable) {
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C833280Wfj.class);
            if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                c0itfLIZIZ = null;
            }
            C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
            if (c833280Wfj != null) {
                iLIZ = c833280Wfj.a;
            } else {
                iLIZ = c1246130iQK.LIZ();
            }
            if (this.locationCallbackApiList.contains(Integer.valueOf(iLIZ))) {
                Object[] objArr = c1246130iQK.f;
                if (objArr != null && (obj = objArr[0]) != null) {
                    processLocation((Location) obj, iLIZ);
                }
            } else {
                if (this.locationSensitiveApiList.contains(Integer.valueOf(iLIZ))) {
                    monitorAPI(iLIZ);
                    return true;
                }
                if (this.locationSDKApiList.contains(Integer.valueOf(iLIZ))) {
                    return !fuseLocate(c1246130iQK, timonEntity);
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    private final void processLocation(Location location, int i) throws JSONException {
        if (location instanceof BDLocation) {
            int i2 = C1249040iV1.LIZ;
            C1249040iV1.LJIIIZ = location;
        }
        if (location.getAccuracy() != 0.0f) {
            calculateDistance(location, i);
        }
    }

    private final boolean fuseLocate(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        Object obj;
        Object obj2;
        int i = this.fuseType;
        if (i != 0 && C1249040iV1.LIZLLL && C1249040iV1.LJIIIZ != null) {
            Object[] objArr = c1246130iQK.f;
            if (objArr != null) {
                obj = objArr[0];
            } else {
                obj = null;
            }
            if (1 == i) {
                if (objArr != null) {
                    obj2 = objArr[1];
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof LocationOption) {
                    Object bpeaCert = ((LocationOption) obj2).getBpeaCert();
                    if (bpeaCert instanceof Cert) {
                        if (CollectionsKt___CollectionsKt.contains(this.fuseCerts, ((Cert) bpeaCert).certToken())) {
                            C1245210iOq c1245210iOq = new C1245210iOq(null, true, true);
                            timonEntity.getClass();
                            timonEntity.LIZ(C1245210iOq.class, c1245210iOq);
                            timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("LocationCacheSystem"));
                            if (obj instanceof BDLocationCallback) {
                                ((BDLocationCallback) obj).onLocationChanged((BDLocation) C1249040iV1.LJIIIZ);
                            }
                            return true;
                        }
                    }
                }
            } else if (2 == i) {
                boolean zLIZ = this.frequencyStrategy.LIZ();
                C1249000iUx c1249000iUx = this.frequencyStrategy;
                c1249000iUx.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1249000iUx.LIZ == 0) {
                    c1249000iUx.LIZ = jCurrentTimeMillis;
                }
                c1249000iUx.LIZIZ = jCurrentTimeMillis;
                if (!zLIZ) {
                    C1245210iOq c1245210iOq2 = new C1245210iOq(null, true, true);
                    timonEntity.getClass();
                    timonEntity.LIZ(C1245210iOq.class, c1245210iOq2);
                    timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("LocationCacheSystem"));
                    if (obj instanceof BDLocationCallback) {
                        ((BDLocationCallback) obj).onLocationChanged((BDLocation) C1249040iV1.LJIIIZ);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void calculateDistance(android.location.Location r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.douyin.location.LocationCacheSystem.calculateDistance(android.location.Location, int):void");
    }

    public LocationCacheSystem(boolean z, int i, List<String> list, List<Integer> list2, List<Integer> list3, List<Integer> list4, List<Integer> list5, C1249000iUx c1249000iUx) {
        this.isEnable = z;
        this.fuseType = i;
        this.fuseCerts = list;
        this.locationApiList = list2;
        this.locationSDKApiList = list3;
        this.locationCallbackApiList = list4;
        this.locationSensitiveApiList = list5;
        this.frequencyStrategy = c1249000iUx;
        addLocationChangeCallBack();
    }
}
