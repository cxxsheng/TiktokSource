package com.umeng.message.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.amap.api.col.s.cj;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushProviderHelper;
import com.umeng.message.core.UPushSdk;
import com.umeng.message.store.UPushDataStore;
import java.util.Map;

/* loaded from: classes3.dex */
public class MessageProvider extends ContentProvider {
    public final UriMatcher a = new UriMatcher(-1);

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            Context context = getContext();
            UPushSdk.init(context);
            Uri spUri = UPushProviderHelper.getSpUri(context);
            this.a.addURI(spUri.getAuthority(), spUri.getPath(), 2);
            return true;
        } catch (Throwable th) {
            UPLog.e("MsgProvider", "onCreate() ", th.getMessage());
            return true;
        }
    }

    public String com_umeng_message_provider_MessageProvider__getType$___twin___(Uri uri) {
        if (this.a.match(uri) == 2) {
            return "vnd.android.cursor.dir/vnd.umeng.message";
        }
        return null;
    }

    public static String com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MessageProvider messageProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, messageProvider.getClass().getCanonicalName());
        return messageProvider.com_umeng_message_provider_MessageProvider__getType$___twin___(uri);
    }

    public Uri com_umeng_message_provider_MessageProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        try {
        } catch (Throwable th) {
            UPLog.e("MsgProvider", "insert error:", th.getMessage());
        }
        if (this.a.match(uri) != 2 || contentValues == null) {
            return null;
        }
        String asString = contentValues.getAsString(cj.k);
        String asString2 = contentValues.getAsString("v");
        if (!TextUtils.isEmpty(asString)) {
            UPushDataStore.getInstance().putString(asString, asString2);
            return null;
        }
        return null;
    }

    public static Uri com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MessageProvider messageProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, messageProvider.getClass().getCanonicalName());
        return messageProvider.com_umeng_message_provider_MessageProvider__insert$___twin___(uri, contentValues);
    }

    public int com_umeng_message_provider_MessageProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        try {
            if (this.a.match(uri) != 2 || strArr == null || strArr.length == 0) {
                return 0;
            }
            return UPushDataStore.getInstance().remove(strArr);
        } catch (Throwable th) {
            UPLog.e("MsgProvider", "delete ", th.getMessage());
        }
        return 0;
    }

    public static int com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MessageProvider messageProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, messageProvider.getClass().getCanonicalName());
        return messageProvider.com_umeng_message_provider_MessageProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_umeng_message_provider_MessageProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            if (this.a.match(uri) == 2 && contentValues != null && strArr != null && strArr.length != 0) {
                String str2 = strArr[0];
                String asString = contentValues.getAsString("v");
                if (!TextUtils.isEmpty(str2)) {
                    UPushDataStore.getInstance().putString(str2, asString);
                    return 1;
                }
            }
            return 0;
        } catch (Throwable th) {
            UPLog.e("MsgProvider", "update error:", th.getMessage());
        }
        return 0;
    }

    public static int com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MessageProvider messageProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, messageProvider.getClass().getCanonicalName());
        return messageProvider.com_umeng_message_provider_MessageProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_umeng_message_provider_MessageProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            if (this.a.match(uri) == 2) {
                MatrixCursor matrixCursor = new MatrixCursor(new String[]{cj.k, "v"});
                Map<String, ?> all = UPushDataStore.getInstance().getAll();
                if (strArr2 != null && strArr2.length != 0) {
                    for (String str3 : strArr2) {
                        Object obj = all.get(str3);
                        if (obj instanceof String) {
                            matrixCursor.addRow(new Object[]{str3, obj});
                        }
                    }
                    return matrixCursor;
                }
                for (String str4 : all.keySet()) {
                    Object obj2 = all.get(str4);
                    if (obj2 instanceof String) {
                        matrixCursor.addRow(new Object[]{str4, obj2});
                    }
                }
                return matrixCursor;
            }
            return null;
        } catch (Throwable th) {
            UPLog.e("MsgProvider", "query error:", th.getMessage());
            return null;
        }
    }

    public static Cursor com_umeng_message_provider_MessageProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MessageProvider messageProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, messageProvider.getClass().getCanonicalName());
        return messageProvider.com_umeng_message_provider_MessageProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
