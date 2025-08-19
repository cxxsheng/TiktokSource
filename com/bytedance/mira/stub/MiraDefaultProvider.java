package com.bytedance.mira.stub;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;

/* loaded from: classes3.dex */
public class MiraDefaultProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        MiraLogger.LIZJ("mira/provider", "MiraDefaultContentProvider onCreate");
        return false;
    }

    public String com_bytedance_mira_stub_MiraDefaultProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraDefaultContentProvider getType, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        return "";
    }

    public static String com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MiraDefaultProvider miraDefaultProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__getType$___twin___(uri);
    }

    public Uri com_bytedance_mira_stub_MiraDefaultProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraDefaultContentProvider insert, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        return null;
    }

    public Bundle com_bytedance_mira_stub_MiraDefaultProvider__call$___twin___(String str, String str2, Bundle bundle) {
        MiraLogger.LIZJ("mira/provider", "MiraDefaultContentProvider call");
        return super.call(str, str2, bundle);
    }

    public static Uri com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MiraDefaultProvider miraDefaultProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_mira_stub_MiraDefaultProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraDefaultContentProvider delete, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        return 0;
    }

    public static Bundle com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(MiraDefaultProvider miraDefaultProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MiraDefaultProvider miraDefaultProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_bytedance_mira_stub_MiraDefaultProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraDefaultContentProvider update, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        return 0;
    }

    public static int com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MiraDefaultProvider miraDefaultProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_mira_stub_MiraDefaultProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraDefaultContentProvider query, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        return null;
    }

    public static Cursor com_bytedance_mira_stub_MiraDefaultProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MiraDefaultProvider miraDefaultProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, miraDefaultProvider.getClass().getCanonicalName());
        return miraDefaultProvider.com_bytedance_mira_stub_MiraDefaultProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
