package com.ss.android.account.share.data.write.provider;

import X.C443370HKa;
import X.C443380HKb;
import X.C443390HKc;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.share.data.write.SecShareDataWriteManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class SecShareDataProvider extends ContentProvider {
    public static final C443370HKa Companion = new Object() { // from class: X.0HKa
    };
    public static final UriMatcher mUriMatcher = new UriMatcher(-1);
    public C443390HKc secShareDataLocalSp;

    public int com_ss_android_account_share_data_write_provider_SecShareDataProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public int com_ss_android_account_share_data_write_provider_SecShareDataProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public synchronized Uri insert(Uri uri, ContentValues contentValues) {
        com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
        return uri;
    }

    @Override // android.content.ContentProvider
    public synchronized Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        this.secShareDataLocalSp = C443380HKb.LIZ(context);
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        UriMatcher uriMatcher = mUriMatcher;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(".SecShareProviderAuthority");
        uriMatcher.addURI(StringBuilderCache.release(sb), "sec_share/*", 2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(packageName);
        sb2.append(".SecShareProviderAuthority");
        uriMatcher.addURI(StringBuilderCache.release(sb2), "sec_share_file/*", 3);
        return true;
    }

    public String com_ss_android_account_share_data_write_provider_SecShareDataProvider__getType$___twin___(Uri uri) {
        int iLastIndexOf$default;
        int iMatch = mUriMatcher.match(uri);
        if (iMatch != 2) {
            if (iMatch != 3) {
                return null;
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) lastPathSegment, '.', 0, false, 6, (Object) null)) >= 0) {
                String lastPathSegment2 = uri.getLastPathSegment();
                if (lastPathSegment2 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(lastPathSegment2, "uri.lastPathSegment!!");
                String strSubstring = lastPathSegment2.substring(iLastIndexOf$default + 1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring);
                if (mimeTypeFromExtension != null) {
                    return mimeTypeFromExtension;
                }
                return "application/octet-stream";
            }
            return "application/octet-stream";
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(".SecShareProviderAuthority");
        return StringBuilderCache.release(sb);
    }

    public synchronized Uri com_ss_android_account_share_data_write_provider_SecShareDataProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return uri;
    }

    public static String com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(SecShareDataProvider secShareDataProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, secShareDataProvider.getClass().getCanonicalName());
        return secShareDataProvider.com_ss_android_account_share_data_write_provider_SecShareDataProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        boolean z;
        File file;
        SecShareDataWriteManager secShareDataWriteManager = SecShareDataWriteManager.LJFF;
        String callingPackage = getCallingPackage();
        secShareDataWriteManager.getClass();
        if (SecShareDataWriteManager.LIZ(callingPackage) && mUriMatcher.match(uri) == 3 && getContext() != null) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null && lastPathSegment.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Context context = getContext();
                if (context == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
                String lastPathSegment2 = uri.getLastPathSegment();
                if (lastPathSegment2 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(lastPathSegment2, "uri.lastPathSegment!!");
                try {
                    File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "sec_share_data_file");
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file = new File(file2, lastPathSegment2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ac.sha.dat.SecShareFileHelper", "getFileByFileName", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    file = null;
                }
                if (file != null && file.exists() && file.isFile()) {
                    return ParcelFileDescriptor.open(file, 268435456);
                }
            }
        }
        return null;
    }

    public static Uri com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(SecShareDataProvider secShareDataProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, secShareDataProvider.getClass().getCanonicalName());
        secShareDataProvider.com_ss_android_account_share_data_write_provider_SecShareDataProvider__insert$___twin___(uri, contentValues);
        return uri;
    }

    public static int com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(SecShareDataProvider secShareDataProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, secShareDataProvider.getClass().getCanonicalName());
        return secShareDataProvider.com_ss_android_account_share_data_write_provider_SecShareDataProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(SecShareDataProvider secShareDataProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, secShareDataProvider.getClass().getCanonicalName());
        return secShareDataProvider.com_ss_android_account_share_data_write_provider_SecShareDataProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public synchronized Cursor com_ss_android_account_share_data_write_provider_SecShareDataProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String string;
        MatrixCursor matrixCursor;
        SecShareDataWriteManager secShareDataWriteManager = SecShareDataWriteManager.LJFF;
        String callingPackage = getCallingPackage();
        secShareDataWriteManager.getClass();
        MatrixCursor matrixCursor2 = null;
        if (!SecShareDataWriteManager.LIZ(callingPackage)) {
            return null;
        }
        if (mUriMatcher.match(uri) != 2) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        int size = pathSegments.size();
        if (size <= 0) {
            return null;
        }
        String str3 = pathSegments.get(size - 1);
        Intrinsics.checkExpressionValueIsNotNull(str3, "pathSegments[size - 1]");
        String str4 = str3;
        try {
            C443390HKc c443390HKc = this.secShareDataLocalSp;
            if (c443390HKc == null) {
                Intrinsics.throwNpe();
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(c443390HKc.LIZ, "account_sec_share_data", 0);
            Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            string = sharedPreferences.getString(str4, "");
            matrixCursor = new MatrixCursor(new String[]{str4});
        } catch (Exception e) {
            e = e;
        }
        try {
            matrixCursor.newRow().add(str4, string);
            return matrixCursor;
        } catch (Exception e2) {
            e = e2;
            matrixCursor2 = matrixCursor;
            CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.write.pro4.SecShareDataProvider", "com_ss_android_account_share_data_write_provider_SecShareDataProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return matrixCursor2;
        }
    }

    public static Cursor com_ss_android_account_share_data_write_provider_SecShareDataProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(SecShareDataProvider secShareDataProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, secShareDataProvider.getClass().getCanonicalName());
        return secShareDataProvider.com_ss_android_account_share_data_write_provider_SecShareDataProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
