package com.umeng.mc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class n {
    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            File databasePath = context.getDatabasePath("mc_ua.db");
            if (databasePath != null && databasePath.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(databasePath);
            }
            l.a(context).a();
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context) {
        File databasePath = context.getDatabasePath("mc_ua.db");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(databasePath.getParent());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static boolean a(String str, SQLiteDatabase sQLiteDatabase) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*)"}, "type=? and name=?", new String[]{"table", str.trim()}, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                if (cursorQuery.getInt(0) > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        cursorQuery.close();
        return z;
    }
}
