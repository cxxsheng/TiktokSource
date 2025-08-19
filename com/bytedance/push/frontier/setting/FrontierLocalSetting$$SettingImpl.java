package com.bytedance.push.frontier.setting;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C449460Hd7;
import X.C449490HdA;
import X.C449530HdE;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FrontierLocalSetting$$SettingImpl implements FrontierLocalSetting {
    public final C0HCH LIZ;
    public final C449490HdA LIZIZ = new C0HKJ() { // from class: X.0HdA
        @Override // X.C0HKJ
        public final <T> T create(Class<T> cls) {
            if (cls == C449530HdE.class) {
                return (T) new Object() { // from class: X.0HdE
                };
            }
            return null;
        }
    };

    @Override // com.bytedance.push.frontier.setting.FrontierLocalSetting
    public final long LL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_setting_time_mil")) {
            return this.LIZ.getLong("last_request_setting_time_mil");
        }
        return 0L;
    }

    @Override // com.bytedance.push.frontier.setting.FrontierLocalSetting
    public final C449460Hd7 LLIZLLLIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("frontier_setting")) {
            String string = this.LIZ.getString("frontier_setting");
            C0HKN.LIZ(C449530HdE.class, this.LIZIZ).getClass();
            C449460Hd7 c449460Hd7 = new C449460Hd7();
            try {
                c449460Hd7 = C449460Hd7.LIZIZ(new JSONObject(string));
                return c449460Hd7;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.fro.set.FrontierSettingConverter", "t", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c449460Hd7;
            }
        }
        C0HKN.LIZ(C449530HdE.class, this.LIZIZ).getClass();
        return new C449460Hd7();
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.bytedance.push.frontier.setting.FrontierLocalSetting
    public final void LLLLZ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_request_setting_time_mil", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.frontier.setting.FrontierLocalSetting
    public final void LJJIIJ(C449460Hd7 c449460Hd7) throws JSONException {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C449530HdE.class, this.LIZIZ).getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("aid", c449460Hd7.LIZ);
                jSONObject.put("pid", c449460Hd7.LIZIZ);
                jSONObject.put("app_key", c449460Hd7.LIZJ);
                JSONArray jSONArray = new JSONArray();
                List<String> list = c449460Hd7.LIZLLL;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                }
                jSONObject.put("urls", jSONArray);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.fro.set.FrontierSetting", "tj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            editorEdit.putString("frontier_setting", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            editorEdit.apply();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HdA] */
    public FrontierLocalSetting$$SettingImpl(Context context, C0HCH c0hch) {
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
