package com.bytedance.sdk.account.sync;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public class AccountSyncProvider extends ContentProvider {
    public int com_bytedance_sdk_account_sync_AccountSyncProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_sdk_account_sync_AccountSyncProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_sdk_account_sync_AccountSyncProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_sdk_account_sync_AccountSyncProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_sdk_account_sync_AccountSyncProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AccountSyncProvider accountSyncProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, accountSyncProvider.getClass().getCanonicalName());
        return accountSyncProvider.com_bytedance_sdk_account_sync_AccountSyncProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AccountSyncProvider accountSyncProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, accountSyncProvider.getClass().getCanonicalName());
        return accountSyncProvider.com_bytedance_sdk_account_sync_AccountSyncProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AccountSyncProvider accountSyncProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, accountSyncProvider.getClass().getCanonicalName());
        return accountSyncProvider.com_bytedance_sdk_account_sync_AccountSyncProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AccountSyncProvider accountSyncProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, accountSyncProvider.getClass().getCanonicalName());
        return accountSyncProvider.com_bytedance_sdk_account_sync_AccountSyncProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_sdk_account_sync_AccountSyncProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AccountSyncProvider accountSyncProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, accountSyncProvider.getClass().getCanonicalName());
        return accountSyncProvider.com_bytedance_sdk_account_sync_AccountSyncProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
