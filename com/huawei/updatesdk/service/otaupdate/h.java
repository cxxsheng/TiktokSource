package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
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
public class h {
    public static h a = new h();
    public String b;
    public String c;
    public String d;

    public static class a extends AsyncTask<Void, Void, String> {
        public a() {
        }

        /* renamed from: com_huawei_updatesdk_service_otaupdate_h$a_-1062894973_android_database_Cursor_getColumnIndex, reason: not valid java name */
        public static int m728x68de3456(Cursor cursor, String str) {
            if (HeliosOptimize.shouldSkip(104503, cursor)) {
                return cursor.getColumnIndex(str);
            }
            Object[] objArr = {str};
            if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                return cursor.getColumnIndex(str);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
            extraInfo.setHashTokenValue(-1062894973);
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
        public String doInBackground(Void... voidArr) throws Throwable {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
            String str;
            Cursor cursor = null;
            string = null;
            string = null;
            String string = null;
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(com.huawei.updatesdk.a.b.a.a.a().b().getContentResolver(), Uri.parse("content://com.huawei.appmarket.commondata/item/1"), null, null, null, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                            string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m728x68de3456(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "homecountry"));
                            h.a().b(string);
                            com.huawei.updatesdk.service.a.a.a().b(System.currentTimeMillis());
                            com.huawei.updatesdk.service.a.a.a().b(string);
                        }
                    } catch (Exception unused) {
                        str = string;
                        cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                        if (cursor != null) {
                            try {
                                cursor.close();
                                return str;
                            } catch (Exception unused2) {
                                com.huawei.updatesdk.a.a.b.a.a.a.d("ServiceZoneUtil", "cursor Execption");
                                return str;
                            }
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                            try {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                throw th;
                            } catch (Exception unused3) {
                                com.huawei.updatesdk.a.a.b.a.a.a.d("ServiceZoneUtil", "cursor Execption");
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    } catch (Exception unused4) {
                        com.huawei.updatesdk.a.a.b.a.a.a.d("ServiceZoneUtil", "cursor Execption");
                    }
                }
                return string;
            } catch (Exception unused5) {
                str = null;
            } catch (Throwable th2) {
                th = th2;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            }
        }
    }

    public static h a() {
        return a;
    }

    public void a(Context context) throws ExecutionException, InterruptedException, TimeoutException {
        this.c = null;
        if (com.huawei.updatesdk.service.e.c.b(context)) {
            if (Math.abs(System.currentTimeMillis() - com.huawei.updatesdk.service.a.a.a().d()) < 86400000) {
                a().b(com.huawei.updatesdk.service.a.a.a().e());
                return;
            }
            a aVar = new a();
            AsyncTaskHook.executeOnExecutor(aVar, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
            try {
                aVar.get(1000L, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
                aVar.cancel(true);
            }
        }
    }

    public void a(String str) {
        this.b = str;
    }

    public String b() {
        return this.d;
    }

    public void b(String str) {
        this.c = str;
    }

    public String c() {
        return !TextUtils.isEmpty(this.b) ? this.b : this.c;
    }

    public void c(String str) {
        this.d = str;
    }

    public boolean d() {
        String str = this.b;
        if (str != null) {
            return str.equals(this.c);
        }
        return true;
    }
}
