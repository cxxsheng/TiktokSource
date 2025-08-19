package com.bytedance.android.livesdk.utils;

import X.C274780Aj3;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveSearchFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class LiveRoomEventParamUtils {
    public static String getLiveRoomActionType() {
        return LIZ("action_type");
    }

    public static String getLiveRoomEnterMethod() {
        return LIZ("enter_method");
    }

    public static String getIESLiveEffectAdTrackExtraServiceKey() {
        return Mob.CC.getValue("IESLiveEffectAdTrackExtraServiceKey", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class));
    }

    public static String getEnterVideoId() {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && filter.getMap().containsKey("video_id")) {
            return filter.getMap().get("video_id");
        }
        return "";
    }

    public static String getIsOtherChannel() {
        if (!TextUtils.isEmpty(Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class)))) {
            return Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class));
        }
        return LIZ("is_other_channel");
    }

    public static String getLiveRoomEnterFromMerge() {
        String str;
        String str2;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            if (!filter.getMap().containsKey("enter_from")) {
                str = "";
            } else {
                str = filter.getMap().get("enter_from");
            }
            if (!filter.getMap().containsKey("source")) {
                str2 = "";
            } else {
                str2 = filter.getMap().get("source");
            }
            Map<String, String> map = filter.getMap();
            LogValueMapUtil.dataMapping(str, str2, map);
            if (LiveFlavorUtils.isDouyin && map.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(map.get("enter_from_ad_type"))) {
                return map.get("enter_from_ad_type");
            }
            if (map.containsKey("enter_from_merge") && !TextUtils.isEmpty(map.get("enter_from_merge"))) {
                return map.get("enter_from_merge");
            }
        }
        return "";
    }

    public static String LIZ(String str) {
        return Mob.CC.getValue(str, MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
    }

    public static void handleLiveAdExtraData(JSONObject jSONObject) {
        try {
            jSONObject.put("action_type", getLiveRoomActionType());
            jSONObject.put("enter_method", getLiveRoomEnterMethod());
            jSONObject.put("enter_from_merge", getLiveRoomEnterFromMerge());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv701", "hlivadexd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Map<String, String> getSearchParams(long j) {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(LiveSearchLog.class);
        HashMap map = new HashMap(2);
        if (filter instanceof IMiddlewarePageFilter) {
            if (filter.getMap().containsKey("search_id")) {
                map.put("search_id", filter.getMap().get("search_id"));
            }
            if (filter.getMap().containsKey("search_type")) {
                map.put("search_type", filter.getMap().get("search_type"));
            }
        }
        if (filter2 instanceof IMiddlewareLiveSearchFilter) {
            IMiddlewareLiveSearchFilter iMiddlewareLiveSearchFilter = (IMiddlewareLiveSearchFilter) filter2;
            if (iMiddlewareLiveSearchFilter.getData() != null && iMiddlewareLiveSearchFilter.getData().getSearchParams() != null) {
                map.put("search_params", iMiddlewareLiveSearchFilter.getData().getSearchParams());
            }
            if (iMiddlewareLiveSearchFilter.getData() != null && iMiddlewareLiveSearchFilter.getData().getSearchParamsMap().containsKey(Long.valueOf(j))) {
                map.put("search_params", iMiddlewareLiveSearchFilter.getData().getSearchParamsMap().get(Long.valueOf(j)));
            }
        }
        return map;
    }
}
