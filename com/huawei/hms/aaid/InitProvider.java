package com.huawei.hms.aaid;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.huawei.hms.aaid.init.AutoInitHelper;

/* loaded from: classes3.dex */
public class InitProvider extends ContentProvider {
    public int com_huawei_hms_aaid_InitProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_huawei_hms_aaid_InitProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_huawei_hms_aaid_InitProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_huawei_hms_aaid_InitProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_huawei_hms_aaid_InitProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AutoInitHelper.doAutoInit(getContext());
        return false;
    }

    public static String com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(InitProvider initProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_huawei_hms_aaid_InitProvider__getType$___twin___(uri);
    }

    public static Uri com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(InitProvider initProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_huawei_hms_aaid_InitProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(InitProvider initProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_huawei_hms_aaid_InitProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(InitProvider initProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_huawei_hms_aaid_InitProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_huawei_hms_aaid_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(InitProvider initProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_huawei_hms_aaid_InitProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
