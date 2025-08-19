package com.bytedance.push.settings;

import X.C0HAX;
import X.C0HB5;
import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C0HW1;
import X.C0HZA;
import X.C0HZF;
import X.C441160HBn;
import X.C446300HVh;
import X.C446860HXl;
import X.C448030Hao;
import X.C448040Hap;
import X.C448210Hb6;
import X.C448250HbA;
import X.C448280HbD;
import X.C448290HbE;
import X.C448310HbG;
import X.C448330HbI;
import X.C448340HbJ;
import X.C448350HbK;
import X.C448370HbM;
import X.C448490HbY;
import X.C448500HbZ;
import X.C448510Hba;
import X.C448560Hbf;
import X.C448600Hbj;
import X.C448620Hbl;
import X.C448630Hbm;
import X.C448640Hbn;
import X.C448650Hbo;
import X.C448660Hbp;
import X.C448670Hbq;
import X.C448680Hbr;
import X.C448690Hbs;
import X.C448700Hbt;
import X.C448710Hbu;
import X.C448720Hbv;
import X.C448730Hbw;
import X.C448740Hbx;
import X.C448750Hby;
import X.C448760Hbz;
import X.C448770Hc0;
import X.C448780Hc1;
import X.C448810Hc4;
import X.C450480Hel;
import X.C450670Hf4;
import X.C451110Hfm;
import X.C451140Hfp;
import X.C451620Hgb;
import X.C452220HhZ;
import X.C452230Hha;
import X.C452390Hhq;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushOnlineSettings$$SettingImpl implements PushOnlineSettings {
    public final C0HCH LIZJ;
    public final C448280HbD LIZLLL;

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_request_settings_interval")) {
            return this.LIZJ.getLong("ttpush_request_settings_interval");
        }
        return 3600000L;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIIIIZZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("need_control_miui_flares_v2")) {
            return this.LIZJ.getBoolean("need_control_miui_flares_v2");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final String LJIIIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("pull_redbadge_strategy")) {
            return this.LIZJ.getString("pull_redbadge_strategy");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("allow_profile_id")) {
            return this.LIZJ.getBoolean("allow_profile_id");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("need_kill_all_if_main_process_died")) {
            return this.LIZJ.getBoolean("need_kill_all_if_main_process_died");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIILIIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("allow_settings_notify_enable")) {
            return this.LIZJ.getBoolean("allow_settings_notify_enable");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIILLIIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("pass_though_new_activity")) {
            return this.LIZJ.getBoolean("pass_though_new_activity");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJIIZILJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_redbadge_auto_dismiss")) {
            return this.LIZJ.getBoolean("enable_redbadge_auto_dismiss");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LJIJJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_upload_switch_interval")) {
            return this.LIZJ.getLong("ttpush_upload_switch_interval");
        }
        return 86400000L;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LJIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("notification_small_icon_style")) {
            return this.LIZJ.getInt("notification_small_icon_style");
        }
        return 0;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LJJIFFI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("receiver_message_wakeup_screen_time")) {
            return this.LIZJ.getInt("receiver_message_wakeup_screen_time");
        }
        return 5000;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJIIJZLJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_shut_push_on_stop_service")) {
            return this.LIZJ.getBoolean("ttpush_shut_push_on_stop_service");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJIIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("remove_auto_boot_v2")) {
            return this.LIZJ.getBoolean("remove_auto_boot_v2");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_backup_token_refresh")) {
            return this.LIZJ.getBoolean("enable_backup_token_refresh");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJIJIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_monitor_channel_create")) {
            return this.LIZJ.getBoolean("enable_monitor_channel_create");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LJJIJLIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("wakeup_support_strategy")) {
            return this.LIZJ.getInt("wakeup_support_strategy");
        }
        return 1;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJJJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_honor_business_notification_dialog")) {
            return this.LIZJ.getBoolean("enable_honor_business_notification_dialog");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJJJJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("allow_spread_out_message")) {
            return this.LIZJ.getBoolean("allow_spread_out_message");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJJJJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_gif_permission_page")) {
            return this.LIZJ.getBoolean("enable_gif_permission_page");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LJJJJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("check_sign_v2")) {
            return this.LIZJ.getInt("check_sign_v2");
        }
        return 0;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final String LJJJLZIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ab_tag")) {
            return this.LIZJ.getString("ab_tag");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LJJLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("auto_start_push_delay_in_mill")) {
            return this.LIZJ.getLong("auto_start_push_delay_in_mill");
        }
        return PageSessionHandleDelay.DEFAULT;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJLIIIIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("use_hw_manifest_appid")) {
            return this.LIZJ.getBoolean("use_hw_manifest_appid");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LJJLIIIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("notification_sound_mode")) {
            return this.LIZJ.getInt("notification_sound_mode");
        }
        return 0;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LJJLIIIJJIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_update_sender_interval")) {
            return this.LIZJ.getLong("ttpush_update_sender_interval");
        }
        return 10800000L;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final String LJJLIIIJLJLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("not_allow_alive_when_no_main_process_list")) {
            return this.LIZJ.getString("not_allow_alive_when_no_main_process_list");
        }
        return "push,pushservice,smp";
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJLIIIJLLLLLLLZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("is_receiver_message_wakeup_screen")) {
            return this.LIZJ.getBoolean("is_receiver_message_wakeup_screen");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJLIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("allow_force_send_token")) {
            return this.LIZJ.getBoolean("allow_force_send_token");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJJZZIII() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("use_op_home_badge_v2")) {
            return this.LIZJ.getBoolean("use_op_home_badge_v2");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_enable_restrict_update_token")) {
            return this.LIZJ.getBoolean("ttpush_enable_restrict_update_token");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJLLILLLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("allow_cache_msg_to_db")) {
            return this.LIZJ.getBoolean("allow_cache_msg_to_db");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJLLJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_cached_android_id")) {
            return this.LIZJ.getBoolean("enable_cached_android_id");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LJZL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_pass_through_redbadge_show")) {
            return this.LIZJ.getBoolean("enable_pass_through_redbadge_show");
        }
        return true;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LLF() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("frontier_update_setting_interval")) {
            return this.LIZJ.getLong("frontier_update_setting_interval");
        }
        return 10080L;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LLFF() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_forbid_alias")) {
            return this.LIZJ.getInt("ttpush_forbid_alias");
        }
        return 0;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LLFZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_process_stats")) {
            return this.LIZJ.getBoolean("enable_process_stats");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final long LLIFFJFJJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_update_token_interval")) {
            return this.LIZJ.getLong("ttpush_update_token_interval");
        }
        return 86400000L;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final int LLIIII() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("pull_api_strategy")) {
            return this.LIZJ.getInt("pull_api_strategy");
        }
        return 0;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final boolean LLIIIILZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("kill_smp_after_vv_push")) {
            return this.LIZJ.getBoolean("kill_smp_after_vv_push");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C441160HBn LJIIJJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("delay_start_child_process_settings")) {
            String string = this.LIZJ.getString("delay_start_child_process_settings");
            C0HKN.LIZ(C448600Hbj.class, this.LIZLLL).getClass();
            return new C441160HBn(string);
        }
        C0HKN.LIZ(C448600Hbj.class, this.LIZLLL).getClass();
        return new C441160HBn();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448350HbK LJJJJLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("signal_report_settings")) {
            String string = this.LIZJ.getString("signal_report_settings");
            C0HKN.LIZ(C448760Hbz.class, this.LIZLLL).getClass();
            return (C448350HbK) C0HW1.LIZ(C448350HbK.class, string);
        }
        C0HKN.LIZ(C448760Hbz.class, this.LIZLLL).getClass();
        return new C448350HbK();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448340HbJ LJJJZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("notification_settings")) {
            String string = this.LIZJ.getString("notification_settings");
            C0HKN.LIZ(C448670Hbq.class, this.LIZLLL).getClass();
            return new C448340HbJ(string);
        }
        C0HKN.LIZ(C448670Hbq.class, this.LIZLLL).getClass();
        return new C448340HbJ();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C0HAX LJJLIIIJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("token_retry_config")) {
            String string = this.LIZJ.getString("token_retry_config");
            C0HKN.LIZ(C448780Hc1.class, this.LIZLLL).getClass();
            C0HAX c0hax = (C0HAX) C0HW1.LIZ(C0HAX.class, string);
            if (c0hax == null) {
                return new C0HAX();
            }
            return c0hax;
        }
        C0HKN.LIZ(C448780Hc1.class, this.LIZLLL).getClass();
        return new C0HAX();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C446300HVh LJJLJLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("push_monitor_settings")) {
            String string = this.LIZJ.getString("push_monitor_settings");
            C0HKN.LIZ(C448630Hbm.class, this.LIZLLL).getClass();
            C446300HVh c446300HVh = (C446300HVh) C0HW1.LIZ(C446300HVh.class, string);
            if (c446300HVh == null) {
                return new C446300HVh();
            }
            return c446300HVh;
        }
        C0HKN.LIZ(C448630Hbm.class, this.LIZLLL).getClass();
        return new C446300HVh();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C451140Hfp LJLIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("permission_event_settings_model")) {
            String string = this.LIZJ.getString("permission_event_settings_model");
            C0HKN.LIZ(C448730Hbw.class, this.LIZLLL).getClass();
            return (C451140Hfp) C0HW1.LIZ(C451140Hfp.class, string);
        }
        C0HKN.LIZ(C448730Hbw.class, this.LIZLLL).getClass();
        return new C451140Hfp();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C450480Hel LJLLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("pull_config")) {
            String string = this.LIZJ.getString("pull_config");
            C0HKN.LIZ(C448740Hbx.class, this.LIZLLL).getClass();
            return (C450480Hel) C0HW1.LIZ(C450480Hel.class, string);
        }
        C0HKN.LIZ(C448740Hbx.class, this.LIZLLL).getClass();
        return new C450480Hel();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C451110Hfm LJLZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("permission_boot_settings")) {
            String string = this.LIZJ.getString("permission_boot_settings");
            C0HKN.LIZ(C448720Hbv.class, this.LIZLLL).getClass();
            return (C451110Hfm) C0HW1.LIZ(C451110Hfm.class, string);
        }
        C0HKN.LIZ(C448720Hbv.class, this.LIZLLL).getClass();
        return new C451110Hfm();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448030Hao LLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("msg_call_back_settings")) {
            String string = this.LIZJ.getString("msg_call_back_settings");
            C0HKN.LIZ(C448640Hbn.class, this.LIZLLL).getClass();
            return new C448030Hao(string);
        }
        C0HKN.LIZ(C448640Hbn.class, this.LIZLLL).getClass();
        return new C448030Hao();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448370HbM LJIJJLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("opt_push_click_session_id")) {
            String string = this.LIZJ.getString("opt_push_click_session_id");
            C0HKN.LIZ(C448750Hby.class, this.LIZLLL).getClass();
            C448370HbM c448370HbM = (C448370HbM) C0HW1.LIZ(C448370HbM.class, string);
            if (c448370HbM == null) {
                C0HZA.LJ("PushClickReportOptSettingsConverter", "pushClickReportOptSettingsModel from json is null,return default object");
                return new C448370HbM();
            }
            return c448370HbM;
        }
        C0HKN.LIZ(C448750Hby.class, this.LIZLLL).getClass();
        return new C448370HbM();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C452390Hhq LJJII() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("gif_sys_permission_page_settings")) {
            String string = this.LIZJ.getString("gif_sys_permission_page_settings");
            C0HKN.LIZ(C448680Hbr.class, this.LIZLLL).getClass();
            C452390Hhq c452390Hhq = (C452390Hhq) C0HW1.LIZ(C452390Hhq.class, string);
            if (c452390Hhq == null) {
                C0HZA.LJ("GifSysPermissionPageSettingsConverter", "gifSysPermissionPageSettingsModel from json is null,return default object");
                return new C452390Hhq();
            }
            return c452390Hhq;
        }
        C0HKN.LIZ(C448680Hbr.class, this.LIZLLL).getClass();
        return new C452390Hhq();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C0HZF LJJIIZI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("un_duplicate_message_settings")) {
            String string = this.LIZJ.getString("un_duplicate_message_settings");
            C0HKN.LIZ(C448620Hbl.class, this.LIZLLL).getClass();
            C0HZF c0hzf = new C0HZF();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c0hzf.LIZ = jSONObject.optBoolean("enable_un_duplicate_message");
                c0hzf.LIZIZ = jSONObject.optInt("max_cache_message", CameraPositionSearchWaitTime.DEFAULT);
                c0hzf.LIZJ = jSONObject.optLong("max_cache_time_in_hour", 24L);
                return c0hzf;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.mes.unduplicate.UnDuplicateSettingsConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return c0hzf;
            }
        }
        C0HKN.LIZ(C448620Hbl.class, this.LIZLLL).getClass();
        return new C0HZF();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448560Hbf LJJJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("clear_notification_config")) {
            String string = this.LIZJ.getString("clear_notification_config");
            C0HKN.LIZ(C448650Hbo.class, this.LIZLLL).getClass();
            C448560Hbf c448560Hbf = (C448560Hbf) C0HW1.LIZ(C448560Hbf.class, string);
            if (c448560Hbf == null) {
                C0HZA.LJ("ClearNotificationSettingsConverter", "clearNotificationSettingsModel from json is null,return default object");
                return new C448560Hbf();
            }
            return c448560Hbf;
        }
        C0HKN.LIZ(C448650Hbo.class, this.LIZLLL).getClass();
        return new C448560Hbf();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C451620Hgb LJJLIIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("notification_params_config")) {
            String string = this.LIZJ.getString("notification_params_config");
            C0HKN.LIZ(C448660Hbp.class, this.LIZLLL).getClass();
            C451620Hgb c451620Hgb = (C451620Hgb) C0HW1.LIZ(C451620Hgb.class, string);
            if (c451620Hgb == null) {
                C0HZA.LJ(C448660Hbp.class.getSimpleName(), "NotificationParamsModel is null");
                return new C451620Hgb();
            }
            return c451620Hgb;
        }
        C0HKN.LIZ(C448660Hbp.class, this.LIZLLL).getClass();
        return new C451620Hgb();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C452230Hha LJJLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("google_custom_sys_dialog_config")) {
            String string = this.LIZJ.getString("google_custom_sys_dialog_config");
            C0HKN.LIZ(C448690Hbs.class, this.LIZLLL).getClass();
            C452230Hha c452230Hha = (C452230Hha) C0HW1.LIZ(C452230Hha.class, string);
            if (c452230Hha == null) {
                C0HZA.LJ("GoogleCustomSysDialogSettingsConverter", "customSysDialogConfig from json is null,return default object");
                return new C452230Hha();
            }
            return c452230Hha;
        }
        C0HKN.LIZ(C448690Hbs.class, this.LIZLLL).getClass();
        return new C452230Hha();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C452220HhZ LJLJJLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("custom_sys_dialog_config")) {
            String string = this.LIZJ.getString("custom_sys_dialog_config");
            C0HKN.LIZ(C448700Hbt.class, this.LIZLLL).getClass();
            C452220HhZ c452220HhZ = (C452220HhZ) C0HW1.LIZ(C452220HhZ.class, string);
            if (c452220HhZ == null) {
                C0HZA.LJ("CustomSysDialogSettingsConverter", "customSysDialogConfig from json is null,return default object");
                return new C452220HhZ();
            }
            return c452220HhZ;
        }
        C0HKN.LIZ(C448700Hbt.class, this.LIZLLL).getClass();
        return new C452220HhZ();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C450670Hf4 LLIIIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("permission_boot_channel_clear_config")) {
            String string = this.LIZJ.getString("permission_boot_channel_clear_config");
            C0HKN.LIZ(C448710Hbu.class, this.LIZLLL).getClass();
            if (string != null && !string.trim().isEmpty()) {
                return (C450670Hf4) C0HW1.LIZ(C450670Hf4.class, string);
            }
            return new C450670Hf4();
        }
        C0HKN.LIZ(C448710Hbu.class, this.LIZLLL).getClass();
        return new C450670Hf4();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448250HbA LJLJLLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("message_black_time_window")) {
            String string = this.LIZJ.getString("message_black_time_window");
            C0HKN.LIZ(C448490HbY.class, this.LIZLLL).getClass();
            C448250HbA c448250HbA = new C448250HbA();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448250HbA.LIZ = jSONObject.optBoolean("need_intercept");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("begin_time");
                if (jSONObjectOptJSONObject != null) {
                    c448250HbA.LIZIZ = jSONObjectOptJSONObject.optInt("hour", -1);
                    c448250HbA.LIZJ = jSONObjectOptJSONObject.optInt("minute", -1);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("end_time");
                if (jSONObjectOptJSONObject2 != null) {
                    c448250HbA.LIZLLL = jSONObjectOptJSONObject2.optInt("day", -1);
                    c448250HbA.LJ = jSONObjectOptJSONObject2.optInt("hour", -1);
                    c448250HbA.LJFF = jSONObjectOptJSONObject2.optInt("minute", -1);
                    return c448250HbA;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.no.MessageBlackTimeWindowConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return c448250HbA;
        }
        C0HKN.LIZ(C448490HbY.class, this.LIZLLL).getClass();
        return new C448250HbA();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448040Hap getClientIntelligenceSettings() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("client_intelligence_settings")) {
            String string = this.LIZJ.getString("client_intelligence_settings");
            C0HKN.LIZ(C448510Hba.class, this.LIZLLL).getClass();
            C448040Hap c448040Hap = new C448040Hap();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448040Hap.LIZ = jSONObject.optBoolean("enable_feature_report");
                c448040Hap.LIZIZ = jSONObject.optBoolean("allow_collect_client_feature");
                c448040Hap.LIZJ = jSONObject.optBoolean("enable_client_intelligence_push_show");
                c448040Hap.LIZLLL = jSONObject.optLong("feature_collect_time_out_in_mill");
                c448040Hap.LJ = jSONObject.optLong("check_client_feature_interval_in_mill");
                c448040Hap.LJFF = jSONObject.optLong("max_show_delay_time_in_mill");
                c448040Hap.LJII = jSONObject.optLong("min_message_show_interval_in_mill");
                c448040Hap.LJI = jSONObject.optLong("min_interval_from_launch_in_mill");
                c448040Hap.LJIIIIZZ = jSONObject.optInt("max_number_of_message_show_at_the_same_time");
                c448040Hap.LJIIIZ = jSONObject.optInt("client_intelligence_push_show_mode", 1);
                c448040Hap.LJIIJ = jSONObject.optInt("client_intelligence_push_show_sub_mode", 0);
                c448040Hap.LJIIJJI = jSONObject.optInt("max_number_of_allow_cache");
                c448040Hap.LJIIL = jSONObject.optBoolean("improve_push_arrival_rate");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allow_collect_feature_scene");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        ((ArrayList) c448040Hap.LJIILIIL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                    }
                }
                c448040Hap.LJIILJJIL = new C448210Hb6(jSONObject.optJSONObject("local_push"));
                return c448040Hap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.cli.intelligence.ClientIntelligenceSettingsConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return c448040Hap;
            }
        }
        C0HKN.LIZ(C448510Hba.class, this.LIZLLL).getClass();
        return new C448040Hap();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448290HbE LJIILL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("notification_show_monitor_settings")) {
            String string = this.LIZJ.getString("notification_show_monitor_settings");
            C0HKN.LIZ(C448500HbZ.class, this.LIZLLL).getClass();
            C448290HbE c448290HbE = new C448290HbE();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448290HbE.LIZ = jSONObject.optBoolean("enable_monitor_notification_show");
                c448290HbE.LIZLLL = jSONObject.optBoolean("allow_intercept_foreground_notification");
                c448290HbE.LIZIZ = jSONObject.optBoolean("report_valid_notification");
                c448290HbE.LIZJ = jSONObject.optBoolean("need_intercept_empty_notification");
                c448290HbE.LJ = jSONObject.optBoolean("need_intercept_group");
                c448290HbE.LJI = jSONObject.optBoolean("need_intercept_top");
                c448290HbE.LJII = jSONObject.optBoolean("need_intercept_stick");
                c448290HbE.LJIIIIZZ = jSONObject.optBoolean("need_intercept_cancel_error");
                c448290HbE.LJIIIZ = jSONObject.optBoolean("need_intercept_pending_intent_error");
                c448290HbE.LJIILJJIL = jSONObject.optLong("min_monitor_interval", 5000L);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("need_intercept_style_list");
                if (jSONArrayOptJSONArray != null) {
                    c448290HbE.LJIIJJI = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        ((ArrayList) c448290HbE.LJIIJJI).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("black_field_list");
                c448290HbE.LJIIL = new ArrayList();
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        ((ArrayList) c448290HbE.LJIIL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2));
                    }
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("white_group_list");
                c448290HbE.LJFF = new ArrayList();
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        ((ArrayList) c448290HbE.LJFF).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray3, i3));
                    }
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("group_tag_list");
                c448290HbE.LJIILL = new ArrayList();
                if (jSONArrayOptJSONArray4 != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                        ((ArrayList) c448290HbE.LJIILL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray4, i4));
                    }
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("group_name_list");
                c448290HbE.LJIILLIIL = new ArrayList();
                if (jSONArrayOptJSONArray5 != null) {
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                        ((ArrayList) c448290HbE.LJIILLIIL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray5, i5));
                    }
                }
                JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("intercept_stack");
                if (jSONArrayOptJSONArray6 != null) {
                    c448290HbE.LJIIJ = new ArrayList();
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                        JSONArray jSONArray = (JSONArray) jSONArrayOptJSONArray6.get(i6);
                        if (jSONArray != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                arrayList.add((String) jSONArray.get(i7));
                            }
                            ((ArrayList) c448290HbE.LJIIJ).add(arrayList);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("target_text_reg_list");
                c448290HbE.LJIILIIL = new ArrayList();
                if (jSONArrayOptJSONArray7 != null) {
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray7.length(); i8++) {
                        ((ArrayList) c448290HbE.LJIILIIL).add(new C0HB5(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray7, i8)));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.no.NotificationMonitorSettingsConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return c448290HbE;
        }
        C0HKN.LIZ(C448500HbZ.class, this.LIZLLL).getClass();
        return new C448290HbE();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448310HbG LJIJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("push_statistics_settings")) {
            String string = this.LIZJ.getString("push_statistics_settings");
            C0HKN.LIZ(C448770Hc0.class, this.LIZLLL).getClass();
            C448310HbG c448310HbG = new C448310HbG();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448310HbG.LIZ = jSONObject.optBoolean("enable_statistics");
                c448310HbG.LIZIZ = jSONObject.optLong("fg_loop_interval", 300L);
                c448310HbG.LIZJ = jSONObject.optLong("bg_loop_interval", 5L);
                c448310HbG.LJ = jSONObject.optLong("min_doze_duration_detect_interval_in_mill", -1L);
                c448310HbG.LJI = jSONObject.optLong("max_undoze_duration", 300L);
                c448310HbG.LJII = jSONObject.optLong("max_alive_duration", 300L);
                c448310HbG.LJFF = jSONObject.optLong("doze_duration_detect_validity", 604800L);
                c448310HbG.LJIIIIZZ = jSONObject.optLong("smp_min_doze_duration_detect_interval_in_mill", -1L);
                c448310HbG.LJIIJ = jSONObject.optLong("smp_max_undoze_duration", 300L);
                c448310HbG.LJIIJJI = jSONObject.optLong("smp_max_alive_duration", 300L);
                c448310HbG.LJIIIZ = jSONObject.optLong("smp_doze_duration_detect_validity", 604800L);
                int iOptInt = jSONObject.optInt("network_detect_mode");
                c448310HbG.LIZLLL = iOptInt;
                c448310HbG.LJIIL = jSONObject.optInt("smp_network_detect_mode", iOptInt);
                c448310HbG.LJIILIIL = jSONObject.optInt("max_sp_count", 15);
                c448310HbG.LJIILJJIL = jSONObject.optLong("api_request_timeout_in_mill", PageSessionHandleDelay.DEFAULT);
                c448310HbG.LJIILL = jSONObject.optLong("loop_gap_in_mill", 4000L);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("enable_statistics_process");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add((String) jSONArrayOptJSONArray.get(i));
                    }
                    c448310HbG.LJIILLIIL = arrayList;
                    return c448310HbG;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.sta1.StatisticsSettingsConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return c448310HbG;
        }
        C0HKN.LIZ(C448770Hc0.class, this.LIZLLL).getClass();
        return new C448310HbG();
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final C448330HbI LJLJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("association_start_settings")) {
            String string = this.LIZJ.getString("association_start_settings");
            C0HKN.LIZ(C448810Hc4.class, this.LIZLLL).getClass();
            C448330HbI c448330HbI = new C448330HbI();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448330HbI.LIZ = jSONObject.optBoolean("enable_association_hook");
                c448330HbI.LIZIZ = jSONObject.optBoolean("enable_association_start_monitor");
                c448330HbI.LIZLLL = jSONObject.optBoolean("enable_association_start_intercept");
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("monitor_component_black_list");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add((String) jSONArrayOptJSONArray.get(i));
                    }
                }
                c448330HbI.LIZJ = arrayList;
                ArrayList arrayList2 = new ArrayList();
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("intercept_component_white_list");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList2.add((String) jSONArrayOptJSONArray2.get(i2));
                    }
                }
                c448330HbI.LJI = arrayList2;
                ArrayList arrayList3 = new ArrayList();
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("intercept_component_black_list");
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        arrayList3.add((String) jSONArrayOptJSONArray3.get(i3));
                    }
                }
                c448330HbI.LJFF = arrayList3;
                ArrayList arrayList4 = new ArrayList();
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("isolation_intercept_component_black_list");
                if (jSONArrayOptJSONArray4 != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                        arrayList4.add((String) jSONArrayOptJSONArray4.get(i4));
                    }
                }
                c448330HbI.LJ = arrayList4;
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("isolation_redirect_component_map");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        if (!TextUtils.isEmpty(strOptString)) {
                            map.put(next, strOptString);
                        }
                    }
                }
                c448330HbI.LJII = map;
                return c448330HbI;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.assosiation.sta40.AssociationStartSettingsConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return c448330HbI;
            }
        }
        C0HKN.LIZ(C448810Hc4.class, this.LIZLLL).getClass();
        return new C448330HbI();
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0HbD] */
    public PushOnlineSettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.LIZLLL = new C0HKJ() { // from class: X.0HbD
            @Override // X.C0HKJ
            public final <T> T create(Class<T> cls) {
                if (cls == C448770Hc0.class) {
                    return (T) new Object() { // from class: X.0Hc0
                    };
                }
                if (cls == C448510Hba.class) {
                    return (T) new BaseJson() { // from class: X.0Hba
                    };
                }
                if (cls == C448620Hbl.class) {
                    return (T) new Object() { // from class: X.0Hbl
                    };
                }
                if (cls == C448810Hc4.class) {
                    return (T) new Object() { // from class: X.0Hc4
                    };
                }
                if (cls == C448600Hbj.class) {
                    return (T) new Object() { // from class: X.0Hbj
                    };
                }
                if (cls == C448500HbZ.class) {
                    return (T) new BaseJson() { // from class: X.0HbZ
                    };
                }
                if (cls == C448490HbY.class) {
                    return (T) new BaseJson() { // from class: X.0HbY
                    };
                }
                if (cls == C448630Hbm.class) {
                    return (T) new Object() { // from class: X.0Hbm
                    };
                }
                if (cls == C448640Hbn.class) {
                    return (T) new Object() { // from class: X.0Hbn
                    };
                }
                if (cls == C448670Hbq.class) {
                    return (T) new Object() { // from class: X.0Hbq
                    };
                }
                if (cls == C448740Hbx.class) {
                    return (T) new Object() { // from class: X.0Hbx
                    };
                }
                if (cls == C448720Hbv.class) {
                    return (T) new Object() { // from class: X.0Hbv
                    };
                }
                if (cls == C448710Hbu.class) {
                    return (T) new Object() { // from class: X.0Hbu
                    };
                }
                if (cls == C448760Hbz.class) {
                    return (T) new Object() { // from class: X.0Hbz
                    };
                }
                if (cls == C448610Hbk.class) {
                    return (T) new Object() { // from class: X.0Hbk
                    };
                }
                if (cls == C448680Hbr.class) {
                    return (T) new Object() { // from class: X.0Hbr
                    };
                }
                if (cls == C448750Hby.class) {
                    return (T) new Object() { // from class: X.0Hby
                    };
                }
                if (cls == C448650Hbo.class) {
                    return (T) new Object() { // from class: X.0Hbo
                    };
                }
                if (cls == C448700Hbt.class) {
                    return (T) new Object() { // from class: X.0Hbt
                    };
                }
                if (cls == C448660Hbp.class) {
                    return (T) new Object() { // from class: X.0Hbp
                    };
                }
                if (cls == C448780Hc1.class) {
                    return (T) new Object() { // from class: X.0Hc1
                    };
                }
                if (cls == C448690Hbs.class) {
                    return (T) new Object() { // from class: X.0Hbs
                    };
                }
                if (cls == C448730Hbw.class) {
                    return (T) new Object() { // from class: X.0Hbw
                    };
                }
                return null;
            }
        };
        this.LIZJ = c0hch;
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final void LJIILJJIL(boolean z) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("ttpush_shut_push_on_stop_service", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final void LJJJJI(int i) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("pull_api_strategy", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final void LJJJJZI(String str) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("pull_redbadge_strategy", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.PushOnlineSettings
    public final void LLII(boolean z) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("allow_settings_notify_enable", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("ttpush_allow_settings_notify_enable")) {
                editorEdit.putBoolean("allow_settings_notify_enable", C446860HXl.LIZIZ(jSONObject, "ttpush_allow_settings_notify_enable"));
            }
            if (jSONObject.has("ttpush_update_sender_interval")) {
                editorEdit.putLong("ttpush_update_sender_interval", jSONObject.optLong("ttpush_update_sender_interval"));
            }
            if (jSONObject.has("ttpush_update_token_interval")) {
                editorEdit.putLong("ttpush_update_token_interval", jSONObject.optLong("ttpush_update_token_interval"));
            }
            if (jSONObject.has("ttpush_enable_restrict_update_token")) {
                editorEdit.putBoolean("ttpush_enable_restrict_update_token", C446860HXl.LIZIZ(jSONObject, "ttpush_enable_restrict_update_token"));
            }
            if (jSONObject.has("ttpush_shut_push_on_stop_service")) {
                editorEdit.putBoolean("ttpush_shut_push_on_stop_service", C446860HXl.LIZIZ(jSONObject, "ttpush_shut_push_on_stop_service"));
            }
            if (jSONObject.has("ttpush_is_receiver_message_wakeup_screen")) {
                editorEdit.putBoolean("is_receiver_message_wakeup_screen", C446860HXl.LIZIZ(jSONObject, "ttpush_is_receiver_message_wakeup_screen"));
            }
            if (jSONObject.has("ttpush_receiver_message_wakeup_screen_time")) {
                editorEdit.putInt("receiver_message_wakeup_screen_time", jSONObject.optInt("ttpush_receiver_message_wakeup_screen_time"));
            }
            if (jSONObject.has("ttpush_upload_switch_interval")) {
                editorEdit.putLong("ttpush_upload_switch_interval", jSONObject.optLong("ttpush_upload_switch_interval"));
            }
            if (jSONObject.has("ttpush_forbid_alias")) {
                editorEdit.putInt("ttpush_forbid_alias", jSONObject.optInt("ttpush_forbid_alias"));
            }
            if (jSONObject.has("need_control_miui_flares_v2")) {
                editorEdit.putBoolean("need_control_miui_flares_v2", C446860HXl.LIZIZ(jSONObject, "need_control_miui_flares_v2"));
            }
            if (jSONObject.has("remove_auto_boot_v2")) {
                editorEdit.putBoolean("remove_auto_boot_v2", C446860HXl.LIZIZ(jSONObject, "remove_auto_boot_v2"));
            }
            if (jSONObject.has("remove_umeng_autoboot")) {
                editorEdit.putBoolean("remove_umeng_autoboot", C446860HXl.LIZIZ(jSONObject, "remove_umeng_autoboot"));
            }
            if (jSONObject.has("check_sign_v2")) {
                editorEdit.putInt("check_sign_v2", jSONObject.optInt("check_sign_v2"));
            }
            if (jSONObject.has("pass_though_new_activity")) {
                editorEdit.putBoolean("pass_though_new_activity", C446860HXl.LIZIZ(jSONObject, "pass_though_new_activity"));
            }
            if (jSONObject.has("frontier_update_setting_interval")) {
                editorEdit.putLong("frontier_update_setting_interval", jSONObject.optLong("frontier_update_setting_interval"));
            }
            if (jSONObject.has("wakeup_support_strategy")) {
                editorEdit.putInt("wakeup_support_strategy", jSONObject.optInt("wakeup_support_strategy"));
            }
            if (jSONObject.has("enable_pass_through_redbadge_show")) {
                editorEdit.putBoolean("enable_pass_through_redbadge_show", C446860HXl.LIZIZ(jSONObject, "enable_pass_through_redbadge_show"));
            }
            if (jSONObject.has("enable_redbadge_auto_dismiss")) {
                editorEdit.putBoolean("enable_redbadge_auto_dismiss", C446860HXl.LIZIZ(jSONObject, "enable_redbadge_auto_dismiss"));
            }
            if (jSONObject.has("upload_hw_device_info_interval")) {
                editorEdit.putLong("upload_hw_device_info_interval", jSONObject.optLong("upload_hw_device_info_interval"));
            }
            if (jSONObject.has("enable_hw_analytics")) {
                editorEdit.putBoolean("enable_hw_analytics", C446860HXl.LIZIZ(jSONObject, "enable_hw_analytics"));
            }
            if (jSONObject.has("enable_start_push_process")) {
                editorEdit.putBoolean("enable_start_push_process", C446860HXl.LIZIZ(jSONObject, "enable_start_push_process"));
            }
            if (jSONObject.has("pull_api_strategy")) {
                editorEdit.putInt("pull_api_strategy", jSONObject.optInt("pull_api_strategy"));
            }
            if (jSONObject.has("pull_redbadge_strategy")) {
                editorEdit.putString("pull_redbadge_strategy", jSONObject.optString("pull_redbadge_strategy"));
            }
            if (jSONObject.has("ttpush_request_settings_interval")) {
                editorEdit.putLong("ttpush_request_settings_interval", jSONObject.optLong("ttpush_request_settings_interval"));
            }
            if (jSONObject.has("enable_monitor_association_start")) {
                editorEdit.putBoolean("enable_monitor_association_start", C446860HXl.LIZIZ(jSONObject, "enable_monitor_association_start"));
            }
            if (jSONObject.has("enable_report_client_feature")) {
                editorEdit.putBoolean("enable_report_client_feature", C446860HXl.LIZIZ(jSONObject, "enable_report_client_feature"));
            }
            if (jSONObject.has("notification_small_icon_style")) {
                editorEdit.putInt("notification_small_icon_style", jSONObject.optInt("notification_small_icon_style"));
            }
            if (jSONObject.has("push_statistics_settings")) {
                editorEdit.putString("push_statistics_settings", jSONObject.optString("push_statistics_settings"));
            }
            if (jSONObject.has("client_intelligence_settings")) {
                editorEdit.putString("client_intelligence_settings", jSONObject.optString("client_intelligence_settings"));
            }
            if (jSONObject.has("un_duplicate_message_settings")) {
                editorEdit.putString("un_duplicate_message_settings", jSONObject.optString("un_duplicate_message_settings"));
            }
            if (jSONObject.has("association_start_settings")) {
                editorEdit.putString("association_start_settings", jSONObject.optString("association_start_settings"));
            }
            if (jSONObject.has("not_allow_alive_when_no_main_process_list")) {
                editorEdit.putString("not_allow_alive_when_no_main_process_list", jSONObject.optString("not_allow_alive_when_no_main_process_list"));
            }
            if (jSONObject.has("need_kill_all_if_main_process_died")) {
                editorEdit.putBoolean("need_kill_all_if_main_process_died", C446860HXl.LIZIZ(jSONObject, "need_kill_all_if_main_process_died"));
            }
            if (jSONObject.has("enable_process_stats")) {
                editorEdit.putBoolean("enable_process_stats", C446860HXl.LIZIZ(jSONObject, "enable_process_stats"));
            }
            if (jSONObject.has("delay_start_child_process_settings")) {
                editorEdit.putString("delay_start_child_process_settings", jSONObject.optString("delay_start_child_process_settings"));
            }
            if (jSONObject.has("enable_report_umeng_channel")) {
                editorEdit.putBoolean("enable_report_umeng_channel", C446860HXl.LIZIZ(jSONObject, "enable_report_umeng_channel"));
            }
            if (jSONObject.has("auto_start_push_delay_in_mill")) {
                editorEdit.putLong("auto_start_push_delay_in_mill", jSONObject.optLong("auto_start_push_delay_in_mill"));
            }
            if (jSONObject.has("ab_tag")) {
                editorEdit.putString("ab_tag", jSONObject.optString("ab_tag"));
            }
            if (jSONObject.has("enable_monitor_channel_create")) {
                editorEdit.putBoolean("enable_monitor_channel_create", C446860HXl.LIZIZ(jSONObject, "enable_monitor_channel_create"));
            }
            if (jSONObject.has("enable_cached_android_id")) {
                editorEdit.putBoolean("enable_cached_android_id", C446860HXl.LIZIZ(jSONObject, "enable_cached_android_id"));
            }
            if (jSONObject.has("notification_sound_mode")) {
                editorEdit.putInt("notification_sound_mode", jSONObject.optInt("notification_sound_mode"));
            }
            if (jSONObject.has("enable_default_configuration")) {
                editorEdit.putBoolean("enable_default_configuration", C446860HXl.LIZIZ(jSONObject, "enable_default_configuration"));
            }
            if (jSONObject.has("use_op_home_badge_v2")) {
                editorEdit.putBoolean("use_op_home_badge_v2", C446860HXl.LIZIZ(jSONObject, "use_op_home_badge_v2"));
            }
            if (jSONObject.has("allow_cache_msg_to_db")) {
                editorEdit.putBoolean("allow_cache_msg_to_db", C446860HXl.LIZIZ(jSONObject, "allow_cache_msg_to_db"));
            }
            if (jSONObject.has("allow_spread_out_message")) {
                editorEdit.putBoolean("allow_spread_out_message", C446860HXl.LIZIZ(jSONObject, "allow_spread_out_message"));
            }
            if (jSONObject.has("notification_show_monitor_settings")) {
                editorEdit.putString("notification_show_monitor_settings", jSONObject.optString("notification_show_monitor_settings"));
            }
            if (jSONObject.has("message_black_time_window")) {
                editorEdit.putString("message_black_time_window", jSONObject.optString("message_black_time_window"));
            }
            if (jSONObject.has("push_monitor_settings")) {
                editorEdit.putString("push_monitor_settings", jSONObject.optString("push_monitor_settings"));
            }
            if (jSONObject.has("use_hw_manifest_appid")) {
                editorEdit.putBoolean("use_hw_manifest_appid", C446860HXl.LIZIZ(jSONObject, "use_hw_manifest_appid"));
            }
            if (jSONObject.has("msg_call_back_settings")) {
                editorEdit.putString("msg_call_back_settings", jSONObject.optString("msg_call_back_settings"));
            }
            if (jSONObject.has("allow_force_send_token")) {
                editorEdit.putBoolean("allow_force_send_token", C446860HXl.LIZIZ(jSONObject, "allow_force_send_token"));
            }
            if (jSONObject.has("notification_settings")) {
                editorEdit.putString("notification_settings", jSONObject.optString("notification_settings"));
            }
            if (jSONObject.has("pull_config")) {
                editorEdit.putString("pull_config", jSONObject.optString("pull_config"));
            }
            if (jSONObject.has("permission_boot_settings")) {
                editorEdit.putString("permission_boot_settings", jSONObject.optString("permission_boot_settings"));
            }
            if (jSONObject.has("permission_boot_channel_clear_config")) {
                editorEdit.putString("permission_boot_channel_clear_config", jSONObject.optString("permission_boot_channel_clear_config"));
            }
            if (jSONObject.has("opt_sensitive_api_invoke")) {
                editorEdit.putBoolean("opt_sensitive_api_invoke", C446860HXl.LIZIZ(jSONObject, "opt_sensitive_api_invoke"));
            }
            if (jSONObject.has("allow_profile_id")) {
                editorEdit.putBoolean("allow_profile_id", C446860HXl.LIZIZ(jSONObject, "allow_profile_id"));
            }
            if (jSONObject.has("signal_report_settings")) {
                editorEdit.putString("signal_report_settings", jSONObject.optString("signal_report_settings"));
            }
            if (jSONObject.has("enable_backup_token_refresh")) {
                editorEdit.putBoolean("enable_backup_token_refresh", C446860HXl.LIZIZ(jSONObject, "enable_backup_token_refresh"));
            }
            if (jSONObject.has("depths_i18n_config")) {
                editorEdit.putString("depths_i18n_config", jSONObject.optString("depths_i18n_config"));
            }
            if (jSONObject.has("enable_gif_permission_page")) {
                editorEdit.putBoolean("enable_gif_permission_page", C446860HXl.LIZIZ(jSONObject, "enable_gif_permission_page"));
            }
            if (jSONObject.has("gif_sys_permission_page_settings")) {
                editorEdit.putString("gif_sys_permission_page_settings", jSONObject.optString("gif_sys_permission_page_settings"));
            }
            if (jSONObject.has("opt_push_click_session_id")) {
                editorEdit.putString("opt_push_click_session_id", jSONObject.optString("opt_push_click_session_id"));
            }
            if (jSONObject.has("clear_notification_config")) {
                editorEdit.putString("clear_notification_config", jSONObject.optString("clear_notification_config"));
            }
            if (jSONObject.has("custom_sys_dialog_config")) {
                editorEdit.putString("custom_sys_dialog_config", jSONObject.optString("custom_sys_dialog_config"));
            }
            if (jSONObject.has("notification_params_config")) {
                editorEdit.putString("notification_params_config", jSONObject.optString("notification_params_config"));
            }
            if (jSONObject.has("token_retry_config")) {
                editorEdit.putString("token_retry_config", jSONObject.optString("token_retry_config"));
            }
            if (jSONObject.has("kill_smp_after_vv_push")) {
                editorEdit.putBoolean("kill_smp_after_vv_push", C446860HXl.LIZIZ(jSONObject, "kill_smp_after_vv_push"));
            }
            if (jSONObject.has("google_custom_sys_dialog_config")) {
                editorEdit.putString("google_custom_sys_dialog_config", jSONObject.optString("google_custom_sys_dialog_config"));
            }
            if (jSONObject.has("enable_honor_business_notification_dialog")) {
                editorEdit.putBoolean("enable_honor_business_notification_dialog", C446860HXl.LIZIZ(jSONObject, "enable_honor_business_notification_dialog"));
            }
            if (jSONObject.has("permission_event_settings_model")) {
                editorEdit.putString("permission_event_settings_model", jSONObject.optString("permission_event_settings_model"));
            }
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
