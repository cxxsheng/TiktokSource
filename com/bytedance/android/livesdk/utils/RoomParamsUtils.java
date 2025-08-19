package com.bytedance.android.livesdk.utils;

import O.O;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class RoomParamsUtils {
    public static final RoomParamsUtils LIZ = new RoomParamsUtils();
    public static final WeakHashMap<Context, Long> LIZIZ = new WeakHashMap<>();

    public static HashMap LIZ(DataCenter dataCenter) {
        try {
            return (HashMap) dataCenter.get("data_room_business_extra", (String) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.roo23", "gexma", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("RoomParamsUtils", e);
            return null;
        }
    }

    @JvmStatic
    public static final String getCountdownTaskParams(DataCenter dataCenter) {
        if (dataCenter != null) {
            LIZ.getClass();
            HashMap mapLIZ = LIZ(dataCenter);
            if (mapLIZ != null) {
                return (String) mapLIZ.get("countdown_task");
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final String getLiveActivityParams(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LIZ.getClass();
        HashMap mapLIZ = LIZ(dataCenter);
        if (mapLIZ != null) {
            return (String) mapLIZ.get("live_activity");
        }
        return null;
    }

    @JvmStatic
    public static final boolean hasCountdownTask(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        LIZ.getClass();
        HashMap mapLIZ = LIZ(dataCenter);
        if (mapLIZ == null || !mapLIZ.containsKey("countdown_task")) {
            return false;
        }
        return true;
    }

    public static Map LIZIZ(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, String> getLiveActivityListParams(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        String liveActivityParams = getLiveActivityParams(dataCenter);
        if (liveActivityParams != null) {
            JSONObject jSONObject = new JSONObject(liveActivityParams);
            LIZ.getClass();
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(LIZIZ(jSONObject));
            if (!mutableMap.containsKey("action_source")) {
                mutableMap.put("action_source", "0");
            }
            return mutableMap;
        }
        return new HashMap();
    }

    @JvmStatic
    public static final void setBusinessExtra(DataCenter dataCenter, String str) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (str != null && str.length() != 0) {
            try {
                dataCenter.lambda$put$1("data_room_business_extra", LIZIZ(new JSONObject(str)));
                ALogger.d("RoomParamsUtils", O.C("businessExtra is", str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.roo23", "sebusex", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RoomParamsUtils", e);
            }
        }
    }

    @JvmStatic
    public static final void setPreViewCouponId(Context context, DataCenter dataCenter, long j) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context == null || j <= 0) {
            return;
        }
        WeakHashMap<Context, Long> weakHashMap = LIZIZ;
        if (weakHashMap.get(context) != null) {
            return;
        }
        weakHashMap.put(context, Long.valueOf(j));
        dataCenter.lambda$put$1("data_preview_coupon_id", Long.valueOf(j));
    }
}
