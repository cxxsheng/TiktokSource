package com.bytedance.pangle.servermanager;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public abstract class AbsServerManager extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_bytedance_pangle_servermanager_AbsServerManager__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_pangle_servermanager_AbsServerManager__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_pangle_servermanager_AbsServerManager__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_pangle_servermanager_AbsServerManager__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_pangle_servermanager_AbsServerManager__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public IBinder onBind(String str) {
        str.getClass();
        if (!str.equals("package")) {
            if (!str.equals("service")) {
                return null;
            }
            return com.bytedance.pangle.service.a.a.b();
        }
        return com.bytedance.pangle.f.a.b();
    }

    public static String com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AbsServerManager absServerManager, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__getType$___twin___(uri);
    }

    public static Uri com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AbsServerManager absServerManager, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__insert$___twin___(uri, contentValues);
    }

    public Bundle com_bytedance_pangle_servermanager_AbsServerManager__call$___twin___(String str, String str2, Bundle bundle) {
        IBinder iBinderOnBind;
        if ("query_binder".equals(str) && (iBinderOnBind = onBind(str2)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("binder", new a(iBinderOnBind));
            return bundle2;
        }
        return null;
    }

    public static Bundle com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(AbsServerManager absServerManager, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AbsServerManager absServerManager, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AbsServerManager absServerManager, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_pangle_servermanager_AbsServerManager_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AbsServerManager absServerManager, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, absServerManager.getClass().getCanonicalName());
        return absServerManager.com_bytedance_pangle_servermanager_AbsServerManager__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
