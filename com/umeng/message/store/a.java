package com.umeng.message.store;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cj;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.umeng.mc.Util;
import com.umeng.message.common.UPushProviderHelper;
import com.umeng.message.core.UPushSdk;

/* loaded from: classes3.dex */
public class a {
    public final String a;

    /* renamed from: com_umeng_message_store_a_-463978514_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1093x59a788ad(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-463978514);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int com_umeng_message_store_a_8635446_android_content_ContentResolver_delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(8635446);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    public void a(String str) {
        c(b(str));
    }

    public a(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            str = StringBuilderCache.release(sb);
        }
        this.a = str;
    }

    private void c(String str) {
        try {
            Context context = UPushSdk.getContext();
            if (Util.isMainProcess(context)) {
                UPushDataStore.getInstance().remove(str);
            } else {
                com_umeng_message_store_a_8635446_android_content_ContentResolver_delete(context.getContentResolver(), UPushProviderHelper.getSpUri(context), null, new String[]{str});
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private String b(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public void a(String str, long j) {
        d(b(str), String.valueOf(j));
    }

    public String b(String str, String str2) {
        return c(b(str), str2);
    }

    public void a(String str, String str2) {
        d(b(str), String.valueOf(str2));
    }

    public long b(String str, long j) {
        try {
            return Long.parseLong(c(b(str), String.valueOf(j)));
        } catch (Exception unused) {
            return j;
        }
    }

    private void d(String str, String str2) {
        try {
            Context context = UPushSdk.getContext();
            if (Util.isMainProcess(context)) {
                UPushDataStore.getInstance().putString(str, str2);
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(cj.k, str);
            contentValues.put("v", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), UPushProviderHelper.getSpUri(context), contentValues);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void a(String str, int i) {
        d(b(str), String.valueOf(i));
    }

    public boolean b(String str, boolean z) {
        try {
            return Boolean.parseBoolean(c(b(str), String.valueOf(z)));
        } catch (Exception unused) {
            return z;
        }
    }

    private String c(String str, String str2) {
        Context context;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                context = UPushSdk.getContext();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (0 != 0) {
                }
            }
            if (Util.isMainProcess(context)) {
                return UPushDataStore.getInstance().getString(str, str2);
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), UPushProviderHelper.getSpUri(context), null, null, new String[]{str}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return str2;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                str2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m1093x59a788ad(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "v"));
            }
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            } catch (Throwable unused) {
            }
            return str2;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    public void a(String str, boolean z) {
        d(b(str), String.valueOf(z));
    }

    public int b(String str, int i) {
        try {
            return Integer.parseInt(c(b(str), String.valueOf(i)));
        } catch (Exception unused) {
            return i;
        }
    }
}
