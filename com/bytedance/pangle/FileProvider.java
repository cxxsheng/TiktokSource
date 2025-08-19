package com.bytedance.pangle;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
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
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class FileProvider extends ContentProvider {
    public static final String[] a = {"_display_name", "_size"};
    public static final File b = new File("/");
    public static a c;

    /* loaded from: classes.dex */
    public interface a {
        Uri a(File file);

        File a(Uri uri);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static Uri getUriForFile(File file) {
        return c.a(file);
    }

    /* loaded from: classes.dex */
    public static class b implements a {
        public final HashMap<String, File> a = new HashMap<>();
        public final String b;

        public b(String str) {
            this.b = str;
        }

        @Override // com.bytedance.pangle.FileProvider.a
        public final File a(Uri uri) throws IOException {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.a.get(strDecode);
            if (file != null) {
                File file2 = new File(file, strDecode2);
                try {
                    File canonicalFile = file2.getCanonicalFile();
                    if (canonicalFile.getPath().startsWith(file.getPath())) {
                        return canonicalFile;
                    }
                    throw new SecurityException("Resolved path jumped beyond configured root");
                } catch (IOException unused) {
                    throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(file2)));
                }
            }
            throw new IllegalArgumentException("Unable to find configured root for ".concat(String.valueOf(uri)));
        }

        @Override // com.bytedance.pangle.FileProvider.a
        public final Uri a(File file) throws IOException {
            String strSubstring;
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.a.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry != null) {
                    String path2 = entry.getValue().getPath();
                    if (path2.endsWith("/")) {
                        strSubstring = canonicalPath.substring(path2.length());
                    } else {
                        strSubstring = canonicalPath.substring(path2.length() + 1);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Uri.encode(entry.getKey()));
                    sb.append('/');
                    sb.append(Uri.encode(strSubstring, "/"));
                    return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(this.b).encodedPath(StringBuilderCache.release(sb)).build();
                }
                throw new IllegalArgumentException("Failed to find configured root that contains ".concat(String.valueOf(canonicalPath)));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(file)));
            }
        }
    }

    public String com_bytedance_pangle_FileProvider__getType$___twin___(Uri uri) {
        File fileA = c.a(uri);
        int iLastIndexOf = fileA.getName().lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileA.getName().substring(iLastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
            return "application/octet-stream";
        }
        return "application/octet-stream";
    }

    public Uri com_bytedance_pangle_FileProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public static File a(File file, String... strArr) {
        String str = strArr[0];
        if (str != null) {
            return new File(file, str);
        }
        return file;
    }

    public static String com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(FileProvider fileProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.com_bytedance_pangle_FileProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        boolean z;
        super.attachInfo(context, providerInfo);
        try {
            z = context.getResources().getBoolean(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "pangle_close_strategy_check", "bool", context.getPackageName()));
        } catch (Throwable unused) {
            z = false;
        }
        ZeusLogger.d("FileProvider", "attachInfo closeStrategyCheck:".concat(String.valueOf(z)));
        if (!providerInfo.exported) {
            if (providerInfo.grantUriPermissions) {
                if (c != null && !z) {
                    throw new SecurityException("仅允许定义一个FileProvider");
                }
                c = new b(providerInfo.authority);
                return;
            }
            throw new SecurityException("Provider must grant uri permissions");
        }
        throw new SecurityException("Provider must not be exported");
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        int i;
        File fileA = c.a(uri);
        if ("r".equals(str)) {
            i = 268435456;
        } else if (!"w".equals(str) && !"wt".equals(str)) {
            if ("wa".equals(str)) {
                i = 704643072;
            } else if ("rw".equals(str)) {
                i = 939524096;
            } else if ("rwt".equals(str)) {
                i = 1006632960;
            } else {
                throw new IllegalArgumentException("Invalid mode: ".concat(String.valueOf(str)));
            }
        } else {
            i = 738197504;
        }
        return ParcelFileDescriptor.open(fileA, i);
    }

    public static void a(Plugin plugin, XmlResourceParser xmlResourceParser) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        try {
            try {
                String str = plugin.mPkgName;
                Context contextWrapperContext = ZeusTransformUtils.wrapperContext(Zeus.getAppApplication(), plugin.mPkgName);
                b bVar = (b) c;
                while (true) {
                    int next = xmlResourceParser.next();
                    if (next != 1) {
                        if (next == 2) {
                            String name = xmlResourceParser.getName();
                            String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
                            String attributeValue2 = xmlResourceParser.getAttributeValue(null, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                            if ("root-path".equals(name)) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = b;
                            } else if ("files-path".equals(name)) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextWrapperContext);
                            } else if ("cache-path".equals(name)) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextWrapperContext);
                            } else if ("external-files-path".equals(name)) {
                                File[] externalFilesDirs = contextWrapperContext.getExternalFilesDirs(null);
                                if (externalFilesDirs.length > 0) {
                                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalFilesDirs[0];
                                } else {
                                    continue;
                                }
                            } else if ("external-cache-path".equals(name)) {
                                File[] externalCacheDirs = contextWrapperContext.getExternalCacheDirs();
                                if (externalCacheDirs.length > 0) {
                                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalCacheDirs[0];
                                } else {
                                    continue;
                                }
                            } else if ("external-media-path".equals(name)) {
                                File[] externalMediaDirs = contextWrapperContext.getExternalMediaDirs();
                                if (externalMediaDirs.length > 0) {
                                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalMediaDirs[0];
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("_");
                                sb.append(attributeValue);
                                String strRelease = StringBuilderCache.release(sb);
                                File fileA = a(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, attributeValue2);
                                if (!TextUtils.isEmpty(strRelease)) {
                                    try {
                                        bVar.a.put(strRelease, fileA.getCanonicalFile());
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.pan24.FileProvider", "a", "java/io/IOException", ProfileManager.VERSION);
                                        throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(fileA)), e);
                                    }
                                } else {
                                    throw new IllegalArgumentException("Name must not be empty");
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        return;
                    }
                }
            } catch (XmlPullParserException e2) {
                e = e2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (IOException e3) {
            e = e3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public int com_bytedance_pangle_FileProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c.a(uri))) {
            return 1;
        }
        return 0;
    }

    public static Uri com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(FileProvider fileProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.com_bytedance_pangle_FileProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_pangle_FileProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public static int com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(FileProvider fileProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.com_bytedance_pangle_FileProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(FileProvider fileProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.com_bytedance_pangle_FileProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_pangle_FileProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileA = c.a(uri);
        if (strArr == null) {
            strArr = a;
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
        String[] strArr4 = new String[i2];
        System.arraycopy(strArr3, 0, strArr4, 0, i2);
        Object[] objArr2 = new Object[i2];
        System.arraycopy(objArr, 0, objArr2, 0, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    public static Cursor com_bytedance_pangle_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(FileProvider fileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.com_bytedance_pangle_FileProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
