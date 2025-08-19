package com.ss.android.ugc.aweme.account.business.smartisan;

import X.C0H9D;
import X.C812460VnF;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SmartisanContentProvider extends ContentProvider {
    public static final C0H9D Companion = new Object() { // from class: X.0H9D
    };

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return "";
    }

    public Cursor com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public Uri com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Uri.EMPTY;
    }

    public static String com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(SmartisanContentProvider smartisanContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__getType$___twin___(uri);
    }

    public static Uri com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(SmartisanContentProvider smartisanContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__insert$___twin___(uri, contentValues);
    }

    public Bundle com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__call$___twin___(String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle2 = new Bundle();
        if (Intrinsics.areEqual(method, "sync_douyin_session")) {
            C812460VnF.LIZIZ("sync_session_from_smatisan");
        }
        return bundle2;
    }

    public static Bundle com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(SmartisanContentProvider smartisanContentProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(SmartisanContentProvider smartisanContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(SmartisanContentProvider smartisanContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(SmartisanContentProvider smartisanContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, smartisanContentProvider.getClass().getCanonicalName());
        return smartisanContentProvider.com_ss_android_ugc_aweme_account_business_smartisan_SmartisanContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
