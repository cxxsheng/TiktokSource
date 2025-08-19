package com.bytedance.android.livesdk.log;

import X.AbstractC212611182c;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class LiveTraceLogger extends AbstractC212611182c {
    public static LiveTraceLogger LIZ;

    public static synchronized LiveTraceLogger inst() {
        if (LIZ == null) {
            LIZ = new LiveTraceLogger();
        }
        return LIZ;
    }

    @Override // X.AbstractC212611182c
    public final JSONObject LJIIIZ() throws JSONException {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        String str3 = "";
        if (!(filter instanceof IMiddlewareRoomFilter)) {
            str = "";
            str2 = "";
        } else {
            IMiddlewareRoomFilter iMiddlewareRoomFilter = (IMiddlewareRoomFilter) filter;
            if (!iMiddlewareRoomFilter.getMap().containsKey("room_id")) {
                str2 = "";
            } else {
                str2 = iMiddlewareRoomFilter.getMap().get("room_id");
            }
            if (iMiddlewareRoomFilter.getMap().containsKey("anchor_id")) {
                str3 = iMiddlewareRoomFilter.getMap().get("anchor_id");
            }
            String currentUserIdStr = iMiddlewareRoomFilter.getCurrentUserIdStr();
            str = str3;
            str3 = currentUserIdStr;
        }
        try {
            jSONObject.put("user_id", str3);
            jSONObject.put("room_id", str2);
            jSONObject.put("anchor_id", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.liv458", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
