package com.bytedance.lightleakcananry.leakcanary.internal;

import X.C1263660isb;
import X.C1263710isg;
import X.C1263740isj;
import X.InterfaceC1263650isa;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class AppWatcherInstaller extends ContentProvider {

    public static final class MainProcess extends AppWatcherInstaller {
    }

    public int com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    /* loaded from: classes21.dex */
    public static final class LeakCanaryProcess extends AppWatcherInstaller {
        @Override // com.bytedance.lightleakcananry.leakcanary.internal.AppWatcherInstaller, android.content.ContentProvider
        public boolean onCreate() {
            super.onCreate();
            C1263710isg c1263710isg = C1263740isj.LIZ;
            C1263710isg c1263710isg2 = C1263740isj.LIZ;
            boolean z = c1263710isg2.LIZIZ;
            boolean z2 = c1263710isg2.LIZJ;
            boolean z3 = c1263710isg2.LIZLLL;
            long j = c1263710isg2.LJ;
            c1263710isg2.getClass();
            C1263710isg c1263710isg3 = new C1263710isg(j, false, z, z2, z3);
            C1263740isj.LIZ = c1263710isg3;
            InterfaceC1263650isa interfaceC1263650isa = C1263660isb.LIZ;
            if (interfaceC1263650isa != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Updated AppWatcher.config to ");
                sb.append(c1263710isg3);
                interfaceC1263650isa.d(StringBuilderCache.release(sb));
                return true;
            }
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            InternalAppWatcher.LIZ((Application) applicationContext);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }

    public static String com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AppWatcherInstaller appWatcherInstaller, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__getType$___twin___(uri);
    }

    public static Uri com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AppWatcherInstaller appWatcherInstaller, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AppWatcherInstaller appWatcherInstaller, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AppWatcherInstaller appWatcherInstaller, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AppWatcherInstaller appWatcherInstaller, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.com_bytedance_lightleakcananry_leakcanary_internal_AppWatcherInstaller__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
