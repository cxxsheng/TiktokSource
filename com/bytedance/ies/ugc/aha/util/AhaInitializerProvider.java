package com.bytedance.ies.ugc.aha.util;

import X.C440190H7u;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AhaInitializerProvider extends ContentProvider {
    public int com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) context;
        Intrinsics.checkNotNullParameter(application, "application");
        C440190H7u.LIZ = application;
        application.registerActivityLifecycleCallbacks(ActivityStack.lifecycleCallbacks);
        return true;
    }

    public static String com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AhaInitializerProvider ahaInitializerProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, ahaInitializerProvider.getClass().getCanonicalName());
        return ahaInitializerProvider.com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AhaInitializerProvider ahaInitializerProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, ahaInitializerProvider.getClass().getCanonicalName());
        return ahaInitializerProvider.com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AhaInitializerProvider ahaInitializerProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, ahaInitializerProvider.getClass().getCanonicalName());
        return ahaInitializerProvider.com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AhaInitializerProvider ahaInitializerProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, ahaInitializerProvider.getClass().getCanonicalName());
        return ahaInitializerProvider.com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_ies_ugc_aha_util_AhaInitializerProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AhaInitializerProvider ahaInitializerProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, ahaInitializerProvider.getClass().getCanonicalName());
        return ahaInitializerProvider.com_bytedance_ies_ugc_aha_util_AhaInitializerProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
