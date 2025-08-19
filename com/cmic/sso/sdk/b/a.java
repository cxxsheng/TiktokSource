package com.cmic.sso.sdk.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.telephony.SubscriptionManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.cmic.sso.sdk.e.c;
import com.cmic.sso.sdk.e.m;

/* loaded from: classes3.dex */
public class a {
    public static a a;
    public static long b;
    public C0138a c;

    public static int com_cmic_sso_sdk_b_a_1777835319_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1777835319);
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

    /* renamed from: com.cmic.sso.sdk.b.a$a, reason: collision with other inner class name */
    public static class C0138a {
        public int a = -1;
        public int b = -1;

        public int a() {
            return this.b;
        }
    }

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    public C0138a b() {
        C0138a c0138a = this.c;
        if (c0138a == null) {
            return new C0138a();
        }
        return c0138a;
    }

    private void a(Context context) {
        int i = Build.VERSION.SDK_INT;
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context.getApplicationContext());
        if (subscriptionManagerFrom != null) {
            try {
                if (this.c.a == -1 && i >= 24) {
                    this.c.b = SubscriptionManager.getDefaultDataSubscriptionId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("android 7.0及以上手机getDefaultDataSubscriptionId适配成功: dataSubId = ");
                    sb.append(this.c.b);
                    c.b("UMCTelephonyManagement", StringBuilderCache.release(sb));
                    return;
                }
            } catch (Exception unused) {
                c.a("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配失败");
            }
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubId", new Class[0]), subscriptionManagerFrom, new Object[0]);
                if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) || (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Long)) {
                    this.c.b = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("android 7.0以下手机getDefaultDataSubId适配成功: dataSubId = ");
                    sb2.append(this.c.b);
                    c.b("UMCTelephonyManagement", StringBuilderCache.release(sb2));
                    return;
                }
            } catch (Exception unused2) {
                c.a("UMCTelephonyManagement", "readDefaultDataSubId-->getDefaultDataSubId 反射出错");
            }
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubscriptionId", new Class[0]), subscriptionManagerFrom, new Object[0]);
                if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof Integer) || (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof Long)) {
                    this.c.b = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2).intValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("反射getDefaultDataSubscriptionId适配成功: dataSubId = ");
                    sb3.append(this.c.b);
                    c.b("UMCTelephonyManagement", StringBuilderCache.release(sb3));
                }
            } catch (Exception unused3) {
                c.a("UMCTelephonyManagement", "getDefaultDataSubscriptionId-->getDefaultDataSubscriptionId 反射出错");
            }
        }
    }

    private void b(Context context) {
        c.b("UMCTelephonyManagement", "readSimInfoDbStart");
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://telephony/siminfo"), new String[]{"_id", "sim_id"}, "sim_id>=?", new String[]{"0"}, null);
            } catch (Exception unused) {
                c.a("UMCTelephonyManagement", "readSimInfoDb error");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    int i = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(com_cmic_sso_sdk_b_a_1777835319_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "sim_id"));
                    int i2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(com_cmic_sso_sdk_b_a_1777835319_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_id"));
                    if (this.c.a == -1 && this.c.b != -1 && this.c.b == i2) {
                        this.c.a = i;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("通过读取sim db获取数据流量卡的卡槽值：");
                        sb.append(i);
                        c.b("UMCTelephonyManagement", StringBuilderCache.release(sb));
                    }
                    if (this.c.a == i) {
                        this.c.b = i2;
                    }
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            c.b("UMCTelephonyManagement", "readSimInfoDbEnd");
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public void a(Context context, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis() - b;
        if (jCurrentTimeMillis < 5000 && jCurrentTimeMillis > 0) {
            return;
        }
        this.c = new C0138a();
        if (!z) {
            return;
        }
        a(context);
        if (m.e() && m.d()) {
            c.b("UMCTelephonyManagement", "华为手机兼容性处理");
            if (this.c.b == 0 || this.c.b == 1) {
                if (this.c.a == -1) {
                    C0138a c0138a = this.c;
                    c0138a.a = c0138a.b;
                }
                this.c.b = -1;
            }
            if (this.c.a != -1 || this.c.b != -1) {
                b(context);
            }
        }
        b = System.currentTimeMillis();
    }
}
