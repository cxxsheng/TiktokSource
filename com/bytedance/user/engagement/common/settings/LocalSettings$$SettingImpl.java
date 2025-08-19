package com.bytedance.user.engagement.common.settings;

import X.C0HCH;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.push.settings.IDataChangedListener;

/* loaded from: classes3.dex */
public class LocalSettings$$SettingImpl implements LocalSettings {
    public final C0HCH LIZ;

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LJFF() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_settings_timestamp")) {
            return this.LIZ.getLong("last_request_settings_timestamp");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LJJIJIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_hw_search_request_timestamp")) {
            return this.LIZ.getLong("last_hw_search_request_timestamp");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LJJJIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_sys_suggestion_background_request_timestamp")) {
            return this.LIZ.getLong("last_sys_suggestion_background_request_timestamp");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String LJJJLZIJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("hw_search_last_batch_donation_result")) {
            return this.LIZ.getString("hw_search_last_batch_donation_result");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LJJL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_sys_suggestion_foreground_request_timestamp")) {
            return this.LIZ.getLong("last_sys_suggestion_foreground_request_timestamp");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String LJLIIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_device_token_list")) {
            return this.LIZ.getString("last_device_token_list");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final int LLIIIZ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("hw_search_request_interval")) {
            return this.LIZ.getInt("hw_search_request_interval");
        }
        return -1;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final int LLJI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("sys_suggestion_request_interval")) {
            return this.LIZ.getInt("sys_suggestion_request_interval");
        }
        return 0;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LLJLLIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_widget_status_report_time")) {
            return this.LIZ.getLong("last_widget_status_report_time");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final int LLLIIIIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("icon_size_w")) {
            return this.LIZ.getInt("icon_size_w");
        }
        return 0;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String LLLIIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("latest_sec_uid")) {
            return this.LIZ.getString("latest_sec_uid");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long LLLL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_token_timestamp")) {
            return this.LIZ.getLong("last_update_token_timestamp");
        }
        return 0L;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String LLLLLILLIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_settings_sdk_version")) {
            return this.LIZ.getString("last_settings_sdk_version");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LLLLLJIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_settings_sdk_version", "0.3.4-alpha.39");
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final int LLLLLZ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("icon_size_h")) {
            return this.LIZ.getInt("icon_size_h");
        }
        return 0;
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String getAppInfo() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("app_info")) {
            return this.LIZ.getString("app_info");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final String getDeviceInfo() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("device_info")) {
            return this.LIZ.getString("device_info");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final long getSettingsTime() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("settings_time")) {
            return this.LIZ.getLong("settings_time");
        }
        return 0L;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_request_settings_timestamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJI(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("sys_suggestion_request_interval", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJIIL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_widget_status_report_time", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJJJIZL(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("icon_size_h", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJJLIIL(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("icon_size_w", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJLI(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("device_info", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJLIIIJJI(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_hw_search_request_timestamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJLIIIJJIZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("latest_sec_uid", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJLIIJ(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("hw_search_request_interval", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJJLJ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_update_token_timestamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJLJLLL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_sys_suggestion_background_request_timestamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LJLL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("settings_time", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LLJILLL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("hw_search_last_batch_donation_result", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LLLJIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("app_info", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LLLLLL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_sys_suggestion_foreground_request_timestamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.user.engagement.common.settings.LocalSettings
    public final void LLLLZIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_device_token_list", str);
            editorEdit.apply();
        }
    }

    public LocalSettings$$SettingImpl(Context context, C0HCH c0hch) {
        this.LIZ = c0hch;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
