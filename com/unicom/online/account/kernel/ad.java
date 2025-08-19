package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public final class ad {
    public static Long a(Context context, String str) {
        long j = 0;
        try {
            j = KevaSpAopHook.getSharedPreferences(context, "cuAuthCacheName", 0).getLong(str, 0L);
        } catch (Exception e) {
            aa.c(e.getMessage());
        }
        return Long.valueOf(j);
    }

    public static void a(Context context, String str, Long l) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "cuAuthCacheName", 0).edit();
            editorEdit.putLong(str, l.longValue());
            editorEdit.commit();
        } catch (Exception e) {
            aa.c(e.getMessage());
        }
    }
}
