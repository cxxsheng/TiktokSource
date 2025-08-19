package com.bytedance.lynx.webview.internal;

import X.C21696419ot;
import X.C21704019q7;
import X.C21704119q8;
import X.C439990H7a;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.lynx.webview.bean.LoadInfo;
import com.bytedance.lynx.webview.bean.PrepareInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes41.dex */
public class SdkSharedPrefs {
    public final String LIZ;
    public final SharedPreferences LIZIZ;
    public LoadInfo LIZJ;
    public LoadInfo LIZLLL;

    public final String LIZJ() {
        return LJI("decompressSuccessfulMd5", "");
    }

    public final int LIZLLL() {
        return this.LIZIZ.getInt("download_seg_num", 10);
    }

    public final long LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("firstCrashTime");
        return this.LIZIZ.getLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public boolean getEnableStatus() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("enabled");
        return this.LIZIZ.getBoolean(StringBuilderCache.release(sb), true);
    }

    public final synchronized LoadInfo LJFF() {
        if (this.LIZJ == null) {
            this.LIZJ = new LoadInfo(LJI("uptoSoVersioncode", "0620010001"), LJI("decompressSuccessfulMd5", ""), this.LIZIZ.getString("supportHostAbi", "Any"));
        }
        return this.LIZJ;
    }

    public final void LJIJ() {
        TTWebContext.getInstance().getClass();
        boolean zLIZJ = false;
        if (Setting.LIZLLL() != null) {
            zLIZJ = Setting.LIZLLL().LIZJ("sdk_enable_save_download_eventlist", false);
        }
        if (zLIZJ) {
            this.LIZIZ.edit().putString("download_eventlist", "").apply();
        } else {
            C21704119q8.LIZLLL("Download event list is disabled to save to sp.");
            this.LIZIZ.edit().putString("download_eventlist", "").apply();
        }
    }

    public final void LJIIJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("crashNumber");
        this.LIZIZ.edit().putInt(StringBuilderCache.release(sb), i).apply();
    }

    public final void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("crashUptoLimit");
        this.LIZIZ.edit().putBoolean(StringBuilderCache.release(sb), z).apply();
    }

    public final void LJIILIIL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("firstCrashTime");
        this.LIZIZ.edit().putLong(StringBuilderCache.release(sb), j).apply();
    }

    public final void LJIILLIIL(EventType eventType) {
        this.LIZIZ.edit().putInt("useStatus", eventType.getEventCode()).apply();
        if (C21696419ot.LIZ[eventType.ordinal()] != 1) {
            EventStatistics.LJ(eventType, null);
        }
    }

    public SdkSharedPrefs(Context context) {
        String str;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "WebViewBytedancePrefs", 0);
        this.LIZIZ = sharedPreferences;
        StringBuilder sb = StringBuilderCache.get();
        if (C439990H7a.LIZIZ(context)) {
            str = "main_proc";
        } else {
            str = C439990H7a.LIZ(context).split(Constants.COLON_SEPARATOR, 2)[1];
        }
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZJ = new LoadInfo(LJI("uptoSoVersioncode", "0620010001"), LJI("decompressSuccessfulMd5", ""), sharedPreferences.getString("supportHostAbi", "Any"));
    }

    public final boolean LIZ(String str) {
        boolean z;
        String string = this.LIZIZ.getString("isAppFirstInstall", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appFirstiInstall: ");
        sb.append(string);
        sb.append(", ");
        sb.append(str);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (!string.equals(str)) {
            this.LIZIZ.edit().putString("isAppFirstInstall", str).apply();
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IsAppFirstInstall ：");
        sb2.append(z);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
        return z;
    }

    public final synchronized LoadInfo LJII(boolean z) {
        if (this.LIZLLL == null) {
            LoadInfo loadInfoLJFF = LJFF();
            String str = loadInfoLJFF.a;
            String strLJI = LJI("usedUptoSoVersioncode", "0620010001");
            if (!z && !strLJI.equals(str) && !strLJI.equals("0620010001")) {
                this.LIZLLL = new LoadInfo(strLJI, LJI("usedDecompressSuccessfulMd5", ""), this.LIZIZ.getString("usedSupportHostAbi", "Any"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Load] main process is using ");
                sb.append(strLJI);
                sb.append(" while this process wants to use ");
                sb.append(str);
                C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            } else {
                this.LIZLLL = loadInfoLJFF;
            }
            this.LIZLLL.c = LoadInfo.Type.USING;
        }
        return this.LIZLLL;
    }

    public final synchronized void LJIILJJIL(PrepareInfo prepareInfo) {
        boolean z;
        LoadInfo loadInfo = this.LIZJ;
        loadInfo.b = prepareInfo.b;
        loadInfo.a = prepareInfo.a;
        loadInfo.d = prepareInfo.d;
        SharedPreferences.Editor editorEdit = this.LIZIZ.edit();
        if (prepareInfo.g == PrepareInfo.Source.BUILTIN) {
            z = true;
        } else {
            z = false;
        }
        editorEdit.putBoolean("isBuiltin", z).apply();
        LJIJJLI("decompressSuccessfulMd5", prepareInfo.b);
        LJIJJLI("uptoSoVersioncode", prepareInfo.a);
        LJIJJLI("supportHostAbi", prepareInfo.d);
    }

    public final void LJIJJ(String str) {
        TTWebContext.getInstance().getClass();
        boolean zLIZJ = false;
        if (Setting.LIZLLL() != null) {
            zLIZJ = Setting.LIZLLL().LIZJ("sdk_enable_save_load_eventlist", false);
        }
        if (zLIZJ) {
            this.LIZIZ.edit().putString("load_eventlist", str).apply();
        } else {
            C21704119q8.LIZLLL("Load event list is disabled to save to sp.");
            this.LIZIZ.edit().putString("load_eventlist", "").apply();
        }
    }

    public final String LJI(String str, String str2) {
        return this.LIZIZ.getString(str, str2);
    }

    public final void LJIJJLI(String str, String str2) {
        this.LIZIZ.edit().putString(str, str2).apply();
    }

    public final boolean LJIIIIZZ(int i, String str) {
        SharedPreferences sharedPreferences = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_downloadSeg");
        sb.append("_");
        sb.append(i);
        return sharedPreferences.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final void LJIL(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.LIZIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("so_update_status");
        sb.append(str);
        editorEdit.putBoolean(StringBuilderCache.release(sb), z).apply();
    }

    public final void LIZIZ(int i, String str) {
        HashSet hashSet = new HashSet(this.LIZIZ.getStringSet("downloadUrls", new HashSet()));
        SharedPreferences.Editor editorEdit = this.LIZIZ.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            HashSet hashSet2 = new HashSet(this.LIZIZ.getStringSet("downloadUrls", new HashSet()));
            if (hashSet2.remove(str2)) {
                editorEdit = editorEdit.putStringSet("downloadUrls", hashSet2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("_downloadSize");
            SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb));
            for (int i2 = 0; i2 < i; i2++) {
                editorRemove = LJIIIZ(editorRemove, str2, i2);
            }
            editorEdit = LJIIIZ(editorRemove, str2, 9999);
        }
        hashSet.add(str);
        editorEdit.putStringSet("downloadUrls", hashSet).apply();
    }

    public final void LJIIL(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("switch_disable_reason");
        String strRelease = StringBuilderCache.release(sb);
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveEnableStatus stack ");
            sb2.append(str);
            sb2.append(Log.getStackTraceString(new Throwable("Switch disable")));
            C21704019q7.LIZIZ(StringBuilderCache.release(sb2));
            if (str != null) {
                this.LIZIZ.edit().putString(strRelease, str).apply();
            }
        } else {
            this.LIZIZ.edit().putString(strRelease, "Switch has been turn on").apply();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZ);
        sb3.append("enabled");
        this.LIZIZ.edit().putBoolean(StringBuilderCache.release(sb3), z).apply();
    }

    public static SharedPreferences.Editor LJIIIZ(SharedPreferences.Editor editor, String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_downloadSeg");
        sb.append("_");
        sb.append(i);
        return editor.remove(StringBuilderCache.release(sb));
    }

    public final synchronized void LJIILL(String str, String str2, String str3) {
        LoadInfo loadInfo = this.LIZJ;
        loadInfo.b = str2;
        loadInfo.a = str;
        loadInfo.d = str3;
        LJIJJLI("decompressSuccessfulMd5", str2);
        LJIJJLI("uptoSoVersioncode", str);
        LJIJJLI("supportHostAbi", str3);
    }

    public final synchronized void LJIIZILJ(String str, String str2, String str3) {
        LJIJJLI("usedDecompressSuccessfulMd5", str2);
        LJIJJLI("usedUptoSoVersioncode", str);
        LJIJJLI("usedSupportHostAbi", str3);
    }

    public final void LJIJI(int i, String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.LIZIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_downloadSeg");
        sb.append("_");
        sb.append(i);
        editorEdit.putBoolean(StringBuilderCache.release(sb), z).apply();
    }
}
