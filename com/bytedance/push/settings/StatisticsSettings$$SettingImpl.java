package com.bytedance.push.settings;

import X.C0HCH;
import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StatisticsSettings$$SettingImpl implements StatisticsSettings {
    public final C0HCH LIZJ;

    @Override // com.bytedance.push.settings.StatisticsSettings
    public final long LJJIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("stats_back_interval")) {
            return this.LIZJ.getLong("stats_back_interval");
        }
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.bytedance.push.settings.StatisticsSettings
    public final long LJLJJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("stats_fore_interval")) {
            return this.LIZJ.getLong("stats_fore_interval");
        }
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    public StatisticsSettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.LIZJ = c0hch;
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("stats_fore_interval")) {
                editorEdit.putLong("stats_fore_interval", jSONObject.optLong("stats_fore_interval"));
            }
            if (jSONObject.has("stats_back_interval")) {
                editorEdit.putLong("stats_back_interval", jSONObject.optLong("stats_back_interval"));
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
