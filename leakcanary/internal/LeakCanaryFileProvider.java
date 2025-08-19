package leakcanary.internal;

import X.C459480HtH;
import X.InterfaceC638102Ue;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public final class LeakCanaryFileProvider extends ContentProvider {
    public InterfaceC638102Ue mStrategy;
    public static final C459480HtH Companion = new C459480HtH();
    public static final String[] COLUMNS = {"_display_name", "_size"};
    public static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    public static final String TAG_ROOT_PATH = "root-path";
    public static final String TAG_FILES_PATH = "files-path";
    public static final String TAG_CACHE_PATH = "cache-path";
    public static final String TAG_EXTERNAL = "external-path";
    public static final String TAG_EXTERNAL_FILES = "external-files-path";
    public static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    public static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    public static final String ATTR_NAME = "name";
    public static final String ATTR_PATH = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH;
    public static final File DEVICE_ROOT = new File("/");
    public static final HashMap<String, InterfaceC638102Ue> sCache = new HashMap<>();

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public String leakcanary_internal_LeakCanaryFileProvider__getType$___twin___(Uri uri) {
        InterfaceC638102Ue interfaceC638102Ue = this.mStrategy;
        if (interfaceC638102Ue == null) {
            Intrinsics.throwNpe();
        }
        File fileLIZ = interfaceC638102Ue.LIZ(uri);
        String name = fileLIZ.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0) {
            String name2 = fileLIZ.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "file.name");
            String strSubstring = name2.substring(iLastIndexOf$default + 1);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring);
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
            return "application/octet-stream";
        }
        return "application/octet-stream";
    }

    public Uri leakcanary_internal_LeakCanaryFileProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public static String leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(LeakCanaryFileProvider leakCanaryFileProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, leakCanaryFileProvider.getClass().getCanonicalName());
        return leakCanaryFileProvider.leakcanary_internal_LeakCanaryFileProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        int i;
        InterfaceC638102Ue interfaceC638102Ue = this.mStrategy;
        if (interfaceC638102Ue == null) {
            Intrinsics.throwNpe();
        }
        File fileLIZ = interfaceC638102Ue.LIZ(uri);
        Companion.getClass();
        if (Intrinsics.areEqual("r", str)) {
            i = 268435456;
        } else if (!Intrinsics.areEqual("w", str) && !Intrinsics.areEqual("wt", str)) {
            if (Intrinsics.areEqual("wa", str)) {
                i = 704643072;
            } else if (Intrinsics.areEqual("rw", str)) {
                i = 939524096;
            } else if (Intrinsics.areEqual("rwt", str)) {
                i = 1006632960;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid mode: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            i = 738197504;
        }
        return ParcelFileDescriptor.open(fileLIZ, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, X.02Ud, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, X.02Ue] */
    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (!providerInfo.exported) {
            if (providerInfo.grantUriPermissions) {
                C459480HtH c459480HtH = Companion;
                String str = providerInfo.authority;
                Intrinsics.checkExpressionValueIsNotNull(str, "info.authority");
                c459480HtH.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                HashMap<String, InterfaceC638102Ue> map = sCache;
                synchronized (map) {
                    ?? r0 = (InterfaceC638102Ue) map.get(str);
                    objectRef.element = r0;
                    if (r0 == 0) {
                        try {
                            try {
                                ?? LIZ = C459480HtH.LIZ(context, str);
                                objectRef.element = LIZ;
                                map.put(str, LIZ);
                            } catch (IOException e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Failed to parse ");
                                sb.append(META_DATA_FILE_PROVIDER_PATHS);
                                sb.append(" meta-data");
                                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
                            }
                        } catch (XmlPullParserException e2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Failed to parse ");
                            sb2.append(META_DATA_FILE_PROVIDER_PATHS);
                            sb2.append(" meta-data");
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2), e2);
                        }
                    }
                }
                this.mStrategy = (InterfaceC638102Ue) objectRef.element;
                return;
            }
            throw new SecurityException("Provider must grant uri permissions");
        }
        throw new SecurityException("Provider must not be exported");
    }

    public int leakcanary_internal_LeakCanaryFileProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        InterfaceC638102Ue interfaceC638102Ue = this.mStrategy;
        if (interfaceC638102Ue == null) {
            Intrinsics.throwNpe();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(interfaceC638102Ue.LIZ(uri)) ? 1 : 0;
    }

    public static Uri leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(LeakCanaryFileProvider leakCanaryFileProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, leakCanaryFileProvider.getClass().getCanonicalName());
        return leakCanaryFileProvider.leakcanary_internal_LeakCanaryFileProvider__insert$___twin___(uri, contentValues);
    }

    public int leakcanary_internal_LeakCanaryFileProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public static int leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(LeakCanaryFileProvider leakCanaryFileProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, leakCanaryFileProvider.getClass().getCanonicalName());
        return leakCanaryFileProvider.leakcanary_internal_LeakCanaryFileProvider__delete$___twin___(uri, str, strArr);
    }

    public static int leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(LeakCanaryFileProvider leakCanaryFileProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, leakCanaryFileProvider.getClass().getCanonicalName());
        return leakCanaryFileProvider.leakcanary_internal_LeakCanaryFileProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor leakcanary_internal_LeakCanaryFileProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        if (strArr == null) {
            strArr = COLUMNS;
        }
        InterfaceC638102Ue interfaceC638102Ue = this.mStrategy;
        if (interfaceC638102Ue == null) {
            Intrinsics.throwNpe();
        }
        File fileLIZ = interfaceC638102Ue.LIZ(uri);
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if (Intrinsics.areEqual("_display_name", str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileLIZ.getName();
            } else if (Intrinsics.areEqual("_size", str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileLIZ.length());
            }
            i2 = i;
        }
        C459480HtH c459480HtH = Companion;
        c459480HtH.getClass();
        String[] strArr4 = new String[i2];
        System.arraycopy(strArr3, 0, strArr4, 0, i2);
        c459480HtH.getClass();
        Object[] objArr2 = new Object[i2];
        System.arraycopy(objArr, 0, objArr2, 0, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    public static Cursor leakcanary_internal_LeakCanaryFileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(LeakCanaryFileProvider leakCanaryFileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, leakCanaryFileProvider.getClass().getCanonicalName());
        return leakCanaryFileProvider.leakcanary_internal_LeakCanaryFileProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
