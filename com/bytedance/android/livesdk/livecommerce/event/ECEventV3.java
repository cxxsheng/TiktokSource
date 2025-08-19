package com.bytedance.android.livesdk.livecommerce.event;

import X.C0OV6;
import X.C19871112iA;
import X.C2346411GmK;
import X.C622130OLo;
import X.C622150OLq;
import X.C622160OLr;
import Y.ARunnableS350S0100000_14;
import android.text.TextUtils;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.response.RoomInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "废弃，请使用ECParamEvent")
/* loaded from: classes7.dex */
public abstract class ECEventV3 {
    public String LIZ;
    public final boolean LIZIZ;
    public C622160OLr LIZJ;

    public void LJII() {
        if (TextUtils.isEmpty(this.LIZ)) {
            return;
        }
        AsyncTaskKt.asyncEvent(new ARunnableS350S0100000_14(this, 0));
    }

    public ECEventV3(String str) {
        this.LIZIZ = true;
        LJI(str);
    }

    public ECEventV3 LJ(Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                String str2 = map.get(str);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    LIZLLL(str, str2);
                }
            }
        }
        return this;
    }

    public final void LJIIIZ(Map map) {
        if (map != null) {
            Map map2 = (Map) map.get("all");
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    LIZLLL((String) entry.getKey(), (String) entry.getValue());
                }
            }
            Map map3 = (Map) map.get(this.LIZ);
            if (map3 != null) {
                for (Map.Entry entry2 : map3.entrySet()) {
                    LIZLLL((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
        }
    }

    public final void LJI(String str) {
        IStrategyService strategyService;
        this.LIZ = str;
        this.LIZJ = new C622160OLr();
        if (this.LIZIZ) {
            HashMap<String, String> mapLJIIIIZZ = C622130OLo.LJIIIIZZ();
            HashMap map = new HashMap();
            map.putAll(mapLJIIIIZZ);
            String str2 = (String) map.get("live_tracker_params");
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.get(next).toString());
                    }
                    map.remove("live_tracker_params");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece5", "olin", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            HashMap<String, String> mapLJIIZILJ = C622130OLo.LJIIZILJ();
            if (!mapLJIIZILJ.isEmpty()) {
                this.LIZJ.LIZLLL(mapLJIIZILJ);
            }
            LJFF(null, null);
            this.LIZJ.LIZLLL(map);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(C622150OLq.LIZIZ.LIZ);
            if (mapUnmodifiableMap != null) {
                this.LIZJ.LIZLLL(mapUnmodifiableMap);
            }
        }
        this.LIZJ.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
        this.LIZJ.LIZJ("enter_from", "live");
        this.LIZJ.LIZJ("ecom_group_type", "live");
        this.LIZJ.LIZJ("_param_live_platform", "live");
        if (C0OV6.LJJIJIL().LJJI()) {
            C0OV6 c0ov6LJJIJIL = C0OV6.LJJIJIL();
            this.LIZJ.LIZJ("display_room_id", c0ov6LJJIJIL.LJJJJJL());
            this.LIZJ.LIZJ("display_anchor_id", c0ov6LJJIJIL.LJJJJI());
            this.LIZJ.LIZJ("display_sec_anchor_id", c0ov6LJJIJIL.LJJJJIZL());
            this.LIZJ.LIZJ("display_follow_status", c0ov6LJJIJIL.LJJJJLL().get("follow_status"));
            RoomInfo roomInfoLJJJJL = c0ov6LJJIJIL.LJJJJL();
            if (roomInfoLJJJJL != null && roomInfoLJJJJL.getEcomLinkmicRoomIds() != null) {
                this.LIZJ.LIZJ("ecom_linkmic_room_ids", GsonProtectorUtils.toJson(C19871112iA.LIZ, roomInfoLJJJJL.getEcomLinkmicRoomIds()));
            }
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
            Integer num = (Integer) strategyService.getFeature("live_ohr_common_result", -1);
            Object feature = strategyService.getFeature("live_ohr_realtime_result", -1);
            Integer num2 = (Integer) strategyService.getFeature("live_har_status", -1);
            if (num != null) {
                this.LIZJ.LIZJ("live_ohr_common_result", num.toString());
            }
            if (feature != null) {
                this.LIZJ.LIZJ("live_ohr_realtime_result", num.toString());
            }
            if (num2 != null) {
                this.LIZJ.LIZJ("live_har_status", num2.toString());
            }
        }
    }

    public final ECEventV3 LIZ(String str, String str2) {
        this.LIZJ.LIZJ(str, str2);
        return this;
    }

    public final void LIZIZ(int i, String str) {
        this.LIZJ.LIZ(i, str);
    }

    public final void LIZJ(long j, String str) {
        this.LIZJ.LIZIZ(j, str);
    }

    public final void LIZLLL(String str, String str2) {
        this.LIZJ.LIZJ(str, str2);
    }

    public ECEventV3(String str, int i) {
        this.LIZIZ = true;
        this.LIZIZ = false;
        LJI(str);
    }

    public final void LJIIIIZZ(final String str, final String str2) {
        if (TextUtils.isEmpty(this.LIZ)) {
            return;
        }
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OLp
            @Override // java.lang.Runnable
            public final void run() {
                ECEventV3 eCEventV3 = this.a;
                String str3 = str;
                String str4 = str2;
                eCEventV3.getClass();
                if (str3 != null && str4 != null) {
                    C625110OXa.LIZLLL(eCEventV3.LIZ, str3, PageFinder.via(str4), eCEventV3.LIZJ.LIZ);
                    return;
                }
                C625110OXa.LJ(eCEventV3.LIZ, eCEventV3.LIZJ.LIZ);
            }
        });
    }

    public final void LJFF(String str, String str2) {
        JSONObject jSONObjectLJJIL;
        try {
            ExtraController extraControllerLJJJJI = ExtraController.LJJJJI(str, str2);
            if (extraControllerLJJJJI.LJJI() && (jSONObjectLJJIL = extraControllerLJJJJI.LJJIL()) != null) {
                Iterator<String> itKeys = jSONObjectLJJIL.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.LIZJ.LIZJ(next, jSONObjectLJJIL.optString(next, ""));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece5", "appasthrld", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        Map<String, String> map = this.LIZJ.LIZ;
        if (map != null) {
            HashMap map2 = (HashMap) map;
            map2.remove("pass_through_log_data");
            map2.remove("multi_room_data");
            map2.remove("single_room_data");
        }
    }

    public ECEventV3(C0OV6 c0ov6, String str) {
        HashMap map;
        IStrategyService strategyService;
        C2346411GmK c2346411GmKLJIILLIIL;
        this.LIZIZ = true;
        if (c0ov6 != null && BusinessSample.getLIVE_PROMOTION_ITEM_ASYNC_EVENT() == 1) {
            this.LIZ = str;
            this.LIZJ = new C622160OLr();
            HashMap<String, String> mapLJIIIZ = C622130OLo.LJIIIZ(c0ov6);
            HashMap map2 = new HashMap();
            map2.putAll(mapLJIIIZ);
            String str2 = (String) map2.get("live_tracker_params");
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject.get(next).toString());
                    }
                    map2.remove("live_tracker_params");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece5", "nein", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            if (c0ov6.LJJI() && (c2346411GmKLJIILLIIL = c0ov6.LJIILLIIL()) != null) {
                if (c2346411GmKLJIILLIIL.gl1().getValue().containsKey("jump_schema")) {
                    map = new HashMap(c2346411GmKLJIILLIIL.gl1().getValue());
                    map.remove("jump_schema");
                } else {
                    map = (HashMap) c2346411GmKLJIILLIIL.gl1().getValue();
                }
            } else {
                map = new HashMap();
            }
            if (!map.isEmpty()) {
                this.LIZJ.LIZLLL(map);
            }
            LJFF(c0ov6.LJJJJJL(), c0ov6.LJJIIZI());
            this.LIZJ.LIZLLL(map2);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(C622150OLq.LIZIZ.LIZ);
            if (mapUnmodifiableMap != null) {
                this.LIZJ.LIZLLL(mapUnmodifiableMap);
            }
            this.LIZJ.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
            this.LIZJ.LIZJ("enter_from", "live");
            this.LIZJ.LIZJ("ecom_group_type", "live");
            this.LIZJ.LIZJ("_param_live_platform", "live");
            this.LIZJ.LIZJ("display_room_id", c0ov6.LJJJJJL());
            this.LIZJ.LIZJ("display_anchor_id", c0ov6.LJJJJI());
            this.LIZJ.LIZJ("display_sec_anchor_id", c0ov6.LJJJJIZL());
            this.LIZJ.LIZJ("display_follow_status", c0ov6.LJJJJLL().get("follow_status"));
            RoomInfo roomInfoLJJJJL = c0ov6.LJJJJL();
            if (roomInfoLJJJJL != null && roomInfoLJJJJL.getEcomLinkmicRoomIds() != null) {
                this.LIZJ.LIZJ("ecom_linkmic_room_ids", GsonProtectorUtils.toJson(C19871112iA.LIZ, roomInfoLJJJJL.getEcomLinkmicRoomIds()));
            }
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
                Integer num = (Integer) strategyService.getFeature("live_ohr_common_result", -1);
                Object feature = strategyService.getFeature("live_ohr_realtime_result", -1);
                Integer num2 = (Integer) strategyService.getFeature("live_har_status", -1);
                if (num != null) {
                    this.LIZJ.LIZJ("live_ohr_common_result", num.toString());
                }
                if (feature != null) {
                    this.LIZJ.LIZJ("live_ohr_realtime_result", num.toString());
                }
                if (num2 != null) {
                    this.LIZJ.LIZJ("live_har_status", num2.toString());
                    return;
                }
                return;
            }
            return;
        }
        LJI(str);
    }
}
