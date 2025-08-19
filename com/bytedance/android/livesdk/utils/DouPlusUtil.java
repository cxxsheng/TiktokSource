package com.bytedance.android.livesdk.utils;

import X.InterfaceC18531077m;
import android.os.Bundle;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class DouPlusUtil {
    public static JSONObject LIZ;
    public static HashMap<String, String> LIZIZ;

    public static boolean LIZJ(DataCenter dataCenter) {
        if (dataCenter != null && ((Boolean) dataCenter.get("enter_from_dou_plus", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        if (dataCenter != null && ((Boolean) dataCenter.get("enter_from_effect_ad", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public static Map<String, String> LJ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return new HashMap();
        }
        return (Map) dataCenter.get("live_douplus_log_extra", (String) new HashMap());
    }

    public static Map<String, String> LJFF(DataCenter dataCenter) {
        Map<String, String> map;
        if (dataCenter != null && (map = (Map) dataCenter.get("live_effect_ad_log_extra_map", (String) new HashMap())) != null) {
            return map;
        }
        return new HashMap();
    }

    public static PluginProperty<Boolean> LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_enter_dou_plus_entry_");
        sb.append(str);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    public static PluginProperty<Long> LJII(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_live_room_times_");
        sb.append(str);
        return new PluginProperty<>(StringBuilderCache.release(sb), 0L);
    }

    public static int LJIIIIZZ(DataCenter dataCenter) {
        if (dataCenter == null || !LIZLLL(dataCenter)) {
            return 0;
        }
        return ((Integer) dataCenter.get("live_ad_type", (String) 0)).intValue();
    }

    public static boolean enterRoomNeedClick(DataCenter dataCenter) {
        if (dataCenter != null && ((Boolean) dataCenter.get("param_send_ad_click_event", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public static PluginProperty<Boolean> getMorePanelShowDouPlusEntry(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_show_dou_plus_entry_on_more_panel_");
        sb.append(str);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[PHI: r3
      0x0045: PHI (r3v1 com.bytedance.android.live.base.model.commerce.DouPlusEntry) = 
      (r3v3 com.bytedance.android.live.base.model.commerce.DouPlusEntry)
      (r3v5 com.bytedance.android.live.base.model.commerce.DouPlusEntry)
     binds: [B:13:0x0036, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.commerce.DouPlusEntry LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter r5) {
        /*
            java.lang.String r4 = "data_dou_plus_promote_entry"
            if (r5 == 0) goto L47
            com.bytedance.android.live.base.model.commerce.DouPlusEntry r0 = com.bytedance.android.live.base.model.commerce.DouPlusEntry.defaultOne()
            java.lang.Object r3 = r5.get(r4, r0)
            com.bytedance.android.live.base.model.commerce.DouPlusEntry r3 = (com.bytedance.android.live.base.model.commerce.DouPlusEntry) r3
            java.lang.String r1 = "data_dou_plus_share_entry_enable"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r5.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
        L1e:
            r2 = 1
            if (r5 == 0) goto L38
            java.lang.String r1 = "data_room"
            r0 = 0
            java.lang.Object r0 = r5.get(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L38
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r0.getRoomAuthStatus()
            if (r0 == 0) goto L38
            boolean r0 = r0.isEnableDouPlus()
            if (r0 == 0) goto L45
        L38:
            r3.enableShareEntry = r2
            com.bytedance.android.live.base.model.commerce.DouPlusEntry r0 = com.bytedance.android.live.base.model.commerce.DouPlusEntry.defaultOne()
            java.lang.Object r0 = r5.get(r4, r0)
            com.bytedance.android.live.base.model.commerce.DouPlusEntry r0 = (com.bytedance.android.live.base.model.commerce.DouPlusEntry) r0
            return r0
        L45:
            r2 = 0
            goto L38
        L47:
            com.bytedance.android.live.base.model.commerce.DouPlusEntry r3 = com.bytedance.android.live.base.model.commerce.DouPlusEntry.defaultOne()
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.DouPlusUtil.LIZIZ(com.bytedance.ies.sdk.widgets.DataCenter):com.bytedance.android.live.base.model.commerce.DouPlusEntry");
    }

    public static boolean LJIIIZ(InterfaceC18531077m interfaceC18531077m, DataCenter dataCenter) {
        if (interfaceC18531077m == null || !interfaceC18531077m.isDouPlusPromotion()) {
            if (dataCenter != null && ((DouPlusEntry) dataCenter.get("data_dou_plus_promote_entry", (String) DouPlusEntry.defaultOne())).hasDouPlusEntry) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LJIIJJI(Bundle bundle, DataCenter dataCenter) {
        if (dataCenter != null && bundle != null) {
            dataCenter.lambda$put$1("enter_from_dou_plus", Boolean.valueOf(bundle.getBoolean("enter_from_dou_plus", false)));
            dataCenter.lambda$put$1("live_douplus_log_extra", bundle.getSerializable("live_douplus_log_extra"));
        }
    }

    public static void LIZ(Bundle bundle, DataCenter dataCenter) {
        if (bundle != null && dataCenter != null) {
            if (bundle.getBoolean("enter_from_effect_ad", false)) {
                Boolean bool = Boolean.FALSE;
                dataCenter.lambda$put$1("enter_from_effect_ad", bool);
                dataCenter.lambda$put$1("live_ad_type", 0);
                dataCenter.lambda$put$1("live_effect_ad_log_extra_map", new HashMap());
                dataCenter.lambda$put$1("param_send_ad_click_event", bool);
                dataCenter.lambda$put$1("param_live_after_seconds_track_click", 0);
                dataCenter.lambda$put$1("param_live_after_seconds_track_click", 0);
            }
            if (bundle.getBoolean("enter_from_dou_plus", false)) {
                dataCenter.lambda$put$1("enter_from_dou_plus", Boolean.FALSE);
                dataCenter.lambda$put$1("live_douplus_log_extra", new HashMap());
            }
        }
    }

    public static void LJIIL(Bundle bundle, DataCenter dataCenter) {
        if (dataCenter != null && bundle != null) {
            dataCenter.lambda$put$1("enter_from_effect_ad", Boolean.valueOf(bundle.getBoolean("enter_from_effect_ad", false)));
            dataCenter.lambda$put$1("live_effect_ad_log_extra_map", bundle.getSerializable("live_effect_ad_log_extra_map"));
            dataCenter.lambda$put$1("auto_open_live_ad_landing_page", Boolean.valueOf(bundle.getBoolean("auto_open_live_ad_landing_page", false)));
            dataCenter.lambda$put$1("param_send_ad_click_event", Boolean.valueOf(bundle.getBoolean("param_send_ad_click_event")));
            dataCenter.lambda$put$1("param_live_stay_send_click_delay", Integer.valueOf(bundle.getInt("param_live_stay_send_click_delay")));
            dataCenter.lambda$put$1("param_live_after_seconds_track_click", Integer.valueOf(bundle.getInt("param_live_after_seconds_track_click")));
            try {
                dataCenter.lambda$put$1("live_ad_type", Integer.valueOf(Integer.parseInt(bundle.getString("live_ad_type"))));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.dou22", "seenfefad", "java/lang/Exception", ProfileManager.VERSION);
                dataCenter.lambda$put$1("live_ad_type", 0);
            }
        }
    }

    public static void LJIIJ(DouPlusEntry douPlusEntry, Room room, DataCenter dataCenter) {
        if (douPlusEntry == null) {
            douPlusEntry = DouPlusEntry.defaultOne();
        }
        if (room != null) {
            room.setDouPlusPromotion(douPlusEntry.hasDouPlusEntry);
        }
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_dou_plus_promote_entry", douPlusEntry);
        }
    }
}
