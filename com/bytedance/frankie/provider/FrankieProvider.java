package com.bytedance.frankie.provider;

import X.C20036013Kx;
import X.C438770H2i;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class FrankieProvider extends ContentProvider {
    public int com_bytedance_frankie_provider_FrankieProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_frankie_provider_FrankieProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_frankie_provider_FrankieProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_frankie_provider_FrankieProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_frankie_provider_FrankieProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static void notifySubProcess(Context context) {
        try {
            context.getContentResolver().notifyChange(C438770H2i.LIZ(context), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fra4.pro4.FrankieProvider", "notifySubProcess", "java/lang/Exception", ProfileManager.VERSION);
            C20036013Kx.LIZ("FrankieProvider", "notifySubProcess failed! ", e);
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
    }

    public static String com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(FrankieProvider frankieProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, frankieProvider.getClass().getCanonicalName());
        return frankieProvider.com_bytedance_frankie_provider_FrankieProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(FrankieProvider frankieProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, frankieProvider.getClass().getCanonicalName());
        return frankieProvider.com_bytedance_frankie_provider_FrankieProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(FrankieProvider frankieProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, frankieProvider.getClass().getCanonicalName());
        return frankieProvider.com_bytedance_frankie_provider_FrankieProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(FrankieProvider frankieProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, frankieProvider.getClass().getCanonicalName());
        return frankieProvider.com_bytedance_frankie_provider_FrankieProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_frankie_provider_FrankieProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(FrankieProvider frankieProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, frankieProvider.getClass().getCanonicalName());
        return frankieProvider.com_bytedance_frankie_provider_FrankieProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
