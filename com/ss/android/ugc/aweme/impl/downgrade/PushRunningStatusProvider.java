package com.ss.android.ugc.aweme.impl.downgrade;

import X.C0H7U;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public class PushRunningStatusProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(PushRunningStatusProvider pushRunningStatusProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__getType$___twin___(uri);
    }

    public Bundle com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__call$___twin___(String str, String str2, Bundle bundle) {
        C0H7U.LJ = true;
        return super.call(str, str2, bundle);
    }

    public static Uri com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(PushRunningStatusProvider pushRunningStatusProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__insert$___twin___(uri, contentValues);
    }

    public static Bundle com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(PushRunningStatusProvider pushRunningStatusProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(PushRunningStatusProvider pushRunningStatusProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(PushRunningStatusProvider pushRunningStatusProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(PushRunningStatusProvider pushRunningStatusProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, pushRunningStatusProvider.getClass().getCanonicalName());
        return pushRunningStatusProvider.com_ss_android_ugc_aweme_impl_downgrade_PushRunningStatusProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
