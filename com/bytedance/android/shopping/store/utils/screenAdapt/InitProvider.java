package com.bytedance.android.shopping.store.utils.screenAdapt;

import X.C1E79;
import X.C614840NxH;
import X.C625502Pi;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InitProvider extends ContentProvider {
    public int com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context contextLIZ;
        C614840NxH.LIZ("InitProvider_init");
        try {
            Context context = getContext();
            if (context == null || (contextLIZ = context.getApplicationContext()) == null) {
                contextLIZ = C625502Pi.LIZ();
            }
            C1E79 c1e79 = C1E79.LJIJJ;
            Intrinsics.checkNotNull(contextLIZ, "null cannot be cast to non-null type android.app.Application");
            c1e79.LIZIZ((Application) contextLIZ);
            c1e79.LJIIL = false;
            c1e79.LJIILJJIL = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.scr4.ini9", "oc", "java/lang/Exception", ProfileManager.VERSION);
            C614840NxH.LIZ("InitProvider_init_failed," + e);
            return true;
        }
    }

    public static String com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(InitProvider initProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(InitProvider initProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(InitProvider initProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(InitProvider initProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(InitProvider initProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, initProvider.getClass().getCanonicalName());
        return initProvider.com_bytedance_android_shopping_store_utils_screenAdapt_InitProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
