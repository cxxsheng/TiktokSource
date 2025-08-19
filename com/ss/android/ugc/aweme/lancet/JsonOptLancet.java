package com.ss.android.ugc.aweme.lancet;

import X.C1290790jaM;
import X.C2337881GWp;
import X.InterfaceC2322471Foo;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.JsonOptAB;
import com.ss.android.ugc.aweme.experiment.SearchLiveMemOptExperiment;
import com.ss.android.ugc.aweme.lancet.gson.bean.DataBean;
import com.ss.android.ugc.aweme.lancet.gson.bean.HybridResponseBean;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class JsonOptLancet {
    public static List<String> jsonArrToList(JsonArray jsonArray) {
        try {
            ArrayList arrayList = new ArrayList(jsonArray.size());
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getAsString());
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jso8", "jarr1tli", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return new ArrayList();
        }
    }

    public static CheckFilter toCheckFilter(JsonObject jsonObject) {
        CheckFilter checkFilter = new CheckFilter();
        try {
            JsonObject asJsonObject = jsonObject.getAsJsonObject("filter");
            HashMap map = new HashMap(asJsonObject.size());
            for (String str : InterfaceC2322471Foo.LIZ) {
                map.put(str, jsonArrToList(asJsonObject.getAsJsonArray(str)));
            }
            return new CheckFilter(map, jsonArrToList(jsonObject.getAsJsonArray("category")), jsonObject.get("id").getAsString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jso8", "tchfil", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return checkFilter;
        }
    }

    public String obtainRoomData(String str) {
        if (!((Boolean) SearchLiveMemOptExperiment.LIZ.getValue()).booleanValue()) {
            return (String) Origin.call();
        }
        try {
            if (str.contains("user_info")) {
                String strLIZ = C1290790jaM.LIZ("user_info", str);
                if (strLIZ.contains("room_data")) {
                    return C1290790jaM.LIZ("room_data", strLIZ);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jso8", "obtainRoomData", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return null;
        }
    }

    public static C2337881GWp resToResponseStepOne(String str) {
        if (!JsonOptAB.LIZ()) {
            return (C2337881GWp) Origin.call();
        }
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            DataBean data = ((HybridResponseBean) GsonUtil.fromJson(str, HybridResponseBean.class)).getData();
            c2337881GWp.LIZJ = data.getUpdateTime();
            c2337881GWp.LIZLLL = data.getDuration();
            c2337881GWp.LJ = data.getSettingId();
            c2337881GWp.LIZIZ = ConvertUtil.toSwitchConfig(data.getEnableSwitch());
            JsonObject allEventSample = data.getAllEventSample();
            HashMap map = new HashMap(allEventSample.size());
            for (Map.Entry<String, JsonElement> entry : allEventSample.entrySet()) {
                map.put(entry.getKey(), Integer.valueOf(entry.getValue().getAsInt()));
            }
            c2337881GWp.LJFF = map;
            c2337881GWp.LJI = data.getHostList();
            c2337881GWp.LJII = toCheckFilter(data.getCheckFilter());
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jso8", "res4tres1steone", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public static C2337881GWp resToResponseStepTwo(String str) {
        if (!JsonOptAB.LIZ()) {
            return (C2337881GWp) Origin.call();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            c2337881GWp.LIZ = ConvertUtil.toBidInfo(new JSONObject(C1290790jaM.LIZIZ(str, new String[]{"data", "bid_info"})), Long.parseLong(C1290790jaM.LIZIZ(str, new String[]{"data", "setting_id"}).trim()), false);
            HashMap map = new HashMap();
            map.put("bid_count", Long.valueOf(c2337881GWp.LIZ.bidInfoMap.size()));
            map.put("regex_count", Long.valueOf(c2337881GWp.LIZ.regexList.size()));
            map.put("setting_parse_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            InternalWatcher.LIZ(null, "setting_parse_perf", null, map);
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.jso8", "res4tres1stetwo", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }
}
