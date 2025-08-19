package com.huawei.updatesdk.fileprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import java.io.File;

/* loaded from: classes3.dex */
public class UpdateSdkFileProvider extends ContentProvider {
    public static final String[] COLUMNS = {"_display_name", "_size"};
    public static a mWStrategy;
    public String authority;

    public static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    public static Object[] copyOf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    public static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    public static synchronized a createWiseDistPathStrategy(Context context, String str) {
        if (mWStrategy == null) {
            mWStrategy = new b(str);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) != null) {
                mWStrategy.a("updatesdkapk", buildPath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "/"));
            }
        }
        return mWStrategy;
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        createWiseDistPathStrategy(context, str);
        return mWStrategy.a(file);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("WiseDist Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("WiseDist Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        this.authority = str;
        createWiseDistPathStrategy(context, str);
    }

    public int com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public String com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__getType$___twin___(Uri uri) {
        String mimeTypeFromExtension;
        return (uri == null || TextUtils.isEmpty(uri.toString()) || !uri.toString().endsWith("apk") || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension("apk")) == null) ? "application/octet-stream" : mimeTypeFromExtension;
    }

    public Uri com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public Cursor com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileA = mWStrategy.a(uri);
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileA.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileA.length());
            }
            i2 = i;
        }
        String[] strArrCopyOf = copyOf(strArr3, i2);
        Object[] objArrCopyOf = copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrCopyOf, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    public int com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        if (uri == null || uri.getAuthority() == null || !uri.getAuthority().equals(this.authority)) {
            return null;
        }
        File fileA = mWStrategy.a(uri);
        if (fileA.getName().endsWith("apk")) {
            return ParcelFileDescriptor.open(fileA, 268435456);
        }
        com.huawei.updatesdk.a.a.b.a.a.a.d("UpdateSdkFileProvider", "can not open this file.");
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(UpdateSdkFileProvider updateSdkFileProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, updateSdkFileProvider.getClass().getCanonicalName());
        return updateSdkFileProvider.com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__getType$___twin___(uri);
    }

    public static Uri com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(UpdateSdkFileProvider updateSdkFileProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, updateSdkFileProvider.getClass().getCanonicalName());
        return updateSdkFileProvider.com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(UpdateSdkFileProvider updateSdkFileProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, updateSdkFileProvider.getClass().getCanonicalName());
        return updateSdkFileProvider.com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(UpdateSdkFileProvider updateSdkFileProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, updateSdkFileProvider.getClass().getCanonicalName());
        return updateSdkFileProvider.com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(UpdateSdkFileProvider updateSdkFileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, updateSdkFileProvider.getClass().getCanonicalName());
        return updateSdkFileProvider.com_huawei_updatesdk_fileprovider_UpdateSdkFileProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
