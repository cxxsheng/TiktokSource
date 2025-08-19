package com.bytedance.android.livesdkapi.paramtransfer.utils;

import X.BinderC280170Ark;
import X.C0BO1;
import X.C445490HSe;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class RoomParamTransferUtils {
    public static final RoomParamTransferUtils INSTANCE = new RoomParamTransferUtils();
    public static LinkedList<MetricTrackerData> LIZ;

    public final LinkedList<MetricTrackerData> getTrackerDataList() {
        return LIZ;
    }

    public final void setTrackerDataList(LinkedList<MetricTrackerData> linkedList) {
        LIZ = linkedList;
    }

    @JvmStatic
    public static final RoomBundleParams getRoomBundleParamsData(Bundle bundle) {
        BinderC280170Ark binderC280170Ark;
        Boolean bool = LiveBundleOptUtils.LIZ;
        Parcelable parcelable = null;
        if (bundle != null) {
            Object obj = bundle.get("live.intent.extra.live_common_enter_param_all");
            if (obj != null && (obj instanceof Parcelable)) {
                parcelable = (Parcelable) obj;
            } else if (LiveBundleOptUtils.enableBundleOpt()) {
                IBinder iBinderLIZ = C445490HSe.LIZ(bundle, "live.intent.extra.live_common_enter_param_all");
                if ((iBinderLIZ instanceof BinderC280170Ark) && (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) != null && (binderC280170Ark.a instanceof Parcelable)) {
                    Object obj2 = binderC280170Ark.a;
                    if (obj2 instanceof Parcelable) {
                        parcelable = (Parcelable) obj2;
                    }
                }
            }
        }
        return (RoomBundleParams) parcelable;
    }

    public final void updateInnerTracker(List<MetricTrackerData> list) {
        if (list == null) {
            return;
        }
        if (LIZ == null) {
            LIZ = new LinkedList<>();
        }
        for (MetricTrackerData metricTrackerData : list) {
            LinkedList<MetricTrackerData> linkedList = LIZ;
            MetricTrackerData metricTrackerData2 = null;
            if (linkedList != null) {
                Iterator<MetricTrackerData> it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    MetricTrackerData next = it.next();
                    if (Intrinsics.areEqual(next.getEventName(), metricTrackerData.getEventName())) {
                        metricTrackerData2 = next;
                        break;
                    }
                }
                MetricTrackerData metricTrackerData3 = metricTrackerData2;
                if (metricTrackerData3 != null) {
                    if (metricTrackerData3.getFinalUseTracker() == null) {
                        metricTrackerData3.a = new LinkedHashMap();
                    }
                    Map<String, String> finalUseTracker = metricTrackerData3.getFinalUseTracker();
                    if (finalUseTracker != null) {
                        INSTANCE.putIfNotEmpty(finalUseTracker, metricTrackerData.e);
                    }
                }
            }
            metricTrackerData.a = metricTrackerData.e;
            LinkedList<MetricTrackerData> linkedList2 = LIZ;
            if (linkedList2 != null) {
                linkedList2.add(metricTrackerData);
            }
        }
    }

    public final void putIfNotEmpty(Map<String, String> map, Map<String, String> map2) {
        if (map2 == null) {
            return;
        }
        map.putAll(map2);
    }

    @JvmStatic
    public static final void putRoomBundleParamsData(Bundle bundle, RoomBundleParams commonEnterParam) {
        Intrinsics.checkNotNullParameter(commonEnterParam, "commonEnterParam");
        Boolean bool = LiveBundleOptUtils.LIZ;
        if (bundle != null) {
            if (LiveBundleOptUtils.enableBundleOpt()) {
                C445490HSe.LIZIZ(bundle, "live.intent.extra.live_common_enter_param_all", new BinderC280170Ark(commonEnterParam));
            } else {
                bundle.putParcelable("live.intent.extra.live_common_enter_param_all", commonEnterParam);
            }
        }
    }

    public final void putMapValueFromJSONObject(HashMap<String, String> map, JSONObject jSONObject) {
        if (jSONObject == null || map == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
        }
    }

    public final RoomBundleParams eventParams2Parcelable(String str, Function1<? super String, Unit> function1) {
        JSONObject jSONObjectCreateJSONObject = createJSONObject(str, "event_params", function1);
        RoomBundleParams roomBundleParams = new RoomBundleParams();
        roomBundleParams.a = new CommonEnterParamsData(0);
        if (jSONObjectCreateJSONObject == null) {
            return roomBundleParams;
        }
        Iterator<String> itKeys = jSONObjectCreateJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObjectCreateJSONObject.optJSONObject(next);
            if (next != null) {
                int iHashCode = next.hashCode();
                HashMap<String, String> map = null;
                if (iHashCode != -1354814997) {
                    if (iHashCode != -160829652) {
                        if (iHashCode == 94750088 && next.equals("click")) {
                            CommonEnterParamsData commonEnterParams = roomBundleParams.getCommonEnterParams();
                            if (commonEnterParams != null) {
                                map = commonEnterParams.e;
                            }
                            putMapValueFromJSONObject(map, jSONObjectOptJSONObject);
                        }
                    } else if (next.equals("first_show")) {
                        putMapValueFromJSONObject(roomBundleParams.getEventFirstShow(), jSONObjectOptJSONObject);
                    }
                } else if (next.equals("common")) {
                    CommonEnterParamsData commonEnterParams2 = roomBundleParams.getCommonEnterParams();
                    if (commonEnterParams2 != null) {
                        map = commonEnterParams2.b;
                    }
                    putMapValueFromJSONObject(map, jSONObjectOptJSONObject);
                }
            }
        }
        return roomBundleParams;
    }

    public final void setBusinessParamsString(Function1 function1, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        if (jSONObject == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click");
        String str = "";
        if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("common");
        if (jSONObjectOptJSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("first_show");
        if (jSONObjectOptJSONObject3 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        }
        arrayList.add(str);
        if (function1 != null) {
            function1.invoke(arrayList);
        }
    }

    public final RoomBundleParams businessParams2Parcelable(String str, Function1<? super String, Unit> function1) {
        JSONObject jSONObjectCreateJSONObject;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        RoomBundleParams roomBundleParams = new RoomBundleParams();
        roomBundleParams.a = new CommonEnterParamsData(0);
        if (str == null || (jSONObjectCreateJSONObject = createJSONObject(str, "business_live_params", function1)) == null) {
            return roomBundleParams;
        }
        Iterator<String> itKeys = jSONObjectCreateJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObjectCreateJSONObject.optJSONObject(next);
            if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.ECOM_LIVE_PARAMS))) {
                setBusinessParamsString(new ALambdaS890S0100000_6(roomBundleParams, 653), jSONObjectOptJSONObject);
            } else if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.ROOM_ENTER_AD_PARAMS))) {
                setBusinessParamsString(new ALambdaS890S0100000_6(roomBundleParams, 654), jSONObjectOptJSONObject);
            } else {
                JSONObject jSONObjectOptJSONObject2 = null;
                HashMap<String, String> map3 = null;
                HashMap<String, String> enterRoom = null;
                if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.LIVE_COMMUNITY_PARAMS))) {
                    setBusinessParamsString(new ALambdaS890S0100000_6(roomBundleParams, 655), jSONObjectOptJSONObject);
                    HashMap<String, String> map4 = roomBundleParams.k;
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("click");
                    }
                    putMapValueFromJSONObject(map4, jSONObjectOptJSONObject2);
                } else if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.LOCAL_LIFE_LIVE_PARAMS))) {
                    setBusinessParamsString(new ALambdaS890S0100000_6(roomBundleParams, 656), jSONObjectOptJSONObject);
                } else if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.ROOM_ENTER_PARAMS))) {
                    HashMap<String, String> enterClick = roomBundleParams.getEnterClick();
                    HashMap<String, String> enterCommon = roomBundleParams.getEnterCommon();
                    CommonEnterParamsData commonEnterParams = roomBundleParams.getCommonEnterParams();
                    if (commonEnterParams != null) {
                        enterRoom = commonEnterParams.getEnterRoom();
                    }
                    setBusinessParamsMap(jSONObjectOptJSONObject, enterClick, enterCommon, enterRoom);
                } else if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.LIVE_EXTRA_PARAMS))) {
                    CommonEnterParamsData commonEnterParams2 = roomBundleParams.getCommonEnterParams();
                    if (commonEnterParams2 != null) {
                        map = commonEnterParams2.d;
                    } else {
                        map = null;
                    }
                    CommonEnterParamsData commonEnterParams3 = roomBundleParams.getCommonEnterParams();
                    if (commonEnterParams3 != null) {
                        map2 = commonEnterParams3.c;
                    } else {
                        map2 = null;
                    }
                    CommonEnterParamsData commonEnterParams4 = roomBundleParams.getCommonEnterParams();
                    if (commonEnterParams4 != null) {
                        map3 = commonEnterParams4.f;
                    }
                    setBusinessParamsMap(jSONObjectOptJSONObject, map, map2, map3);
                } else if (Intrinsics.areEqual(next, C0BO1.LIZ(BusinessParamsType.LIVE_GAMECP_PARAMS))) {
                    setBusinessParamsString(new ALambdaS890S0100000_6(roomBundleParams, 657), jSONObjectOptJSONObject);
                }
            }
        }
        return roomBundleParams;
    }

    public final JSONObject createJSONObject(String str, String name, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObject = null;
        if (str == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.par16.ut.roo30", "cjsonob", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (jSONObject == null && function1 != null) {
            function1.invoke(name);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final RoomBundleParams createRoomBundleParams(String str, String str2, Function1<? super String, Unit> function1) {
        RoomBundleParams roomBundleParamsEventParams2Parcelable;
        HashMap<String, String> eventFirstShow;
        HashMap<String, String> map;
        CommonEnterParamsData commonEnterParams;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        CommonEnterParamsData commonEnterParams2;
        HashMap<String, String> map4;
        if (str != null) {
            roomBundleParamsEventParams2Parcelable = INSTANCE.eventParams2Parcelable(str, function1);
        } else {
            roomBundleParamsEventParams2Parcelable = null;
        }
        RoomBundleParams roomBundleParamsBusinessParams2Parcelable = INSTANCE.businessParams2Parcelable(str2, function1);
        if (roomBundleParamsEventParams2Parcelable != null) {
            CommonEnterParamsData commonEnterParams3 = roomBundleParamsEventParams2Parcelable.getCommonEnterParams();
            if (commonEnterParams3 != null && (map3 = commonEnterParams3.e) != null && (commonEnterParams2 = roomBundleParamsBusinessParams2Parcelable.getCommonEnterParams()) != null && (map4 = commonEnterParams2.e) != null) {
                map4.putAll(map3);
            }
            CommonEnterParamsData commonEnterParams4 = roomBundleParamsEventParams2Parcelable.getCommonEnterParams();
            if (commonEnterParams4 != null && (map = commonEnterParams4.b) != null && (commonEnterParams = roomBundleParamsBusinessParams2Parcelable.getCommonEnterParams()) != null && (map2 = commonEnterParams.b) != null) {
                map2.putAll(map);
            }
            HashMap<String, String> eventFirstShow2 = roomBundleParamsEventParams2Parcelable.getEventFirstShow();
            if (eventFirstShow2 != null && (eventFirstShow = roomBundleParamsBusinessParams2Parcelable.getEventFirstShow()) != null) {
                eventFirstShow.putAll(eventFirstShow2);
            }
        }
        return roomBundleParamsBusinessParams2Parcelable;
    }

    public final void updateOuterTracker(Bundle bundle, boolean z, boolean z2) {
        List<MetricTrackerData> listEmptyList;
        RoomBundleParams roomBundleParamsData = getRoomBundleParamsData(bundle);
        if (roomBundleParamsData != null) {
            listEmptyList = roomBundleParamsData.e;
            if (listEmptyList != null) {
                for (MetricTrackerData metricTrackerData : listEmptyList) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (z) {
                        INSTANCE.putIfNotEmpty(linkedHashMap, metricTrackerData.e);
                    }
                    if (z2) {
                        INSTANCE.putIfNotEmpty(linkedHashMap, metricTrackerData.f);
                    }
                    INSTANCE.putIfNotEmpty(linkedHashMap, metricTrackerData.g);
                    metricTrackerData.a = linkedHashMap;
                }
            }
        } else {
            listEmptyList = null;
        }
        LinkedList<MetricTrackerData> linkedList = new LinkedList<>();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedList.addAll(listEmptyList);
        LIZ = linkedList;
    }

    public final void setBusinessParamsMap(JSONObject jSONObject, HashMap<String, String> map, HashMap<String, String> map2, HashMap<String, String> map3) {
        if (jSONObject == null) {
            return;
        }
        if (map != null) {
            INSTANCE.putMapValueFromJSONObject(map, jSONObject.optJSONObject("click"));
        }
        if (map2 != null) {
            INSTANCE.putMapValueFromJSONObject(map2, jSONObject.optJSONObject("common"));
        }
        if (map3 != null) {
            INSTANCE.putMapValueFromJSONObject(map3, jSONObject.optJSONObject("first_show"));
        }
    }
}
