package com.ss.android.partner;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public class WakeupProvider extends ContentProvider {
    public int com_ss_android_partner_WakeupProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_ss_android_partner_WakeupProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_ss_android_partner_WakeupProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_ss_android_partner_WakeupProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_ss_android_partner_WakeupProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(WakeupProvider wakeupProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, wakeupProvider.getClass().getCanonicalName());
        return wakeupProvider.com_ss_android_partner_WakeupProvider__getType$___twin___(uri);
    }

    public static Uri com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(WakeupProvider wakeupProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, wakeupProvider.getClass().getCanonicalName());
        return wakeupProvider.com_ss_android_partner_WakeupProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(WakeupProvider wakeupProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, wakeupProvider.getClass().getCanonicalName());
        return wakeupProvider.com_ss_android_partner_WakeupProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(WakeupProvider wakeupProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, wakeupProvider.getClass().getCanonicalName());
        return wakeupProvider.com_ss_android_partner_WakeupProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_partner_WakeupProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(WakeupProvider wakeupProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, wakeupProvider.getClass().getCanonicalName());
        return wakeupProvider.com_ss_android_partner_WakeupProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
