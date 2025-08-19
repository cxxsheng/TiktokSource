package com.bytedance.dataplatform;

import X.InterfaceC1415205Zb;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ABExtraProvider extends ContentProvider {
    public int com_bytedance_dataplatform_ABExtraProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_dataplatform_ABExtraProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_dataplatform_ABExtraProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_dataplatform_ABExtraProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_dataplatform_ABExtraProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        try {
            Bundle bundle = context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), ABExtraProvider.class.getName()), 128).metaData;
            if (bundle != null) {
                HashMap map = new HashMap();
                for (String str : bundle.keySet()) {
                    if ("____libra____ab____panel".equals(str)) {
                        if (bundle.getBoolean(str, false)) {
                            ExperimentPanel.LIZ = (InterfaceC1415205Zb) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.dataplatform.ExperimentPanelDataManager").getMethod("getInstance", new Class[0]), null, new Object[0]);
                        }
                    } else {
                        Object obj = bundle.get(str);
                        if (obj != null) {
                            map.put(str, obj.toString());
                        }
                    }
                }
                ExperimentManager.LIZ(map);
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.dataplatform.ABExtraProvider", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public static String com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(ABExtraProvider aBExtraProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, aBExtraProvider.getClass().getCanonicalName());
        return aBExtraProvider.com_bytedance_dataplatform_ABExtraProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(ABExtraProvider aBExtraProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, aBExtraProvider.getClass().getCanonicalName());
        return aBExtraProvider.com_bytedance_dataplatform_ABExtraProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(ABExtraProvider aBExtraProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, aBExtraProvider.getClass().getCanonicalName());
        return aBExtraProvider.com_bytedance_dataplatform_ABExtraProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(ABExtraProvider aBExtraProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, aBExtraProvider.getClass().getCanonicalName());
        return aBExtraProvider.com_bytedance_dataplatform_ABExtraProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_dataplatform_ABExtraProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(ABExtraProvider aBExtraProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, aBExtraProvider.getClass().getCanonicalName());
        return aBExtraProvider.com_bytedance_dataplatform_ABExtraProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
