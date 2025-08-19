package com.bytedance.qss.common.launch;

import X.C0WT4;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes14.dex */
public final class LaunchTimeProvider extends ContentProvider {
    public static final C0WT4 Companion = new Object() { // from class: X.0WT4
    };
    public static boolean IS_LAUNCHING = true;
    public static long LAUNCH_UPTIME_MILLS;

    public int com_bytedance_qss_common_launch_LaunchTimeProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_qss_common_launch_LaunchTimeProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_qss_common_launch_LaunchTimeProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_qss_common_launch_LaunchTimeProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_qss_common_launch_LaunchTimeProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(LaunchTimeProvider launchTimeProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_qss_common_launch_LaunchTimeProvider__getType$___twin___(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void attachInfo(android.content.Context r24, android.content.pm.ProviderInfo r25) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.qss.common.launch.LaunchTimeProvider.attachInfo(android.content.Context, android.content.pm.ProviderInfo):void");
    }

    public static Uri com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(LaunchTimeProvider launchTimeProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_qss_common_launch_LaunchTimeProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(LaunchTimeProvider launchTimeProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_qss_common_launch_LaunchTimeProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(LaunchTimeProvider launchTimeProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_qss_common_launch_LaunchTimeProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_qss_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(LaunchTimeProvider launchTimeProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_qss_common_launch_LaunchTimeProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
