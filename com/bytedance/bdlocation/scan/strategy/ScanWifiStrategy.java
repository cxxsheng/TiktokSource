package com.bytedance.bdlocation.scan.strategy;

import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.model.DeviceLocation;
import com.bytedance.bdlocation.network.model.DeviceStatus;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy;
import com.bytedance.bdlocation.scan.wifi.WifiInfoManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes41.dex */
public final class ScanWifiStrategy {
    public static final ScanWifiStrategy INSTANCE = new ScanWifiStrategy();
    public static final String tag = "[ScanWifiStrategy] ";

    /* renamed from: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ DeviceLocation $deviceLocation;
        public final /* synthetic */ DeviceStatus $deviceStatus;
        public final /* synthetic */ LocationUploadExtra $extra;
        public final /* synthetic */ LocationResp $locInfoRsp;
        public CallbackRunnable _d_p;

        public AnonymousClass1(LocationResp locationResp, DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) {
            this.$locInfoRsp = locationResp;
            this.$deviceLocation = deviceLocation;
            this.$deviceStatus = deviceStatus;
            this.$extra = locationUploadExtra;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$locInfoRsp == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
                sb.append("loc info resp is null, don't rescan");
                Logger.i(StringBuilderCache.release(sb));
                return;
            }
            if (BDLocationConfig.initIfNeed() && BDLocationConfig.rescanWifiCount() > 0) {
                LocInfoRspData locInfoRsp = LocationUtil.parseLocInfoRsp(this.$locInfoRsp);
                if (locInfoRsp == null || (locInfoRsp.isWifiRescan <= 0 && !BDLocationConfig.enableRescanWifi())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
                    sb2.append("loc info resp data is null or wifirescan <= 0 && enbale rescan wifi is false");
                    Logger.i(StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
                sb3.append("wifi strategy is ");
                sb3.append(locInfoRsp.isWifiRescan);
                Logger.i(StringBuilderCache.release(sb3));
                new WifiInfoManager().getWifiScanInfos(BDLocationConfig.getContext(), new WifiInfoManager.WifiInfoCallback() { // from class: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1
                    @Override // com.bytedance.bdlocation.scan.wifi.WifiInfoManager.WifiInfoCallback
                    public final /* synthetic */ void onFailed(int i, String str) {
                        WifiInfoManager.WifiInfoCallback.CC.$default$onFailed(this, i, str);
                    }

                    @Override // com.bytedance.bdlocation.scan.wifi.WifiInfoManager.WifiInfoCallback
                    public final void onWifiInfo(List<WifiInfo> list, boolean z, boolean z2) {
                        String str;
                        String str2;
                        if (list != null && !list.isEmpty()) {
                            JsonArray jsonArray = this.this$0.$deviceLocation.wifiInfo;
                            if (jsonArray == null) {
                                jsonArray = new JsonArray();
                            }
                            List<WifiInfo> listEmptyList = (List) GsonProtectorUtils.fromJson(new Gson(), jsonArray, new TypeToken<List<? extends WifiInfo>>() { // from class: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1$prevWifiInfoList$1
                            }.getType());
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                            Iterator it = mutableList.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((WifiInfo) it.next()).wifiMac);
                            }
                            Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
                            sb4.append("prev wifi info list size: ");
                            sb4.append(listEmptyList.size());
                            sb4.append(", new scan wifi info list size: ");
                            sb4.append(mutableList.size());
                            Logger.i(StringBuilderCache.release(sb4));
                            for (WifiInfo wifiInfo : listEmptyList) {
                                if (wifiInfo != null && (str2 = wifiInfo.wifiMac) != null && !set.contains(str2)) {
                                    mutableList.add(wifiInfo);
                                }
                            }
                            if (mutableList.size() > 1) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new Comparator<T>() { // from class: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1$$special$$inlined$sortByDescending$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t2, T t3) {
                                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((WifiInfo) t3).rssi), Long.valueOf(((WifiInfo) t2).rssi));
                                    }
                                });
                            }
                            JsonElement jsonTreeSafely = JsonUtil.toJsonTreeSafely(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(mutableList, BDLocationConfig.rescanWifiCount())), new TypeToken<List<? extends WifiInfo>>() { // from class: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1$newWifiInfoJsonArray$1
                            }.getType());
                            Intrinsics.checkExpressionValueIsNotNull(jsonTreeSafely, "JsonUtil.toJsonTreeSafel…t<WifiInfo?>?>() {}.type)");
                            JsonArray asJsonArray = jsonTreeSafely.getAsJsonArray();
                            ScanWifiStrategy.AnonymousClass1 anonymousClass1 = this.this$0;
                            anonymousClass1.$deviceLocation.wifiInfo = asJsonArray;
                            DeviceStatus deviceStatus = anonymousClass1.$deviceStatus;
                            if (z) {
                                str = "true";
                            } else {
                                str = "false";
                            }
                            deviceStatus.isWifiCache = str;
                            anonymousClass1.$extra.setUploadSource("bpea-location_sdk_rescan_wifi");
                            AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: com.bytedance.bdlocation.scan.strategy.ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1.2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    ScanWifiStrategy.AnonymousClass1 anonymousClass12 = ScanWifiStrategy$checkScanWifiStrategy$1$wifiInfoCallback$1.this.this$0;
                                    ServerApi.uploadRescanWifiInfoMustInNetworkIOThreadPool(anonymousClass12.$deviceLocation, anonymousClass12.$deviceStatus, anonymousClass12.$extra);
                                }
                            });
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
                        sb5.append("rescan wifi result is null or empty, don't upload ");
                        Logger.i(StringBuilderCache.release(sb5));
                    }
                }, BDLocationExtrasService.getBPEAManager().getBpeaCert("bpea-location_sdk_rescan_wifi"), null);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(ScanWifiStrategy.access$getTag$p(ScanWifiStrategy.INSTANCE));
            sb4.append("bdlocation config no init or rescan count <= 0");
            Logger.i(StringBuilderCache.release(sb4));
        }
    }

    public static final /* synthetic */ String access$getTag$p(ScanWifiStrategy scanWifiStrategy) {
        return tag;
    }

    public final void checkScanWifiStrategy(LocationResp locationResp, DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra) {
        AppExecutors.getInstance().networkIO().execute(new AnonymousClass1(locationResp, deviceLocation, deviceStatus, locationUploadExtra));
    }
}
