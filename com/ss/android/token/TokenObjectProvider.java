package com.ss.android.token;

import X.C0HC9;
import X.C0HHC;
import X.C0VRX;
import X.C0VYC;
import X.C0VZ8;
import X.C443400HKd;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class TokenObjectProvider extends ContentProvider {
    public String authority;
    public volatile boolean hasInit;
    public UriMatcher uriMatcher;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public String com_ss_android_token_TokenObjectProvider__getType$___twin___(Uri uri) {
        init(getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(this.authority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static String getAuthority(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return null;
        }
        try {
            ProviderInfo providerInfo = context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), TokenObjectProvider.class.getName()), 128);
            if (providerInfo != null) {
                String str = providerInfo.authority;
                if (!TextUtils.isEmpty(str)) {
                    C0VYC.LIZ("TokenObjectProvider", "set authority at getting ProviderInfo");
                    return str;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenObjectProvider", "getAuthority", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e);
        }
        C0VYC.LIZ("TokenObjectProvider", "set authority at making");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".TokenObjectProvider");
        return StringBuilderCache.release(sb);
    }

    private boolean init(Context context) {
        if (this.hasInit) {
            return true;
        }
        if (!TTTokenManager.LIZ) {
            return false;
        }
        synchronized (this) {
            if (this.hasInit) {
                return true;
            }
            if (TextUtils.isEmpty(this.authority)) {
                this.authority = getAuthority(context);
            }
            if (TextUtils.isEmpty(this.authority)) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("authority=");
            sb.append(this.authority);
            C0VYC.LIZ("TokenObjectProvider", StringBuilderCache.release(sb));
            UriMatcher uriMatcher = new UriMatcher(-1);
            this.uriMatcher = uriMatcher;
            uriMatcher.addURI(this.authority, "get_token_object", 1);
            this.uriMatcher.addURI(this.authority, "set_token_object", 2);
            this.uriMatcher.addURI(this.authority, "save_last_token", 3);
            this.uriMatcher.addURI(this.authority, "get_last_same_user_token", 4);
            this.uriMatcher.addURI(this.authority, "clear_last_token", 5);
            this.hasInit = true;
            return this.hasInit;
        }
    }

    public Uri com_ss_android_token_TokenObjectProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        init(getContext());
        return null;
    }

    public static String com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(TokenObjectProvider tokenObjectProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, tokenObjectProvider.getClass().getCanonicalName());
        return tokenObjectProvider.com_ss_android_token_TokenObjectProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (providerInfo != null) {
            C0VYC.LIZ("TokenObjectProvider", "set authority at attachInfo");
            this.authority = providerInfo.authority;
        }
        super.attachInfo(context, providerInfo);
    }

    public int com_ss_android_token_TokenObjectProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        init(getContext());
        return 0;
    }

    public static Uri com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(TokenObjectProvider tokenObjectProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, tokenObjectProvider.getClass().getCanonicalName());
        return tokenObjectProvider.com_ss_android_token_TokenObjectProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(TokenObjectProvider tokenObjectProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, tokenObjectProvider.getClass().getCanonicalName());
        return tokenObjectProvider.com_ss_android_token_TokenObjectProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_ss_android_token_TokenObjectProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) throws JSONException {
        C0VZ8 c0vz8LJII;
        C443400HKd c443400HKd;
        if (!init(getContext())) {
            return 0;
        }
        int iMatch = this.uriMatcher.match(uri);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update, code=");
        sb.append(iMatch);
        C0VYC.LIZ("TokenObjectProvider", StringBuilderCache.release(sb));
        if (iMatch == 2) {
            C0VZ8 c0vz8LJII2 = C0VZ8.LJII();
            if (c0vz8LJII2 != null) {
                C443400HKd c443400HKdLJIIL = c0vz8LJII2.LJIIL();
                String str2 = "";
                if (uri != null) {
                    String queryParameter = uri.getQueryParameter("token");
                    String queryParameter2 = uri.getQueryParameter("ts_sign");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (queryParameter2 != null) {
                        str2 = queryParameter2;
                    }
                    c443400HKd = new C443400HKd(queryParameter, str2);
                } else {
                    c443400HKd = new C443400HKd("", "");
                }
                c0vz8LJII2.LJJII(c443400HKd);
                TTTokenMonitor.LIZIZ("sub_thread", c443400HKdLJIIL.LIZ);
            }
        } else if (iMatch == 3) {
            C0VZ8 c0vz8LJII3 = C0VZ8.LJII();
            if (c0vz8LJII3 != null) {
                c0vz8LJII3.LJJ();
                return 0;
            }
        } else if (iMatch == 5 && (c0vz8LJII = C0VZ8.LJII()) != null) {
            C0VRX.LIZ();
            if (C0VRX.LJIILLIIL) {
                c0vz8LJII.LJIIZILJ("clearLastToken", true);
                if (C0VZ8.M) {
                    synchronized (c0vz8LJII.e) {
                        C0VYC.LIZ("TokenFactory", "clear last token");
                        c0vz8LJII.g = "";
                        C0HC9 c0hc9LIZ = c0vz8LJII.LJIIJ().LIZ();
                        c0hc9LIZ.LIZIZ("x-tt-token-last", "");
                        c0hc9LIZ.LIZ();
                    }
                    return 0;
                }
                C0HHC c0hhc = c0vz8LJII.v;
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(c0hhc.LIZ.getContentResolver(), c0hhc.LIZ("clear_last_token", null), new ContentValues(), null, null);
                return 0;
            }
        }
        return 0;
    }

    public static int com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(TokenObjectProvider tokenObjectProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, tokenObjectProvider.getClass().getCanonicalName());
        return tokenObjectProvider.com_ss_android_token_TokenObjectProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_ss_android_token_TokenObjectProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C0VZ8 c0vz8LJII;
        if (!init(getContext())) {
            return null;
        }
        int iMatch = this.uriMatcher.match(uri);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query, code=");
        sb.append(iMatch);
        C0VYC.LIZ("TokenObjectProvider", StringBuilderCache.release(sb));
        if (iMatch == 1) {
            C0VZ8 c0vz8LJII2 = C0VZ8.LJII();
            if (c0vz8LJII2 != null) {
                C443400HKd c443400HKdLJIIL = c0vz8LJII2.LJIIL();
                c443400HKdLJIIL.getClass();
                MatrixCursor matrixCursor = new MatrixCursor(new String[]{"token", "ts_sign"});
                matrixCursor.newRow().add(c443400HKdLJIIL.LIZ).add(c443400HKdLJIIL.LIZIZ);
                return matrixCursor;
            }
        } else if (iMatch == 4 && (c0vz8LJII = C0VZ8.LJII()) != null) {
            String strLJIIIIZZ = c0vz8LJII.LJIIIIZZ();
            try {
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"last_token"});
                matrixCursor2.newRow().add(strLJIIIIZZ);
                return matrixCursor2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenObjectProvider", "com_ss_android_token_TokenObjectProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
            }
        }
        return null;
    }

    public static Cursor com_ss_android_token_TokenObjectProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(TokenObjectProvider tokenObjectProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, tokenObjectProvider.getClass().getCanonicalName());
        return tokenObjectProvider.com_ss_android_token_TokenObjectProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
