package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import X.C0H9F;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DeeplinkEventProvider extends ContentProvider {
    public static String AUTHORITY;
    public static final Uri CONTENT_URI;
    public static final C0H9F Companion = new Object() { // from class: X.0H9F
    };

    public int com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0H9F] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        sb.append(".DeeplinkEventProvider");
        AUTHORITY = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content://");
        sb2.append(AUTHORITY);
        sb2.append("/report");
        Uri uri = Uri.parse(StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        CONTENT_URI = uri;
    }

    private final void handleReport(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.routemonitor.sdk_impl.DeeplinkEventProvider", "com.ss.android.ugc.aweme.routemonitor.sdk_impl.DeeplinkEventProvider", "handleReport", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static String com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(DeeplinkEventProvider deeplinkEventProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, deeplinkEventProvider.getClass().getCanonicalName());
        return deeplinkEventProvider.com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__getType$___twin___(uri);
    }

    public Uri com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (contentValues != null) {
            String asString = contentValues.getAsString("eventName");
            String asString2 = contentValues.getAsString("eventData");
            if (asString2 == null) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(asString2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.sdk.DeeplinkEventProvider", "com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            Intrinsics.checkNotNull(asString);
            handleReport(asString, jSONObject);
            return uri;
        }
        return uri;
    }

    public static Uri com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(DeeplinkEventProvider deeplinkEventProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, deeplinkEventProvider.getClass().getCanonicalName());
        deeplinkEventProvider.com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__insert$___twin___(uri, contentValues);
        return uri;
    }

    public static int com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(DeeplinkEventProvider deeplinkEventProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, deeplinkEventProvider.getClass().getCanonicalName());
        return deeplinkEventProvider.com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(DeeplinkEventProvider deeplinkEventProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, deeplinkEventProvider.getClass().getCanonicalName());
        return deeplinkEventProvider.com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(DeeplinkEventProvider deeplinkEventProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, deeplinkEventProvider.getClass().getCanonicalName());
        return deeplinkEventProvider.com_ss_android_ugc_aweme_routemonitor_sdk_impl_DeeplinkEventProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
