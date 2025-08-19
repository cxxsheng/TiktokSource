package com.ss.android.ugc.aweme.legoImp.task.appkiller;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.ss.android.ugc.aweme.process.MainProcessExitMonitor;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class RestartContentProvider extends ContentProvider {
    public int com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public int com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(RestartContentProvider restartContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, restartContentProvider.getClass().getCanonicalName());
        return restartContentProvider.com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__getType$___twin___(uri);
    }

    public static Uri com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(RestartContentProvider restartContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, restartContentProvider.getClass().getCanonicalName());
        return restartContentProvider.com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(RestartContentProvider restartContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, restartContentProvider.getClass().getCanonicalName());
        return restartContentProvider.com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(RestartContentProvider restartContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, restartContentProvider.getClass().getCanonicalName());
        return restartContentProvider.com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Object objFirstOrNull;
        MainProcessExitMonitor mainProcessExitMonitor = MainProcessExitMonitor.LIZ;
        Context context = getContext();
        if (context != null) {
            if (strArr != null) {
                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(strArr);
            } else {
                objFirstOrNull = null;
            }
            if (Intrinsics.areEqual(objFirstOrNull, "projection_key")) {
                MainProcessExitMonitor.LIZJ(context);
                MainProcessExitMonitor.LIZ(context);
            }
        }
        return null;
    }

    public static Cursor com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(RestartContentProvider restartContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, restartContentProvider.getClass().getCanonicalName());
        return restartContentProvider.com_ss_android_ugc_aweme_legoImp_task_appkiller_RestartContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
