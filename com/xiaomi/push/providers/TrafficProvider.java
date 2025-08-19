package com.xiaomi.push.providers;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.fy;

/* loaded from: classes3.dex */
public class TrafficProvider extends ContentProvider {
    public static final UriMatcher a;

    /* renamed from: a, reason: collision with other field name */
    public static final Uri f948a = Uri.parse("content://com.xiaomi.push.providers.TrafficProvider/traffic");

    /* renamed from: a, reason: collision with other field name */
    public SQLiteOpenHelper f949a;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    public int com_xiaomi_push_providers_TrafficProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri com_xiaomi_push_providers_TrafficProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f949a = new a(getContext());
        return true;
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        a = uriMatcher;
        uriMatcher.addURI("com.xiaomi.push.providers.TrafficProvider", "traffic", 1);
        uriMatcher.addURI("com.xiaomi.push.providers.TrafficProvider", "update_imsi", 2);
    }

    public String com_xiaomi_push_providers_TrafficProvider__getType$___twin___(Uri uri) {
        if (a.match(uri) == 1) {
            return "vnd.android.cursor.dir/vnd.xiaomi.push.traffic";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown URI ");
        sb.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static String com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(TrafficProvider trafficProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, trafficProvider.getClass().getCanonicalName());
        return trafficProvider.com_xiaomi_push_providers_TrafficProvider__getType$___twin___(uri);
    }

    public static Uri com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(TrafficProvider trafficProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, trafficProvider.getClass().getCanonicalName());
        return trafficProvider.com_xiaomi_push_providers_TrafficProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(TrafficProvider trafficProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, trafficProvider.getClass().getCanonicalName());
        return trafficProvider.com_xiaomi_push_providers_TrafficProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_xiaomi_push_providers_TrafficProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (a.match(uri) == 2 && contentValues != null && contentValues.containsKey("imsi")) {
            fy.m1522a(contentValues.getAsString("imsi"));
            return 0;
        }
        return 0;
    }

    public static int com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(TrafficProvider trafficProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, trafficProvider.getClass().getCanonicalName());
        return trafficProvider.com_xiaomi_push_providers_TrafficProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_xiaomi_push_providers_TrafficProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery;
        synchronized (a.f950a) {
            if (a.match(uri) == 1) {
                cursorQuery = this.f949a.getReadableDatabase().query("traffic", strArr, str, strArr2, null, null, str2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown URI ");
                sb.append(uri);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return cursorQuery;
    }

    public static Cursor com_xiaomi_push_providers_TrafficProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(TrafficProvider trafficProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, trafficProvider.getClass().getCanonicalName());
        return trafficProvider.com_xiaomi_push_providers_TrafficProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
