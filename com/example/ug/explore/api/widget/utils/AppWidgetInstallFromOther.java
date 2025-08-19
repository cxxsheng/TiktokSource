package com.example.ug.explore.api.widget.utils;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppWidgetInstallFromOther extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AppWidgetInstallFromOther appWidgetInstallFromOther, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__getType$___twin___(uri);
    }

    public static Uri com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AppWidgetInstallFromOther appWidgetInstallFromOther, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__insert$___twin___(uri, contentValues);
    }

    public Bundle com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__call$___twin___(String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(method, "method");
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_desktop_app_data_repo", 1).getString("desktop_app_install_status", "[]");
        Bundle bundle2 = new Bundle();
        bundle2.putString("desktop_app_install_status", string);
        return bundle2;
    }

    public static Bundle com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(AppWidgetInstallFromOther appWidgetInstallFromOther, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__call$___twin___(str, str2, bundle);
    }

    public static int com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AppWidgetInstallFromOther appWidgetInstallFromOther, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__delete$___twin___(uri, str, strArr);
    }

    public static int com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AppWidgetInstallFromOther appWidgetInstallFromOther, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AppWidgetInstallFromOther appWidgetInstallFromOther, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, appWidgetInstallFromOther.getClass().getCanonicalName());
        return appWidgetInstallFromOther.com_example_ug_explore_api_widget_utils_AppWidgetInstallFromOther__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
