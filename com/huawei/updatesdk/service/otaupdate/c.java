package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class c {

    public interface a {
        void a(Boolean bool);
    }

    public static class b extends AsyncTask<Void, Void, Boolean> {
        public a a;

        public b(a aVar) {
            this.a = aVar;
        }

        /* renamed from: com_huawei_updatesdk_service_otaupdate_c$b_-2137680438_android_database_Cursor_getColumnIndex, reason: not valid java name */
        public static int m726x5b503829(Cursor cursor, String str) {
            if (HeliosOptimize.shouldSkip(104503, cursor)) {
                return cursor.getColumnIndex(str);
            }
            Object[] objArr = {str};
            if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                return cursor.getColumnIndex(str);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
            extraInfo.setHashTokenValue(-2137680438);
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

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            boolean z = false;
            try {
                Context contextB = com.huawei.updatesdk.a.b.a.a.a().b();
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contextB.getContentResolver(), Uri.parse("content://com.huawei.appmarket.commondata/item/4"), null, null, null, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    boolean zBooleanValue = Boolean.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m726x5b503829(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "isagree"))).booleanValue();
                    boolean zBooleanValue2 = Boolean.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m726x5b503829(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "isopenautoupdate"))).booleanValue();
                    boolean zBooleanValue3 = Boolean.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m726x5b503829(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "isneverreminder"))).booleanValue();
                    if (zBooleanValue && !zBooleanValue2 && !zBooleanValue3) {
                        z = true;
                    }
                }
            } catch (Exception unused) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                }
            } catch (Throwable th) {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        throw th;
                    } catch (Exception unused2) {
                        com.huawei.updatesdk.a.a.b.a.a.a.d("AutoUpdateUtil", "cursor Execption");
                        throw th;
                    }
                }
                throw th;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                } catch (Exception unused3) {
                    com.huawei.updatesdk.a.a.b.a.a.a.d("AutoUpdateUtil", "cursor Execption");
                }
            }
            return Boolean.valueOf(z);
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(bool);
            }
        }
    }

    public void a(Context context, a aVar) throws ExecutionException, InterruptedException, TimeoutException {
        if (!com.huawei.updatesdk.service.e.c.c(context) || !h.a().d()) {
            aVar.a(Boolean.FALSE);
            return;
        }
        b bVar = new b(aVar);
        AsyncTaskHook.executeOnExecutor(bVar, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
        try {
            bVar.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
            bVar.cancel(true);
            aVar.a(Boolean.FALSE);
        }
    }
}
