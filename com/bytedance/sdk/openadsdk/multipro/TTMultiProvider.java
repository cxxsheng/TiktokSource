package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.sdk.openadsdk.ITTProvider;
import com.bytedance.sdk.openadsdk.TTAdSdk;

/* loaded from: classes3.dex */
public class TTMultiProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    private ITTProvider yv() {
        if (TTAdSdk.getAdManager() == null) {
            return null;
        }
        return (ITTProvider) TTAdSdk.getAdManager().getExtra(ITTProvider.class, null);
    }

    public String com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__getType$___twin___(Uri uri) {
        if (yv() != null) {
            return yv().getType(uri);
        }
        return "";
    }

    public static String com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(TTMultiProvider tTMultiProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, tTMultiProvider.getClass().getCanonicalName());
        return tTMultiProvider.com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__getType$___twin___(uri);
    }

    public Uri com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        if (yv() != null) {
            return yv().insert(uri, contentValues);
        }
        return null;
    }

    public static Uri com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(TTMultiProvider tTMultiProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, tTMultiProvider.getClass().getCanonicalName());
        return tTMultiProvider.com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        if (yv() != null) {
            return yv().delete(uri, str, strArr);
        }
        return 0;
    }

    public static int com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(TTMultiProvider tTMultiProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, tTMultiProvider.getClass().getCanonicalName());
        return tTMultiProvider.com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (yv() != null) {
            return yv().update(uri, contentValues, str, strArr);
        }
        return 0;
    }

    public static int com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(TTMultiProvider tTMultiProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, tTMultiProvider.getClass().getCanonicalName());
        return tTMultiProvider.com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (yv() != null) {
            return yv().query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    public static Cursor com_bytedance_sdk_openadsdk_multipro_TTMultiProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(TTMultiProvider tTMultiProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, tTMultiProvider.getClass().getCanonicalName());
        return tTMultiProvider.com_bytedance_sdk_openadsdk_multipro_TTMultiProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
