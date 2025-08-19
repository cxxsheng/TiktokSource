package ms.bd.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class w0 {
    public final Context a;

    public w0(Context context) {
        this.a = context;
    }

    public static String a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex = m3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex(cursor, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ec5ad6", new byte[]{98, 96, 74, 0, 94}));
        String string = iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex > 0 ? cursor.getString(iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex) : null;
        int iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex2 = m3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex(cursor, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bea170", new byte[]{112, 104, 22, 64}));
        if (iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex2 > 0) {
            cursor.getInt(iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex2);
        }
        int iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex3 = m3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex(cursor, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fad190", new byte[]{114, 123, 7, 76, 20, 34, 97}));
        if (iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex3 > 0) {
            cursor.getLong(iM3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex3);
        }
        return string;
    }

    /* renamed from: ms_bd_c_w0_-650763384_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m3602ms_bd_c_w0_650763384_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-650763384);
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

    public final void a(p.a aVar) {
        try {
            PackageManager packageManager = this.a.getPackageManager();
            if (packageManager != null) {
                if (packageManager.resolveContentProvider((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fc3b35", new byte[]{116, 110, 77, 88, 1, 39, 108, 88, 119, 124, 113, 109, 89, 27, 9, 108, 106, 82, 103, 60, 126, 101, 83, 18, 7}), 0) != null) {
                    Uri uri = Uri.parse((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7d031e", new byte[]{37, 105, 77, 83, 11, 124, 32, 31, 46, 44, 37, 105, 78, 9, 3, 119, 61, 95, 116, 45, 32, 106, 90, 74, 11, 60, 59, 85, 100, 109, 47, 98, 80, 67, 5, 61}));
                    try {
                        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.a.getContentResolver(), uri, null, null, new String[]{(String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e0fadb", new byte[]{123, 51, 28, 17})}, null);
                        try {
                            String strA = a(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                            if (aVar != null) {
                                aVar.a(strA);
                            }
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                return;
                            }
                        } catch (Throwable unused) {
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                return;
                            }
                        }
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (Exception unused3) {
        }
    }
}
