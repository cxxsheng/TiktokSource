package com.bytedance.android.livesdk.log;

import X.AbstractC212611182c;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class MiddlewareLiveTraceLogger extends AbstractC212611182c {
    public static MiddlewareLiveTraceLogger LIZ;

    public static synchronized MiddlewareLiveTraceLogger inst() {
        if (LIZ == null) {
            LIZ = new MiddlewareLiveTraceLogger();
        }
        return LIZ;
    }

    @Override // X.AbstractC212611182c
    public final JSONObject LJIIIZ() throws JSONException {
        String currentUserIdStr;
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        String str3 = "";
        if (filter instanceof IMiddlewareRoomFilter) {
            IMiddlewareRoomFilter iMiddlewareRoomFilter = (IMiddlewareRoomFilter) filter;
            Map<String, String> map = iMiddlewareRoomFilter.getMap();
            if (!map.containsKey("room_id")) {
                str2 = "";
            } else {
                str2 = map.get("room_id");
            }
            if (map.containsKey("anchor_id")) {
                str3 = map.get("anchor_id");
            }
            currentUserIdStr = iMiddlewareRoomFilter.getCurrentUserIdStr();
            str = str3;
            str3 = str2;
        } else {
            currentUserIdStr = "0";
            str = "";
        }
        try {
            jSONObject.put("user_id", currentUserIdStr);
            jSONObject.put("room_id", str3);
            jSONObject.put("anchor_id", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.mid11", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
