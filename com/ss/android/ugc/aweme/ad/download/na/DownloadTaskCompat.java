package com.ss.android.ugc.aweme.ad.download.na;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadTaskCompat {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        int i = 0;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_game_promote_download_event", 0);
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "sp_ad_download_event", 0);
        KevaSpAopHook.getSharedPreferences(context, "sp_task_use_new_downloader", 0).edit().clear().apply();
        Intrinsics.checkNotNull(sharedPreferences);
        Intrinsics.checkNotNull(sharedPreferences2);
        AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(195);
        Map<String, ?> all = sharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
        Intrinsics.checkNotNull(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                String string = value.toString();
                if (((Boolean) aFLambdaS397S0000000_39.invoke(string)).booleanValue()) {
                    editorEdit2.putString(key, string);
                    editorEdit.remove(key);
                    i++;
                }
            }
        }
        if (i != 0) {
            editorEdit2.apply();
            editorEdit.apply();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryGameDownloadTaskToTTDownloader transferCount = ");
        sb.append(i);
        AdALogHelper.LJIIIIZZ("DownloadTaskCompat", StringBuilderCache.release(sb));
    }
}
