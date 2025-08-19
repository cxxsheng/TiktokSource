package com.bytedance.lynx.webview.internal;

import X.C21699719pQ;
import X.C21701619pj;
import X.C21702719pu;
import X.C21703419q1;
import X.C21704019q7;
import X.C21704119q8;
import X.C439990H7a;
import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class HotReloadManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static CookieManager LIZLLL;
    public static boolean LJ;

    public static boolean hasExecuteHotReload() {
        return LIZJ.get();
    }

    public static void setTTWebDebuggingEnabled(boolean z) {
        LJ = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.HotReloadManager.LIZ(android.content.Context):void");
    }

    public static void LIZJ(Context context, JSONObject jSONObject) throws JSONException {
        int i;
        if (!C439990H7a.LIZIZ(context)) {
            i = -1;
        } else if (!TTWebSdk.isSettingSupportHotReload()) {
            i = -2;
        } else if (LibraryLoader.LJIILL.LJIIIZ()) {
            i = -3;
        } else if (!LIZ.compareAndSet(false, true)) {
            i = -4;
        } else {
            i = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HotReload] Notify OnConfigLoad. status:");
        sb.append(i);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        if (i == 1) {
            KevaSpAopHook.getSharedPreferences(context, "TTWebViewHotReloadSettingPrefs", 0).edit().putString("json_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit();
            SharedPreferences sharedPreferences = C21701619pj.LJ().LIZ;
            if (sharedPreferences == null) {
                C21704119q8.LIZIZ("commitJsonStringsToSharedPreferences: SharedPreferences is not initialized.");
            } else {
                sharedPreferences.edit().commit();
            }
            C21703419q1.LIZ("on_config_loaded");
            EventStatistics.LJ(EventType.APP_FIRST_INSTALL, null);
        }
    }

    public static void LIZIZ(Context context, boolean z) {
        int i;
        if (!LIZ.get() && !Setting.LIZLLL().LIZJ("sdk_enable_hot_reload_main_proc", false)) {
            i = -1;
        } else if (LIZIZ.get()) {
            i = -2;
        } else {
            String strLJII = Setting.LIZLLL().LJII("sdk_upto_so_md5");
            if (!new File(C21702719pu.LIZJ(strLJII)).exists()) {
                i = -3;
            } else {
                JSONObject jSONObjectLIZIZ = C21699719pQ.LIZIZ(C21702719pu.LJ(strLJII));
                if (jSONObjectLIZIZ == null) {
                    i = -4;
                } else if (!jSONObjectLIZIZ.optBoolean("so_enable_hotreload", false)) {
                    i = -5;
                } else {
                    i = 1;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HotReload] Notify Decompress Success. status:");
        sb.append(i);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        if (i == 1) {
            if (Setting.LIZLLL().LIZJ("sdk_enable_hot_reload_main_proc", false)) {
                LIZ(context);
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "TTWebViewHotReloadSdkPrefs", 0);
            SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
            String strLIZJ = sdkSharedPrefs.LIZJ();
            String string = sdkSharedPrefs.LIZIZ.getString("supportHostAbi", "32");
            String strLJI = sdkSharedPrefs.LJI("uptoSoVersioncode", "0620010001");
            int i2 = sdkSharedPrefs.LIZIZ.getInt("useStatus", EventType.DISABLED_BY_SWITCH.getEventCode());
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("decompressSuccessfulMd5", strLIZJ);
            editorEdit.putString("supportHostAbi", string);
            editorEdit.putString("uptoSoVersioncode", strLJI);
            editorEdit.putInt("useStatus", i2);
            editorEdit.commit();
            LIZIZ.set(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[HotReload] Notify DecompressSuccess. Md5 = ");
            sb2.append(strLIZJ);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
            if (z) {
                C21703419q1.LIZ("decompress_successed");
            }
        }
    }
}
