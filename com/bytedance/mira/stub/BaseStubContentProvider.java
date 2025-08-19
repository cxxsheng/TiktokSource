package com.bytedance.mira.stub;

import X.C02TI;
import X.C02TL;
import X.C457880Hqh;
import X.C458010Hqu;
import android.content.ContentProvider;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* loaded from: classes3.dex */
public class BaseStubContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        MiraLogger.LIZ("mira/init", "BaseStubContentProvider onCreate");
        if (Mira.LIZ == null) {
            Mira.LIZ = getContext();
            return true;
        }
        return true;
    }

    public String com_bytedance_mira_stub_BaseStubContentProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider getType, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.getType(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.getType(uriBuildForwardUri);
                }
                return null;
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.getType() failed.", e);
                return null;
            }
        }
        return null;
    }

    public static String com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BaseStubContentProvider baseStubContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__getType$___twin___(uri);
    }

    private synchronized ContentProviderClient acquireContentProviderClient(String str, String str2) {
        ProviderInfo providerInfoResolveContentProvider = getContext().getPackageManager().resolveContentProvider(str, 0);
        ProviderInfo providerInfoLJIIL = C457880Hqh.LJIIL(0, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider acquireContentProviderClient, ");
        sb.append(providerInfoLJIIL);
        sb.append(" <<>> ");
        sb.append(providerInfoResolveContentProvider);
        MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb));
        if (providerInfoLJIIL != null) {
            C458010Hqu c458010HquLIZIZ = C458010Hqu.LIZIZ();
            c458010HquLIZIZ.LJFF.LJ(providerInfoLJIIL.applicationInfo.packageName, providerInfoLJIIL);
            return getContext().getContentResolver().acquireContentProviderClient(str2);
        }
        return null;
    }

    private Uri buildForwardUri(Uri uri, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uri.getScheme());
        builder.authority(str);
        builder.path(uri.getPath());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                if (!TextUtils.equals(str2, "target_authority")) {
                    builder.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
        }
        builder.fragment(uri.getFragment());
        return builder.build();
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider bulkInsert, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.bulkInsert(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.bulkInsert(uriBuildForwardUri, contentValuesArr);
                }
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.bulkInsert() failed.", e);
            }
        }
        return super.bulkInsert(uri, contentValuesArr);
    }

    public Uri com_bytedance_mira_stub_BaseStubContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider insert, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.insert(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.insert(uriBuildForwardUri, contentValues);
                }
                return null;
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.insert() failed.", e);
                return null;
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider openFile, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.openFile(uri), ");
                    sb2.append(uri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.openFile(uri, str);
                }
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.openFile() failed.", e);
            }
        }
        return super.openFile(uri, str);
    }

    public static Uri com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BaseStubContentProvider baseStubContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__insert$___twin___(uri, contentValues);
    }

    public Bundle com_bytedance_mira_stub_BaseStubContentProvider__call$___twin___(String str, String str2, Bundle bundle) {
        String string;
        String string2 = null;
        if (bundle != null) {
            string = bundle.getString("stub_authority");
        } else {
            string = null;
        }
        if (bundle != null) {
            string2 = bundle.getString("target_authority");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider call, target = ");
        sb.append(string2);
        sb.append(", stub = ");
        sb.append(string);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        if (!TextUtils.equals(string, string2)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(string, string2);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.call(method, arg, extras), ");
                    sb2.append(string2);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.call(str, str2, bundle);
                }
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.call() failed.", e);
            }
        }
        return super.call(str, str2, bundle);
    }

    public int com_bytedance_mira_stub_BaseStubContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider delete, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.delete(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.delete(uriBuildForwardUri, str, strArr);
                }
                return 0;
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.delete() failed.", e);
                return 0;
            }
        }
        return 0;
    }

    public static Bundle com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(BaseStubContentProvider baseStubContentProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BaseStubContentProvider baseStubContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__delete$___twin___(uri, str, strArr);
    }

    private Bundle call(ContentProviderClient contentProviderClient, String str, String str2, Bundle bundle) throws NoSuchFieldException, SecurityException {
        Object objLIZIZ;
        Object objLIZIZ2;
        Boolean bool = Boolean.FALSE;
        try {
            objLIZIZ = C02TL.LIZIZ(contentProviderClient, "mContentProvider");
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            objLIZIZ = null;
        }
        try {
            objLIZIZ2 = C02TL.LIZIZ(contentProviderClient, "mContentResolver");
        } catch (IllegalAccessException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            objLIZIZ2 = null;
        }
        try {
            bool = (Boolean) C02TL.LIZIZ(contentProviderClient, "mStable");
        } catch (IllegalAccessException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        try {
            C02TI.LJ(objLIZIZ, "call", new Object[]{str, str2, bundle}, new Class[]{String.class, String.class, Bundle.class});
            return null;
        } catch (IllegalAccessException e4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            return null;
        } catch (NoSuchMethodException e5) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            return null;
        } catch (InvocationTargetException e6) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            return null;
        } catch (Throwable th) {
            if (!bool.booleanValue()) {
                try {
                    C02TI.LIZLLL(objLIZIZ2, "unstableProviderDied", objLIZIZ);
                    throw th;
                } catch (IllegalAccessException e7) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                    throw th;
                } catch (NoSuchMethodException e8) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                    throw th;
                } catch (InvocationTargetException e9) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                    throw th;
                }
            }
            throw th;
        }
    }

    public int com_bytedance_mira_stub_BaseStubContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider update, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.update(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.update(uriBuildForwardUri, contentValues, str, strArr);
                }
                return 0;
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.update() failed.", e);
                return 0;
            }
        }
        return 0;
    }

    public static int com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BaseStubContentProvider baseStubContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_mira_stub_BaseStubContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStubContentProvider query, uri = ");
        sb.append(uri);
        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("target_authority");
        if (!TextUtils.equals(uri.getAuthority(), queryParameter)) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(uri.getAuthority(), queryParameter);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Uri uriBuildForwardUri = buildForwardUri(uri, queryParameter);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseStubContentProvider client.query(targetUri), ");
                    sb2.append(uriBuildForwardUri);
                    MiraLogger.LIZ("mira/provider", StringBuilderCache.release(sb2));
                    return contentProviderClientAcquireContentProviderClient.query(uriBuildForwardUri, strArr, str, strArr2, str2);
                }
                return null;
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/provider", "BaseStubContentProvider acquireContentProviderClient.query() failed.", e);
                return null;
            }
        }
        return null;
    }

    public static Cursor com_bytedance_mira_stub_BaseStubContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BaseStubContentProvider baseStubContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, baseStubContentProvider.getClass().getCanonicalName());
        return baseStubContentProvider.com_bytedance_mira_stub_BaseStubContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
