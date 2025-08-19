package com.huawei.hms.support.api.push;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;

/* loaded from: classes3.dex */
public class PushProvider extends ContentProvider {
    public int com_huawei_hms_support_api_push_PushProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri com_huawei_hms_support_api_push_PushProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_huawei_hms_support_api_push_PushProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_huawei_hms_support_api_push_PushProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public String com_huawei_hms_support_api_push_PushProvider__getType$___twin___(Uri uri) {
        if (uri != null && uri.toString().endsWith(".xml")) {
            return "xml";
        }
        return null;
    }

    public static String com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(PushProvider pushProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, pushProvider.getClass().getCanonicalName());
        return pushProvider.com_huawei_hms_support_api_push_PushProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        HMSLog.i("PushProvider", "use sdk PushProvider openFile");
        if ("xml".equals(getType(uri))) {
            if (Build.VERSION.SDK_INT >= 24) {
                StringBuilder sb = new StringBuilder();
                Context context = getContext();
                Objects.requireNonNull(context);
                sb.append(context.createDeviceProtectedStorageContext().getDataDir());
                sb.append("/shared_prefs/push_notify_flag.xml");
                File file = new File(sb.toString());
                if (file.exists()) {
                    return ParcelFileDescriptor.open(file, 268435456);
                }
                File file2 = new File(getContext().getDataDir() + "/shared_prefs/push_notify_flag.xml");
                if (file2.exists()) {
                    return ParcelFileDescriptor.open(file2, 268435456);
                }
            } else {
                String str2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(getContext()) + "";
                if (!TextUtils.isEmpty(str2)) {
                    File file3 = new File(str2.substring(0, str2.length() - 6) + "/shared_prefs/push_notify_flag.xml");
                    if (file3.exists()) {
                        return ParcelFileDescriptor.open(file3, 268435456);
                    }
                }
            }
            throw new FileNotFoundException(uri.getPath());
        }
        HMSLog.w("PushProvider", "Incorrect file uri");
        throw new FileNotFoundException(uri.getPath());
    }

    public static Uri com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(PushProvider pushProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, pushProvider.getClass().getCanonicalName());
        return pushProvider.com_huawei_hms_support_api_push_PushProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(PushProvider pushProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, pushProvider.getClass().getCanonicalName());
        return pushProvider.com_huawei_hms_support_api_push_PushProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(PushProvider pushProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, pushProvider.getClass().getCanonicalName());
        return pushProvider.com_huawei_hms_support_api_push_PushProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_huawei_hms_support_api_push_PushProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(PushProvider pushProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, pushProvider.getClass().getCanonicalName());
        return pushProvider.com_huawei_hms_support_api_push_PushProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
