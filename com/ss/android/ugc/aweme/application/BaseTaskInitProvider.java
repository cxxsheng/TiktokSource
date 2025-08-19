package com.ss.android.ugc.aweme.application;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class BaseTaskInitProvider extends ContentProvider {
    public int com_ss_android_ugc_aweme_application_BaseTaskInitProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_ss_android_ugc_aweme_application_BaseTaskInitProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_ss_android_ugc_aweme_application_BaseTaskInitProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_ss_android_ugc_aweme_application_BaseTaskInitProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_ss_android_ugc_aweme_application_BaseTaskInitProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BaseTaskInitProvider baseTaskInitProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, baseTaskInitProvider.getClass().getCanonicalName());
        return baseTaskInitProvider.com_ss_android_ugc_aweme_application_BaseTaskInitProvider__getType$___twin___(uri);
    }

    public static Uri com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BaseTaskInitProvider baseTaskInitProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, baseTaskInitProvider.getClass().getCanonicalName());
        return baseTaskInitProvider.com_ss_android_ugc_aweme_application_BaseTaskInitProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BaseTaskInitProvider baseTaskInitProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, baseTaskInitProvider.getClass().getCanonicalName());
        return baseTaskInitProvider.com_ss_android_ugc_aweme_application_BaseTaskInitProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BaseTaskInitProvider baseTaskInitProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, baseTaskInitProvider.getClass().getCanonicalName());
        return baseTaskInitProvider.com_ss_android_ugc_aweme_application_BaseTaskInitProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_ugc_aweme_application_BaseTaskInitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BaseTaskInitProvider baseTaskInitProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, baseTaskInitProvider.getClass().getCanonicalName());
        return baseTaskInitProvider.com_ss_android_ugc_aweme_application_BaseTaskInitProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
