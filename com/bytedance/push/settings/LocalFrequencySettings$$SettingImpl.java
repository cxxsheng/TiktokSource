package com.bytedance.push.settings;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C447830HaU;
import X.C447850HaW;
import X.C447880HaZ;
import X.C448790Hc2;
import X.C448800Hc3;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LocalFrequencySettings$$SettingImpl implements LocalFrequencySettings {
    public final C0HCH LIZ;
    public final C447850HaW LIZIZ = new C0HKJ() { // from class: X.0HaW
        @Override // X.C0HKJ
        public final <T> T create(Class<T> cls) {
            if (cls == C448800Hc3.class) {
                return (T) new Object() { // from class: X.0Hc3
                };
            }
            if (cls == C448790Hc2.class) {
                return (T) new Object() { // from class: X.0Hc2
                };
            }
            return null;
        }
    };

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final long LJFF() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_settings_time_mil")) {
            return this.LIZ.getLong("last_request_settings_time_mil");
        }
        return 0L;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJIIJJI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_vc")) {
            return this.LIZ.getString("last_update_sender_vc");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final long LJJI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_upload_switch_ts")) {
            return this.LIZ.getLong("last_upload_switch_ts");
        }
        return 0L;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final int LJJIJL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("inner_switcher_stat")) {
            return this.LIZ.getInt("inner_switcher_stat");
        }
        return -1;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJJIJLIJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_did")) {
            return this.LIZ.getString("last_update_sender_did");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final boolean LJJLIIIIJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_send_switcher_stat")) {
            return this.LIZ.getBoolean("last_send_switcher_stat");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJJLIIIJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_settings_channel")) {
            return this.LIZ.getString("last_request_settings_channel");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_alias")) {
            return this.LIZ.getString("last_update_sender_alias");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJLIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("notify_channel_stat")) {
            return this.LIZ.getString("notify_channel_stat");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LJLLJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_channel")) {
            return this.LIZ.getString("last_update_sender_channel");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LLJIJIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_supported")) {
            return this.LIZ.getString("last_update_sender_supported");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LLJJIJIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_settings_gray_vc")) {
            return this.LIZ.getString("last_request_settings_gray_vc");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final int LLJL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("sys_switcher_stat")) {
            return this.LIZ.getInt("sys_switcher_stat");
        }
        return -2;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LLLILZLLLI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_request_settings_vc")) {
            return this.LIZ.getString("last_request_settings_vc");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final long LLLLLJLJLL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_time_mil")) {
            return this.LIZ.getLong("last_update_sender_time_mil");
        }
        return 0L;
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final String LLLLLLLZIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("last_update_sender_gray_vc")) {
            return this.LIZ.getString("last_update_sender_gray_vc");
        }
        return "";
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final List<C447880HaZ> LLIIII() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("revoke_rid_list")) {
            String string = this.LIZ.getString("revoke_rid_list");
            C0HKN.LIZ(C448790Hc2.class, this.LIZIZ).getClass();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        C447880HaZ c447880HaZ = new C447880HaZ();
                        c447880HaZ.LIZJ = jSONObjectOptJSONObject.optLong("ts");
                        c447880HaZ.LIZ = jSONObjectOptJSONObject.optLong("rid");
                        c447880HaZ.LIZIZ = jSONObjectOptJSONObject.optLong("revoke_id");
                        c447880HaZ.LIZLLL = jSONObjectOptJSONObject.optInt("sender");
                        arrayList.add(c447880HaZ);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.set1.LocalRevokeCacheConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return arrayList;
        }
        C0HKN.LIZ(C448790Hc2.class, this.LIZIZ).getClass();
        return new ArrayList();
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final List<C447830HaU> LLLLLLJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("token_cache")) {
            String string = this.LIZ.getString("token_cache");
            C0HKN.LIZ(C448800Hc3.class, this.LIZIZ).getClass();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    C447830HaU c447830HaU = null;
                    if (jSONObjectOptJSONObject != null) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("type");
                        String strOptString = jSONObjectOptJSONObject.optString("token");
                        String strOptString2 = jSONObjectOptJSONObject.optString("did");
                        String strOptString3 = jSONObjectOptJSONObject.optString("vc");
                        long jOptLong = jSONObjectOptJSONObject.optLong("t");
                        String strOptString4 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_ALIAS, null);
                        if (iOptInt > 0) {
                            c447830HaU = new C447830HaU(iOptInt, strOptString, strOptString2, strOptString3, jOptLong, strOptString4);
                        }
                    }
                    if (c447830HaU != null) {
                        arrayList.add(c447830HaU);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.set1.TokenCacheConverter", "t", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return arrayList;
        }
        C0HKN.LIZ(C448800Hc3.class, this.LIZIZ).getClass();
        return new ArrayList();
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_request_settings_time_mil", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJIILIIL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_upload_switch_ts", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJJ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_request_settings_vc", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJJIJIIJIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_request_settings_gray_vc", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJJJJ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_supported", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJJJJI(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_alias", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJJZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_channel", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJLLL(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("sys_switcher_stat", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJLZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_gray_vc", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LJZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_vc", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLII(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_update_sender_time_mil", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLIIIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_request_settings_channel", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLILII(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("inner_switcher_stat", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLILIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("notify_channel_stat", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLJLLL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_update_sender_did", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLLLIL(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("last_send_switcher_stat", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLLJ(List<C447880HaZ> list) throws JSONException {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C448790Hc2.class, this.LIZIZ).getClass();
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C447880HaZ c447880HaZ = (C447880HaZ) it.next();
                if (c447880HaZ != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ts", c447880HaZ.LIZJ);
                        jSONObject.put("rid", c447880HaZ.LIZ);
                        jSONObject.put("revoke_id", c447880HaZ.LIZIZ);
                        jSONObject.put("sender", c447880HaZ.LIZLLL);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.mo.LocalRevokeCache", "tj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    jSONArray.put(jSONObject);
                }
            }
            editorEdit.putString("revoke_rid_list", jSONArray.toString());
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.LocalFrequencySettings
    public final void LLLJL(List<C447830HaU> list) throws JSONException {
        JSONObject jSONObject;
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C448800Hc3.class, this.LIZIZ).getClass();
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C447830HaU c447830HaU = (C447830HaU) it.next();
                if (c447830HaU != null) {
                    if (c447830HaU.LJ <= 0) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", c447830HaU.LJ);
                            jSONObject.put("token", c447830HaU.LIZLLL);
                            jSONObject.put("did", c447830HaU.LIZIZ);
                            jSONObject.put("vc", c447830HaU.LIZJ);
                            jSONObject.put("t", c447830HaU.LIZ);
                            if (!TextUtils.isEmpty(c447830HaU.LJFF)) {
                                jSONObject.put(MiPushMessage.KEY_ALIAS, c447830HaU.LJFF);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pus.mo.TokenCache", "tj", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    jSONArray.put(jSONObject);
                }
            }
            editorEdit.putString("token_cache", jSONArray.toString());
            editorEdit.apply();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HaW] */
    public LocalFrequencySettings$$SettingImpl(Context context, C0HCH c0hch) {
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
