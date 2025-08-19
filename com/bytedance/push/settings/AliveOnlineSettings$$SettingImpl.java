package com.bytedance.push.settings;

import X.C0HCH;
import X.C446860HXl;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AliveOnlineSettings$$SettingImpl implements AliveOnlineSettings {
    public final C0HCH LIZJ;

    @Override // com.bytedance.push.settings.AliveOnlineSettings
    public final void LJJJJIZL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("allow_push_daemon_monitor", false);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.AliveOnlineSettings
    public final void LJLLLLLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("allow_push_job_service", false);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.AliveOnlineSettings
    public final void LLIIIJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("is_close_alarm_wakeup", true);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.AliveOnlineSettings
    public final void LLIIJLIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("is_notify_service_stick", false);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    public AliveOnlineSettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.LIZJ = c0hch;
    }

    @Override // com.bytedance.push.settings.AliveOnlineSettings
    public final void LJJJIL(String str) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("uninstall_question_url", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("ttpush_allow_off_alive")) {
                editorEdit.putBoolean("allow_off_alive", C446860HXl.LIZIZ(jSONObject, "ttpush_allow_off_alive"));
            }
            if (jSONObject.has("ttpush_uninstall_question_url")) {
                editorEdit.putString("uninstall_question_url", jSONObject.optString("ttpush_uninstall_question_url"));
            }
            if (jSONObject.has("ttpush_allow_push_job_service")) {
                editorEdit.putBoolean("allow_push_job_service", C446860HXl.LIZIZ(jSONObject, "ttpush_allow_push_job_service"));
            }
            if (jSONObject.has("ttpush_allow_push_daemon_monitor")) {
                editorEdit.putBoolean("allow_push_daemon_monitor", C446860HXl.LIZIZ(jSONObject, "ttpush_allow_push_daemon_monitor"));
            }
            if (jSONObject.has("ttpush_allow_close_boot_receiver")) {
                editorEdit.putBoolean("allow_close_boot_receiver", C446860HXl.LIZIZ(jSONObject, "ttpush_allow_close_boot_receiver"));
            }
            if (jSONObject.has("ttpush_is_close_alarm_wakeup")) {
                editorEdit.putBoolean("is_close_alarm_wakeup", C446860HXl.LIZIZ(jSONObject, "ttpush_is_close_alarm_wakeup"));
            }
            if (jSONObject.has("ttpush_use_start_foreground_notification")) {
                editorEdit.putBoolean("is_use_start_foreground_notification", C446860HXl.LIZIZ(jSONObject, "ttpush_use_start_foreground_notification"));
            }
            if (jSONObject.has("ttpush_job_schedule_wake_up_interval_second")) {
                editorEdit.putInt("job_schedule_wake_up_interval_second", jSONObject.optInt("ttpush_job_schedule_wake_up_interval_second"));
            }
            if (jSONObject.has("ttpush_is_use_c_native_process_keep_alive")) {
                editorEdit.putBoolean("is_use_c_native_process_keep_alive", C446860HXl.LIZIZ(jSONObject, "ttpush_is_use_c_native_process_keep_alive"));
            }
            if (jSONObject.has("ttpush_is_notify_service_stick")) {
                editorEdit.putBoolean("is_notify_service_stick", C446860HXl.LIZIZ(jSONObject, "ttpush_is_notify_service_stick"));
            }
            if (jSONObject.has("ttpush_key_is_miui_close_daemon")) {
                editorEdit.putBoolean("key_is_miui_close_daemon", C446860HXl.LIZIZ(jSONObject, "ttpush_key_is_miui_close_daemon"));
            }
            if (jSONObject.has("ttpush_alv_white_list")) {
                editorEdit.putString("ttpush_alv_white_list", jSONObject.optString("ttpush_alv_white_list"));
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
