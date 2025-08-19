package com.bytedance.bdinstall;

import O.O;
import X.C0IAF;
import X.C440250H8a;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* loaded from: classes3.dex */
public class BDInstallProvider extends ContentProvider {
    public static Uri sBaseUri;
    public static Context sContext;
    public static UriMatcher sMatcher;
    public static String sShareAuthority;

    public int com_bytedance_bdinstall_BDInstallProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri com_bytedance_bdinstall_BDInstallProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_bdinstall_BDInstallProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_bdinstall_BDInstallProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static Context getFallbackContext() {
        return sContext;
    }

    public BDInstallProvider() {
        try {
            C440250H8a.LIZIZ = Boolean.TRUE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.BDInstallProvider", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (sMatcher == null) {
            try {
                init(getContext());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.BDInstallProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        try {
            Context context = getContext();
            if (!(context instanceof Application) && context != null) {
                context = context.getApplicationContext();
            }
            ((Application) context).registerActivityLifecycleCallbacks(C0IAF.LIZ);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.BDInstallProvider", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public String com_bytedance_bdinstall_BDInstallProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(sShareAuthority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            sShareAuthority = getProviderAuthority(context, BDInstallProvider.class.getName());
        }
        if (!TextUtils.isEmpty(sShareAuthority)) {
            UriMatcher uriMatcher = new UriMatcher(-1);
            sMatcher = uriMatcher;
            uriMatcher.addURI(sShareAuthority, "*/*", LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(sShareAuthority);
            sBaseUri = Uri.parse(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("Must Set MultiProcessSharedProvider Authority");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        sContext = context;
        if (providerInfo != null) {
            sShareAuthority = providerInfo.authority;
        }
        C440250H8a.LIZIZ = Boolean.TRUE;
        super.attachInfo(context, providerInfo);
    }

    public static String com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BDInstallProvider bDInstallProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, bDInstallProvider.getClass().getCanonicalName());
        return bDInstallProvider.com_bytedance_bdinstall_BDInstallProvider__getType$___twin___(uri);
    }

    public static synchronized Uri getContentUri(Context context, String str) {
        if (sBaseUri == null) {
            try {
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.BDInstallProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return sBaseUri.buildUpon().appendPath(str).build();
    }

    public static String getProviderAuthority(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.BDInstallProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        new StringBuilder();
        return O.C(context.getPackageName(), ".bdinstall.provider");
    }

    public static Uri com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BDInstallProvider bDInstallProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, bDInstallProvider.getClass().getCanonicalName());
        return bDInstallProvider.com_bytedance_bdinstall_BDInstallProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BDInstallProvider bDInstallProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, bDInstallProvider.getClass().getCanonicalName());
        return bDInstallProvider.com_bytedance_bdinstall_BDInstallProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BDInstallProvider bDInstallProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, bDInstallProvider.getClass().getCanonicalName());
        return bDInstallProvider.com_bytedance_bdinstall_BDInstallProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_bdinstall_BDInstallProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BDInstallProvider bDInstallProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, bDInstallProvider.getClass().getCanonicalName());
        return bDInstallProvider.com_bytedance_bdinstall_BDInstallProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
