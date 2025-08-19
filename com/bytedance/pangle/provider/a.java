package com.bytedance.pangle.provider;

import O.O;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes3.dex */
public class a {
    /* renamed from: com_bytedance_pangle_provider_a_-2022964276_android_content_ContentResolver_delete, reason: not valid java name */
    public static int m620xdbcd013d(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-2022964276);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    /* renamed from: com_bytedance_pangle_provider_a_-378408245_android_content_ContentResolver_delete, reason: not valid java name */
    public static int m621x94ab72c0(ContentResolver contentResolver, Uri uri, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, bundle);
        }
        Object[] objArr = {uri, bundle};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, bundle);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/os/Bundle;)I");
        extraInfo.setHashTokenValue(-378408245);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, bundle);
    }

    public static int com_bytedance_pangle_provider_a_756199256_android_content_ContentResolver_update(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(240018, contentResolver)) {
            return contentResolver.update(uri, contentValues, bundle);
        }
        Object[] objArr = {uri, contentValues, bundle};
        if (HeliosOptimize.shouldSkip(240018, contentResolver, objArr)) {
            return contentResolver.update(uri, contentValues, bundle);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)I");
        extraInfo.setHashTokenValue(756199256);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240018, "android/content/ContentResolver", "update", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.update(uri, contentValues, bundle);
    }

    public static Uri com_bytedance_pangle_provider_a_822979739_android_content_ContentResolver_insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(240017, contentResolver)) {
            return contentResolver.insert(uri, contentValues, bundle);
        }
        Object[] objArr = {uri, contentValues, bundle};
        if (HeliosOptimize.shouldSkip(240017, contentResolver, objArr)) {
            return contentResolver.insert(uri, contentValues, bundle);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)Landroid/net/Uri;");
        extraInfo.setHashTokenValue(822979739);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240017, "android/content/ContentResolver", "insert", contentResolver, objArr, "android.net.Uri", extraInfo);
        return resultPreInvoke.isIntercept() ? (Uri) resultPreInvoke.getReturnValue() : contentResolver.insert(uri, contentValues, bundle);
    }

    public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, String str3) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, a(uri, str3), strArr, str, strArr2, str2, cancellationSignal);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#query(6 params) throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute query(6 params) !!!");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#query(6 params) throw exception:", e);
            return null;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#query(6 params) throw exception:", e);
            return null;
        }
    }

    public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, a(uri, str3), strArr, str, strArr2, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#query(5 params) throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute query(5 params) !!!");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, strArr, str, strArr2, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#query(5 params) throw exception:", e);
            return null;
        }
    }

    public static Uri a(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle, String str) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return com_bytedance_pangle_provider_a_822979739_android_content_ContentResolver_insert(contentResolver, a(uri, str), contentValues, bundle);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#insert throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute insert !!!");
            return com_bytedance_pangle_provider_a_822979739_android_content_ContentResolver_insert(contentResolver, uri, contentValues, bundle);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#insert throw exception:", e);
            return null;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#insert throw exception:", e);
            return null;
        }
    }

    public static int a(ContentResolver contentResolver, Uri uri, String str, String[] strArr, String str2) {
        if (contentResolver == null) {
            return -1;
        }
        try {
            try {
                return m620xdbcd013d(contentResolver, a(uri, str2), str, strArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#delete throw exception:", th);
                return -1;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute delete !!!");
            return m620xdbcd013d(contentResolver, uri, str, strArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#delete throw exception:", e);
            return -1;
        }
    }

    public static int a(ContentResolver contentResolver, Uri uri, Bundle bundle, String str) {
        if (contentResolver == null) {
            return -1;
        }
        try {
            try {
                return m621x94ab72c0(contentResolver, a(uri, str), bundle);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#delete throw exception:", th);
                return -1;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute delete !!!");
            return m621x94ab72c0(contentResolver, uri, bundle);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#delete throw exception:", e);
            return -1;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#delete throw exception:", e);
            return -1;
        }
    }

    public static int a(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr, String str2) {
        if (contentResolver == null) {
            return 0;
        }
        try {
            try {
                return GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, a(uri, str2), contentValues, str, strArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#update throw exception:", th);
                return 0;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute update !!!");
            return GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues, str, strArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#update throw exception:", e);
            return 0;
        }
    }

    public static Bundle a(ContentResolver contentResolver, String str, String str2, String str3, Bundle bundle, String str4) {
        if (contentResolver == null) {
            return null;
        }
        String str5 = ContentProviderManager.getInstance().getSystemProviderInfoMap().get(ContentProviderManager.getInstance().getPluginProcessNameByAuthority(str)).b;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("provider_params", str);
        bundle.putString("provider_proxy_uri", a(str4, (Uri) null, str).toString());
        try {
            try {
                return contentResolver.call(str5, str2, str3, bundle);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute call !!!");
            return contentResolver.call(str, str2, str3, bundle);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", e);
            return null;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", e);
            return null;
        }
    }

    public static Uri a(String str, Uri uri) {
        return a(str, uri, (String) null);
    }

    public static Uri a(Uri uri, String str) {
        if (ContentProviderManager.getInstance().isPluginProvider(uri)) {
            return a(str, uri);
        }
        if (uri.getAuthority().startsWith(Zeus.getAppApplication().getPackageName())) {
            Uri uri2 = Uri.parse(uri.toString().replaceFirst(Zeus.getAppApplication().getPackageName(), str));
            if (ContentProviderManager.getInstance().isPluginProvider(uri2)) {
                return a(str, uri2);
            }
            return uri;
        }
        return uri;
    }

    public static Uri a(String str, Uri uri, String str2) {
        String strEncodeToString;
        ContentProviderManager contentProviderManager = ContentProviderManager.getInstance();
        if (uri != null) {
            str2 = uri.getAuthority();
        }
        String pluginProcessNameByAuthority = contentProviderManager.getPluginProcessNameByAuthority(str2);
        String strA = b.a(pluginProcessNameByAuthority, str, uri);
        if (TextUtils.isEmpty(strA)) {
            strEncodeToString = "";
        } else {
            strEncodeToString = Base64.encodeToString(strA.getBytes(), 10);
        }
        return Uri.parse(O.C("content://", ContentProviderManager.getInstance().getSystemProviderInfoMap().get(pluginProcessNameByAuthority).b, File.separator, "proxy?provider_params=", strEncodeToString));
    }

    public static String a(ContentResolver contentResolver, Uri uri, String str) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return contentResolver.getType(a(uri, str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#getType throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute getType !!!");
            return contentResolver.getType(uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#getType throw exception:", e);
            return null;
        }
    }

    public static Uri a(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, a(uri, str), contentValues);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#insert throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute insert !!!");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, uri, contentValues);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#insert throw exception:", e);
            return null;
        }
    }

    public static int b(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle, String str) {
        if (contentResolver == null) {
            return 0;
        }
        try {
            try {
                return com_bytedance_pangle_provider_a_756199256_android_content_ContentResolver_update(contentResolver, a(uri, str), contentValues, bundle);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "b", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#update throw exception:", th);
                return 0;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute update !!!");
            return com_bytedance_pangle_provider_a_756199256_android_content_ContentResolver_update(contentResolver, uri, contentValues, bundle);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "b", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#update throw exception:", e);
            return 0;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "b", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#update throw exception:", e);
            return 0;
        }
    }

    public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, String str) {
        if (contentResolver == null) {
            return null;
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, a(uri, str), strArr, bundle, cancellationSignal);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "not found host provider-ContentProviderManager#query(4 params) throw exception:", th);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute query(5 params) !!!");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, uri, strArr, bundle, cancellationSignal);
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#query(4 params) throw exception:", e);
            return null;
        } catch (IncompatibleClassChangeError e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#query(4 params) throw exception:", e);
            return null;
        }
    }

    public static Bundle a(ContentResolver contentResolver, Uri uri, String str, String str2, Bundle bundle, String str3) {
        if (contentResolver != null && uri != null) {
            try {
                try {
                    Uri uriA = a(uri, str3);
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putString("provider_params", uri.getAuthority());
                    bundle.putString("provider_proxy_uri", uriA.toString());
                    return GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uriA, str, str2, bundle);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                    ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", th);
                }
            } catch (IllegalArgumentException unused) {
                ZeusLogger.w("Zeus/provider_pangle", "not found plugin provider, but found host ContentResolver execute call !!!");
                return GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uri, str, str2, bundle);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", e);
                return null;
            } catch (IncompatibleClassChangeError e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.pan24.pro4.a", "a", "java/lang/Exception", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/provider_pangle", "ContentProviderManager#call throw exception:", e);
                return null;
            }
        }
        return null;
    }
}
