package com.bytedance.android.sdk.bdticketguard;

import X.C0HCC;
import X.C804610Vaa;
import X.C804620Vab;
import X.C804630Vac;
import X.C812800Vnn;
import X.C812910Vny;
import X.C813060VoD;
import X.InterfaceC812750Vni;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class TicketGuardProvider extends ContentProvider {
    public String authority;
    public volatile boolean hasInit;
    public MainTicketGuardManager mainManager;
    public UriMatcher uriMatcher;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (!C804630Vac.LIZ(C804610Vaa.LIZ.LIZIZ)) {
            C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, 0L, System.currentTimeMillis(), 0L, 0L, 0L, 0L, 253);
            return true;
        }
        return true;
    }

    public final void tryInit$bd_ticket_guard_core_release() {
        if (this.mainManager == null) {
            TicketGuardManager ticketGuardManager = C812800Vnn.LIZ;
            if (!(ticketGuardManager instanceof MainTicketGuardManager)) {
                ticketGuardManager = null;
            }
            this.mainManager = (MainTicketGuardManager) ticketGuardManager;
        }
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        this.authority = C0HCC.LIZ(getContext());
        UriMatcher uriMatcher = new UriMatcher(-1);
        String str = this.authority;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str, "query_csr", 101);
        String str2 = this.authority;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str2, "query_client_cert", 102);
        String str3 = this.authority;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str3, "query_server_cert", 103);
        String str4 = this.authority;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str4, "ticket_data", 104);
        String str5 = this.authority;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str5, "sign", 105);
        String str6 = this.authority;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str6, "encrypt", 106);
        String str7 = this.authority;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str7, "decrypt", 107);
        String str8 = this.authority;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str8, "delta_public_key", 108);
        String str9 = this.authority;
        if (str9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str9, "query_ree_public_key", 109);
        String str10 = this.authority;
        if (str10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str10, "query_tee_create_log", 111);
        String str11 = this.authority;
        if (str11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str11, "query_ree_create_log", 112);
        String str12 = this.authority;
        if (str12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str12, "QUERY_TEE_EVER_FAIL", 113);
        String str13 = this.authority;
        if (str13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str13, "QUERY_TEE_PUB", 114);
        String str14 = this.authority;
        if (str14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str14, "query_load", 115);
        String str15 = this.authority;
        if (str15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str15, "update_ticket_data", CameraPositionSearchWaitTime.DEFAULT);
        String str16 = this.authority;
        if (str16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str16, "update_cert", 201);
        String str17 = this.authority;
        if (str17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str17, "clear_server_cert", 202);
        String str18 = this.authority;
        if (str18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str18, "update_tee_ever_fail", 203);
        String str19 = this.authority;
        if (str19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        uriMatcher.addURI(str19, "ree_hmac", 204);
        this.uriMatcher = uriMatcher;
    }

    public String com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__getType$___twin___(Uri uri) {
        tryInit$bd_ticket_guard_core_release();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        String str = this.authority;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        sb.append(str);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public Uri com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    public static String com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(TicketGuardProvider ticketGuardProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, ticketGuardProvider.getClass().getCanonicalName());
        return ticketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__getType$___twin___(uri);
    }

    public int com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    public static Uri com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(TicketGuardProvider ticketGuardProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, ticketGuardProvider.getClass().getCanonicalName());
        return ticketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__insert$___twin___(uri, contentValues);
    }

    public final void notifyInitChange(String str, String str2, InterfaceC812750Vni interfaceC812750Vni) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        String str3 = this.authority;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authority");
        }
        sb.append(str3);
        sb.append("/load_result");
        Uri uriBuild = Uri.parse(StringBuilderCache.release(sb)).buildUpon().appendQueryParameter("id", str).appendQueryParameter("type", str2).appendQueryParameter("result", String.valueOf(interfaceC812750Vni.LIZ())).build();
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        context.getContentResolver().notifyChange(uriBuild, null);
    }

    public static int com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(TicketGuardProvider ticketGuardProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, ticketGuardProvider.getClass().getCanonicalName());
        return ticketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__delete$___twin___(uri, str, strArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public int com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) throws JSONException {
        MainTicketGuardManager mainTicketGuardManager;
        tryInit$bd_ticket_guard_core_release();
        UriMatcher uriMatcher = this.uriMatcher;
        if (uriMatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uriMatcher");
        }
        switch (uriMatcher.match(uri)) {
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                C812910Vny.LIZ("TicketGuardProvider", "update, ticket data");
                String queryParameter = uri.getQueryParameter("type");
                String queryParameter2 = uri.getQueryParameter("ticket");
                String queryParameter3 = uri.getQueryParameter("ts_sign");
                String queryParameter4 = uri.getQueryParameter("ts_sign_ree");
                String queryParameter5 = uri.getQueryParameter("cert");
                if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0 && (((queryParameter3 != null && queryParameter3.length() != 0) || (queryParameter4 != null && queryParameter4.length() != 0)) && (mainTicketGuardManager = this.mainManager) != null)) {
                    mainTicketGuardManager.LJJIJIL(new C813060VoD(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5));
                    return 0;
                }
                return 0;
            case 201:
                C812910Vny.LIZ("TicketGuardProvider", "update cert");
                String queryParameter6 = uri.getQueryParameter("client_cert");
                String queryParameter7 = uri.getQueryParameter("server_cert");
                MainTicketGuardManager mainTicketGuardManager2 = this.mainManager;
                if (mainTicketGuardManager2 != null) {
                    mainTicketGuardManager2.LJIIJJI(queryParameter6, queryParameter7);
                    return 0;
                }
                return 0;
            case 202:
                C812910Vny.LIZ("TicketGuardProvider", "clear server cert");
                MainTicketGuardManager mainTicketGuardManager3 = this.mainManager;
                if (mainTicketGuardManager3 != null) {
                    mainTicketGuardManager3.LIZIZ();
                    return 0;
                }
                return 0;
            case 203:
                C812910Vny.LIZ("TicketGuardProvider", "update tee ever fail");
                String queryParameter8 = uri.getQueryParameter("tee_fail_reason");
                if (queryParameter8 == null) {
                    queryParameter8 = "";
                }
                MainTicketGuardManager mainTicketGuardManager4 = this.mainManager;
                if (mainTicketGuardManager4 != null) {
                    mainTicketGuardManager4.LJJIJIIJI(queryParameter8);
                    return 0;
                }
                return 0;
            default:
                return 0;
        }
    }

    public static int com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(TicketGuardProvider ticketGuardProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, ticketGuardProvider.getClass().getCanonicalName());
        return ticketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__query$___twin___(android.net.Uri r18, java.lang.String[] r19, java.lang.String r20, java.lang.String[] r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.TicketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__query$___twin___(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    public static Cursor com_bytedance_android_sdk_bdticketguard_TicketGuardProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(TicketGuardProvider ticketGuardProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, ticketGuardProvider.getClass().getCanonicalName());
        return ticketGuardProvider.com_bytedance_android_sdk_bdticketguard_TicketGuardProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
