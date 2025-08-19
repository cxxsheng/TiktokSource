package com.bytedance.mira.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.mira.Mira;

/* loaded from: classes3.dex */
public abstract class BinderProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_bytedance_mira_core_BinderProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_mira_core_BinderProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_mira_core_BinderProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_mira_core_BinderProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_mira_core_BinderProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    public abstract IBinder onBind();

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BinderProvider binderProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__getType$___twin___(uri);
    }

    public static IBinder queryBinder(Context context, Uri uri) {
        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), uri, "query_binder", null, null);
        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
            bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.setClassLoader(Mira.LIZ.getClassLoader());
            BinderParcel binderParcel = (BinderParcel) bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelable("binder");
            if (binderParcel != null) {
                return binderParcel.a;
            }
        }
        return null;
    }

    public static Uri com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BinderProvider binderProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__insert$___twin___(uri, contentValues);
    }

    public Bundle com_bytedance_mira_core_BinderProvider__call$___twin___(String str, String str2, Bundle bundle) {
        IBinder iBinderOnBind;
        if ("query_binder".equals(str) && (iBinderOnBind = onBind()) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("binder", new BinderParcel(iBinderOnBind));
            return bundle2;
        }
        return null;
    }

    public static Bundle com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(BinderProvider binderProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BinderProvider binderProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BinderProvider binderProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_mira_core_BinderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BinderProvider binderProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, binderProvider.getClass().getCanonicalName());
        return binderProvider.com_bytedance_mira_core_BinderProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
