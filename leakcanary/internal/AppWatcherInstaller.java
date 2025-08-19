package leakcanary.internal;

import X.C1269190j1W;
import X.C1269200j1X;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class AppWatcherInstaller extends ContentProvider {

    public static final class MainProcess extends AppWatcherInstaller {
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    public int leakcanary_internal_AppWatcherInstaller__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String leakcanary_internal_AppWatcherInstaller__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri leakcanary_internal_AppWatcherInstaller__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor leakcanary_internal_AppWatcherInstaller__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int leakcanary_internal_AppWatcherInstaller__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static final class LeakCanaryProcess extends AppWatcherInstaller {
        @Override // leakcanary.internal.AppWatcherInstaller, android.content.ContentProvider
        public boolean onCreate() {
            super.onCreate();
            C1269190j1W c1269190j1W = C1269200j1X.LIZ;
            C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, false, 30));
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
            InternalAppWatcher.LJII.getClass();
            InternalAppWatcher.LIZ((Application) applicationContext);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }

    public static String leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AppWatcherInstaller appWatcherInstaller, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.leakcanary_internal_AppWatcherInstaller__getType$___twin___(uri);
    }

    public static Uri leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AppWatcherInstaller appWatcherInstaller, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.leakcanary_internal_AppWatcherInstaller__insert$___twin___(uri, contentValues);
    }

    public static int leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AppWatcherInstaller appWatcherInstaller, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.leakcanary_internal_AppWatcherInstaller__delete$___twin___(uri, str, strArr);
    }

    public static int leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AppWatcherInstaller appWatcherInstaller, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.leakcanary_internal_AppWatcherInstaller__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor leakcanary_internal_AppWatcherInstaller_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AppWatcherInstaller appWatcherInstaller, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, appWatcherInstaller.getClass().getCanonicalName());
        return appWatcherInstaller.leakcanary_internal_AppWatcherInstaller__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
