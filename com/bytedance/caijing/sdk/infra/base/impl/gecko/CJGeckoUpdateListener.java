package com.bytedance.caijing.sdk.infra.base.impl.gecko;

import com.android.ttcjpaysdk.base.service.IUpdateConfig;
import com.bytedance.caijing.sdk.infra.base.api.gecko.OnGeckoUpdateReportListener;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJGeckoUpdateListener extends GeckoUpdateListener {
    public final IUpdateConfig LIZ;
    public final OnGeckoUpdateReportListener LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateFinish() {
        super.onUpdateFinish();
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onUpdateFinish");
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    public final Map<String, Object> LJIIIZ() {
        String geckoAppName;
        String strJoinToString$default;
        Integer numValueOf;
        Boolean boolValueOf;
        List<String> channelList;
        Pair[] pairArr = new Pair[5];
        IUpdateConfig iUpdateConfig = this.LIZ;
        Integer numValueOf2 = null;
        if (iUpdateConfig == null || (geckoAppName = iUpdateConfig.getGeckoAppName()) == null) {
            geckoAppName = "";
        }
        pairArr[0] = TuplesKt.to("gecko_app_name", geckoAppName);
        IUpdateConfig iUpdateConfig2 = this.LIZ;
        if (iUpdateConfig2 != null && (channelList = iUpdateConfig2.getChannelList()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(channelList, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        pairArr[1] = TuplesKt.to("channels", strJoinToString$default);
        IUpdateConfig iUpdateConfig3 = this.LIZ;
        if (iUpdateConfig3 != null) {
            numValueOf = Integer.valueOf(iUpdateConfig3.getUpdateLevel());
        } else {
            numValueOf = null;
        }
        pairArr[2] = TuplesKt.to("update_level", numValueOf);
        IUpdateConfig iUpdateConfig4 = this.LIZ;
        if (iUpdateConfig4 != null) {
            boolValueOf = Boolean.valueOf(iUpdateConfig4.disableThrottle());
        } else {
            boolValueOf = null;
        }
        pairArr[3] = TuplesKt.to("disable_throttle", boolValueOf);
        IUpdateConfig iUpdateConfig5 = this.LIZ;
        if (iUpdateConfig5 != null) {
            numValueOf2 = Integer.valueOf(iUpdateConfig5.getLoopLevel());
        }
        pairArr[4] = TuplesKt.to("loop_level", numValueOf2);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
        super.onLocalNewestVersion(localPackageModel);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onClean(String str) {
        super.onClean(str);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str2 = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onClean");
        mapLJIIIZ.put("callback_channel", str);
        onGeckoUpdateReportListener.onReport(str2, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdating(String str) {
        super.onUpdating(str);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str2 = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onUpdating");
        mapLJIIIZ.put("callback_channel", str);
        onGeckoUpdateReportListener.onReport(str2, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onActivateSuccess(UpdatePackage updatePackage) {
        String string;
        super.onActivateSuccess(updatePackage);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onActivateSuccess");
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadSuccess(UpdatePackage updatePackage) {
        String string;
        super.onDownloadSuccess(updatePackage);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onDownloadSuccess");
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateStart(UpdatePackage updatePackage) {
        String string;
        super.onUpdateStart(updatePackage);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onUpdateStart");
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    public CJGeckoUpdateListener(IUpdateConfig iUpdateConfig, OnGeckoUpdateReportListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = iUpdateConfig;
        this.LIZIZ = listener;
        this.LIZJ = "wallet_rd_gecko_update_event";
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
        String string;
        super.onActivateFail(updatePackage, th);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onActivateFail");
        String message = null;
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        if (th != null) {
            message = th.getMessage();
        }
        mapLJIIIZ.put("error_msg", message);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
        String string;
        super.onDownloadFail(updatePackage, th);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onDownloadFail");
        String message = null;
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        if (th != null) {
            message = th.getMessage();
        }
        mapLJIIIZ.put("error_msg", message);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
        String string;
        super.onUpdateFailed(updatePackage, th);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onUpdateFailed");
        String message = null;
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        if (th != null) {
            message = th.getMessage();
        }
        mapLJIIIZ.put("error_msg", message);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        String string;
        super.onUpdateSuccess(updatePackage, j);
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onUpdateSuccess");
        if (updatePackage != null) {
            string = updatePackage.toString();
        } else {
            string = null;
        }
        mapLJIIIZ.put("update_package_info", string);
        mapLJIIIZ.put("version", Long.valueOf(j));
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionFail(Map<String, List<android.util.Pair<String, Long>>> map, Throwable th) {
        String ak;
        ArrayList arrayList;
        String message;
        List<android.util.Pair<String, Long>> list;
        List<String> listEmptyList;
        super.onCheckServerVersionFail(map, th);
        IUpdateConfig iUpdateConfig = this.LIZ;
        String strJoinToString$default = null;
        if (iUpdateConfig != null) {
            ak = iUpdateConfig.getAk();
        } else {
            ak = null;
        }
        if (map != null && (list = map.get(ak)) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                android.util.Pair pair = (android.util.Pair) obj;
                IUpdateConfig iUpdateConfig2 = this.LIZ;
                if (iUpdateConfig2 == null || (listEmptyList = iUpdateConfig2.getChannelList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.contains(pair.first)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
        String str = this.LIZJ;
        Map<String, Object> mapLJIIIZ = LJIIIZ();
        mapLJIIIZ.put("callback_name", "onCheckServerVersionFail");
        if (arrayList != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
        }
        mapLJIIIZ.put("callback_channels", strJoinToString$default);
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        mapLJIIIZ.put("error_msg", message);
        onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionSuccess(Map<String, List<android.util.Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        List<String> channelList;
        List<UpdatePackage> list;
        List<String> channelList2;
        String strJoinToString$default;
        String strJoinToString$default2;
        ?? EmptyList;
        List<UpdatePackage> list2;
        super.onCheckServerVersionSuccess(map, map2);
        IUpdateConfig iUpdateConfig = this.LIZ;
        if (iUpdateConfig != null && (channelList2 = iUpdateConfig.getChannelList()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : channelList2) {
                if (map2 != null && (list2 = map2.get(this.LIZ.getAk())) != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(((UpdatePackage) it.next()).getChannel());
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Boolean boolValueOf = Boolean.valueOf(EmptyList.contains(obj));
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            OnGeckoUpdateReportListener onGeckoUpdateReportListener = this.LIZIZ;
            String str = this.LIZJ;
            Map<String, Object> mapLJIIIZ = LJIIIZ();
            mapLJIIIZ.put("callback_name", "onCheckServerVersionSuccess");
            List list3 = (List) linkedHashMap.get(Boolean.TRUE);
            if (list3 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list3, null, null, null, 0, null, null, 63, null);
            } else {
                strJoinToString$default = null;
            }
            String str2 = "";
            if (strJoinToString$default == null) {
                strJoinToString$default = "";
            }
            mapLJIIIZ.put("callback_channels", strJoinToString$default);
            List list4 = (List) linkedHashMap.get(Boolean.FALSE);
            if (list4 != null && (strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list4, null, null, null, 0, null, null, 63, null)) != null) {
                str2 = strJoinToString$default2;
            }
            mapLJIIIZ.put("callback_fail_channels", str2);
            onGeckoUpdateReportListener.onReport(str, mapLJIIIZ);
        }
        IUpdateConfig iUpdateConfig2 = this.LIZ;
        if (iUpdateConfig2 != null && (channelList = iUpdateConfig2.getChannelList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : channelList) {
                if (map2 != null && (list = map2.get(this.LIZ.getAk())) != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((UpdatePackage) next).getChannel(), obj2)) {
                            if (next != null) {
                            }
                        }
                    }
                }
                arrayList2.add(obj2);
            }
            OnGeckoUpdateReportListener onGeckoUpdateReportListener2 = this.LIZIZ;
            String str3 = this.LIZJ;
            Map<String, Object> mapLJIIIZ2 = LJIIIZ();
            mapLJIIIZ2.put("callback_name", "onCheckServerVersionSuccess");
            mapLJIIIZ2.put("callback_channels", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
            onGeckoUpdateReportListener2.onReport(str3, mapLJIIIZ2);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckRequestIntercept(int i, Map<String, List<android.util.Pair<String, Long>>> map, Throwable th) {
        super.onCheckRequestIntercept(i, map, th);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
        super.onDownloadProgress(updatePackage, j, j2);
    }
}
