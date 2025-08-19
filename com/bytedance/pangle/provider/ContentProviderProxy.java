package com.bytedance.pangle.provider;

import O.O;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ContentProviderProxy extends ContentProvider {
    public ContentProviderManager mPluginProviderManager;

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mPluginProviderManager = ContentProviderManager.getInstance();
        return true;
    }

    public void waitInit() {
        Zeus.waitInit(-1);
    }

    public String com_bytedance_pangle_provider_ContentProviderProxy__getType$___twin___(Uri uri) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.getType(pluginContentProviderObtainPluginProvider.pluginUri);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__getType$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#getType className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }

    private PluginContentProvider obtainPluginProvider(Uri uri, String str) {
        return obtainPluginProvider(uri, str, null);
    }

    public static String com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(ContentProviderProxy contentProviderProxy, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__getType$___twin___(uri);
    }

    public Uri com_bytedance_pangle_provider_ContentProviderProxy__insert$___twin___(Uri uri, ContentValues contentValues) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.insert(pluginContentProviderObtainPluginProvider.pluginUri, contentValues);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__insert$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#insert(2 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, Bundle bundle) {
        waitInit();
        if (uri == null) {
            return -1;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.delete(pluginContentProviderObtainPluginProvider.pluginUri, bundle);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "del", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#delete(2 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return -1;
    }

    public static Uri com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(ContentProviderProxy contentProviderProxy, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_pangle_provider_ContentProviderProxy__delete$___twin___(Uri uri, String str, String[] strArr) {
        waitInit();
        if (uri == null) {
            return -1;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.delete(pluginContentProviderObtainPluginProvider.pluginUri, str, strArr);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__delete$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#delete(3 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return -1;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues, Bundle bundle) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.insert(pluginContentProviderObtainPluginProvider.pluginUri, contentValues, bundle);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "ins", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#insert(3 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, Bundle bundle) {
        waitInit();
        if (uri == null) {
            return 0;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.update(pluginContentProviderObtainPluginProvider.pluginUri, contentValues, bundle);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "u", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#update(3 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return 0;
    }

    private PluginContentProvider obtainPluginProvider(Uri uri, String str, String str2) {
        String queryParameter = uri.getQueryParameter("provider_params");
        Uri uri2 = null;
        if (queryParameter == null) {
            return null;
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = "";
            } else {
                queryParameter = new String(Base64.decode(queryParameter, 10));
            }
        }
        JSONObject jSONObject = new JSONObject(queryParameter);
        String strOptString = jSONObject.optString("process_name");
        String strOptString2 = jSONObject.optString("plugin_pkg_name");
        String strOptString3 = jSONObject.optString("uri");
        Zeus.loadPlugin(strOptString2);
        if (!TextUtils.isEmpty(strOptString3)) {
            uri2 = Uri.parse(strOptString3);
            str2 = uri2.getAuthority();
        }
        if (str2 == null) {
            ZeusLogger.w("Zeus/provider_pangle", "[Method:obtainPluginProvider()] plugin Authority is null !!! plugin provider can not find !!");
        }
        PluginContentProvider pluginProvider = this.mPluginProviderManager.getPluginProvider(new ContentProviderManager.b(strOptString2, strOptString, str2));
        pluginProvider.pluginUri = uri2;
        return pluginProvider;
    }

    public Bundle com_bytedance_pangle_provider_ContentProviderProxy__call$___twin___(String str, String str2, Bundle bundle) {
        waitInit();
        try {
            String string = bundle.getString("provider_params", "");
            Uri uri = Uri.parse(bundle.getString("provider_proxy_uri", ""));
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority(), string);
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.call(str, str2, bundle);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__call$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#call(3 params) className=", getClass().getSimpleName(), ",exception:"), th);
            return null;
        }
    }

    public static Bundle com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(ContentProviderProxy contentProviderProxy, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(ContentProviderProxy contentProviderProxy, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__delete$___twin___(uri, str, strArr);
    }

    public int com_bytedance_pangle_provider_ContentProviderProxy__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        waitInit();
        if (uri == null) {
            return 0;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.update(pluginContentProviderObtainPluginProvider.pluginUri, contentValues, str, strArr);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__update$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#update(4 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.query(pluginContentProviderObtainPluginProvider.pluginUri, strArr, bundle, cancellationSignal);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "q", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#query(4 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, String str3, Bundle bundle) {
        try {
            String string = bundle.getString("provider_params", "");
            Uri uri = Uri.parse(bundle.getString("provider_proxy_uri", ""));
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority(), string);
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.call(string, str2, str3, bundle);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#call(4 params-Added in API level 29) className=", getClass().getSimpleName(), ",exception:"), th);
            return null;
        }
    }

    public static int com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(ContentProviderProxy contentProviderProxy, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_pangle_provider_ContentProviderProxy__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.query(pluginContentProviderObtainPluginProvider.pluginUri, strArr, str, strArr2, str2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "com_bytedance_pangle_provider_ContentProviderProxy__query$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#query(5 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }

    public static Cursor com_bytedance_pangle_provider_ContentProviderProxy_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(ContentProviderProxy contentProviderProxy, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, contentProviderProxy.getClass().getCanonicalName());
        return contentProviderProxy.com_bytedance_pangle_provider_ContentProviderProxy__query$___twin___(uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        waitInit();
        if (uri == null) {
            return null;
        }
        try {
            PluginContentProvider pluginContentProviderObtainPluginProvider = obtainPluginProvider(uri, uri.getAuthority());
            if (pluginContentProviderObtainPluginProvider != null) {
                return pluginContentProviderObtainPluginProvider.query(pluginContentProviderObtainPluginProvider.pluginUri, strArr, str, strArr2, str2, cancellationSignal);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.pro4.ContentProviderProxy", "q", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/provider_pangle", O.C("proxy provider#query(6 params) className=", getClass().getSimpleName(), ",exception:"), th);
        }
        return null;
    }
}
