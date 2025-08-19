package com.bytedance.pangle.util;

import O.O;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes3.dex */
public class l {
    public static volatile l b;
    public SharedPreferences a = KevaSpAopHook.getSharedPreferences(Zeus.getAppApplication(), "pangle_meta_data_sp", 0);

    public static l a() {
        if (b == null) {
            synchronized (l.class) {
                if (b == null) {
                    b = new l();
                }
            }
        }
        return b;
    }

    public final String b(String str) {
        String string = this.a.getString("HOST_IDENTITY_".concat(String.valueOf(str)), "");
        ZeusLogger.i("Zeus/init_pangle", O.C("ZeusSpUtils getHostIdentity pluginPKg = ", str, ", hostIdentity = ", string));
        return string;
    }

    public final int a(String str) {
        int i = this.a.getInt("PLUGIN_API_VERSION_".concat(String.valueOf(str)), 0);
        ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils getPluginApiVersion pluginPKg = " + str + ", pluginApiVersion = " + i);
        return i;
    }

    public final boolean a(String str, int i) {
        return this.a.getBoolean(String.format(Locale.getDefault(), "INSTALLED_%s-%d", str, Integer.valueOf(i)), false);
    }

    public final int b(String str, int i) {
        return this.a.getInt("remove_entry_flag_" + str + "_" + i, 0);
    }

    public final void b(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putBoolean("dex_opt_state_" + str + "_" + i, z);
        editorEdit.apply();
    }

    public final void c(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putBoolean("dex_remove_state_" + str + "_" + i, z);
        editorEdit.apply();
    }

    public final int b(String str, int i, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_failed_count_when_rm_entry_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        return this.a.getInt(StringBuilderCache.release(sb), 0);
    }

    public final void a(String str, int i, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        String str2 = "INSTALLED_" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i;
        if (z) {
            editorEdit.putBoolean(str2, true);
        } else {
            editorEdit.remove(str2);
        }
        editorEdit.apply();
    }

    public final void a(String str, int i, String str2) {
        int iB = b(str, i, str2);
        SharedPreferences.Editor editorEdit = this.a.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_failed_count_when_rm_entry_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        editorEdit.putInt(StringBuilderCache.release(sb), iB + 1);
        editorEdit.apply();
    }
}
