package com.bytedance.push.instr.ka;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C448160Hb1;
import X.C448190Hb4;
import X.C448590Hbi;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IKASettings$$SettingImpl implements IKASettings {
    public final C0HCH LIZJ;
    public final C448190Hb4 LIZLLL;

    @Override // com.bytedance.push.instr.ka.IKASettings
    public final C448160Hb1 LJJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("ttpush_ka_setting")) {
            String string = this.LIZJ.getString("ttpush_ka_setting");
            C0HKN.LIZ(C448590Hbi.class, this.LIZLLL).getClass();
            C448160Hb1 c448160Hb1 = new C448160Hb1();
            try {
                JSONObject jSONObject = new JSONObject(string);
                c448160Hb1.LIZIZ = jSONObject.optBoolean("enable", c448160Hb1.LIZIZ);
                c448160Hb1.LIZJ = jSONObject.optBoolean("double_check", c448160Hb1.LIZJ);
                c448160Hb1.LIZLLL = jSONObject.optLong("active_interval", c448160Hb1.LIZLLL);
                c448160Hb1.LJ = jSONObject.optLong("bg_protect_interval", c448160Hb1.LJ);
                c448160Hb1.LJFF = jSONObject.optString("daemon_name", c448160Hb1.LJFF);
                c448160Hb1.LIZ = jSONObject.optBoolean("e_d_m", c448160Hb1.LIZ);
                c448160Hb1.LJI = jSONObject.optBoolean("enable_start_instr", c448160Hb1.LJI);
                c448160Hb1.LJII = jSONObject.optBoolean("enable_start_timer", c448160Hb1.LJII);
                c448160Hb1.LJIIIIZZ = jSONObject.optLong("timer_timestamp", c448160Hb1.LJIIIIZZ);
                c448160Hb1.LJIIIZ = jSONObject.optBoolean("enable_un_doze", c448160Hb1.LJIIIZ);
                c448160Hb1.LJIIJJI = jSONObject.optLong("update_widget_interval_in_mill", c448160Hb1.LJIIJJI);
                c448160Hb1.LJIIL = jSONObject.optBoolean("enable_monitor_multi_task", c448160Hb1.LJIIL);
                c448160Hb1.LJIILJJIL = jSONObject.optBoolean("only_work_in_background", c448160Hb1.LJIILJJIL);
                c448160Hb1.LJIIJ = jSONObject.optBoolean("use_native_mode", c448160Hb1.LJIIJ);
                c448160Hb1.LJIILIIL = jSONObject.optInt("transact_flags", 1);
                return c448160Hb1;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.instr.ka.KASettingsConverter", "t", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c448160Hb1;
            }
        }
        C0HKN.LIZ(C448590Hbi.class, this.LIZLLL).getClass();
        return new C448160Hb1();
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Hb4] */
    public IKASettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.LIZLLL = new C0HKJ() { // from class: X.0Hb4
            @Override // X.C0HKJ
            public final <T> T create(Class<T> cls) {
                if (cls == C448590Hbi.class) {
                    return (T) new Object() { // from class: X.0Hbi
                    };
                }
                return null;
            }
        };
        this.LIZJ = c0hch;
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("ttpush_ka_setting")) {
                editorEdit.putString("ttpush_ka_setting", jSONObject.optString("ttpush_ka_setting"));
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
