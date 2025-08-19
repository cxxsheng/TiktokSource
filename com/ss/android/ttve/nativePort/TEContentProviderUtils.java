package com.ss.android.ttve.nativePort;

import O.O;
import X.C1765120vvP;
import X.C454840Hln;
import X.C454850Hlo;
import android.app.Application;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.vesdk.VEConfigCenter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class TEContentProviderUtils {
    public static Application _initApplication;
    public static HashMap<String, String> sPathMap = new HashMap<>();
    public static String sMediaStoreVersion = null;

    /* renamed from: com_ss_android_ttve_nativePort_TEContentProviderUtils_-1536124673_android_content_ContentResolver_acquireContentProviderClient, reason: not valid java name */
    public static ContentProviderClient m805x2f011d40(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(240016, contentResolver)) {
            return contentResolver.acquireContentProviderClient(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(240016, contentResolver, objArr)) {
            return contentResolver.acquireContentProviderClient(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1536124673);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (ContentProviderClient) resultPreInvoke.getReturnValue();
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = contentResolver.acquireContentProviderClient(str);
        heliosApiHook.postInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, contentProviderClientAcquireContentProviderClient, extraInfo, true);
        return contentProviderClientAcquireContentProviderClient;
    }

    public static ContentResolver getContentResolver() {
        Application applicationContext = getApplicationContext();
        if (applicationContext != null) {
            return applicationContext.getContentResolver();
        }
        return null;
    }

    public static String getAndroidExternalDir() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Application applicationContext = getApplicationContext();
        if (applicationContext == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null)) == null) {
            return null;
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
    }

    public static Application getApplicationContext() {
        if (_initApplication == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInitialApplication");
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, null);
                declaredField.setAccessible(true);
                _initApplication = (Application) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEContentProviderUtils", "getApplicationContext", "java/lang/Throwable", ProfileManager.VERSION);
                String str = "[getApplicationContext] err: " + th.getMessage();
                if ((C1765120vvP.LIZIZ & 1) != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1765120vvP.LIZ);
                    sb.append("TEContentProviderUtils");
                    TELogcat.Log((byte) 1, StringBuilderCache.release(sb), str);
                }
            }
        }
        return _initApplication;
    }

    public static boolean checkDownloadsDoc(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean checkExternalStorageDoc(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean checkGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean checkMediaDoc(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static String getExtensionFromUri(String str) {
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(getFileTypeFromUri(str));
    }

    public static String getVersion(Context context) {
        ContentProviderClient contentProviderClientM805x2f011d40 = m805x2f011d40(context.getContentResolver(), "media");
        if (contentProviderClientM805x2f011d40 != null) {
            contentProviderClientM805x2f011d40.release();
            return MediaStore.getVersion(context);
        }
        return null;
    }

    public static String convertUriPathFromNative(String str) {
        Application applicationContext = getApplicationContext();
        if (applicationContext != null) {
            if (VEConfigCenter.getInstance().getValue("ve_enable_uri_convert_android_q_cache", false).booleanValue()) {
                if (sMediaStoreVersion == null) {
                    sMediaStoreVersion = getVersion(applicationContext);
                }
                if (sMediaStoreVersion != null && getVersion(applicationContext) != null && sMediaStoreVersion.equals(getVersion(applicationContext))) {
                    if (sPathMap.containsKey(str)) {
                        String str2 = sPathMap.get(str);
                        C1765120vvP.LJI("TEContentProviderUtils-Q", O.C("[convertUriPathFromNative] from cache. uriPath = ", C1765120vvP.LJFF(str), ", cachePath = ", C1765120vvP.LJFF(str2)));
                        return str2;
                    }
                } else {
                    sMediaStoreVersion = getVersion(applicationContext);
                    sPathMap.clear();
                }
            }
            try {
                ContentResolver contentResolver = applicationContext.getContentResolver();
                Uri uri = Uri.parse(str);
                if (uri != null && contentResolver != null) {
                    String strConvertUriPath = convertUriPath(applicationContext, uri);
                    C1765120vvP.LJI("TEContentProviderUtils-Q", O.C("[convertUriPathFromNative] from db. uriPath = ", C1765120vvP.LJFF(str), ", convertPath = ", C1765120vvP.LJFF(strConvertUriPath)));
                    sPathMap.put(str, strConvertUriPath);
                    return strConvertUriPath;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEContentProviderUtils", "convertUriPathFromNative", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(TEContentProviderUtils.class, "[getFd] err", th);
                return null;
            }
        }
        return null;
    }

    public static String getFileTypeFromUri(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (VEConfigCenter.getInstance().getValue("ve_enable_cache_file_info_opt", false).booleanValue()) {
            C454840Hln c454840Hln = C454850Hlo.LIZ;
            if (c454840Hln.LIZJ.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFileTypeFromUri cache cost = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", filePath = ");
                sb.append(str);
                C1765120vvP.LIZ("TEContentProviderUtils", StringBuilderCache.release(sb));
                return c454840Hln.LIZJ.get(str);
            }
        }
        Application applicationContext = getApplicationContext();
        String type = null;
        if (applicationContext != null) {
            try {
                Uri uri = Uri.parse(str);
                ContentResolver contentResolver = applicationContext.getContentResolver();
                if (uri != null && contentResolver != null) {
                    type = contentResolver.getType(uri);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEContentProviderUtils", "getFileTypeFromUri", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(TEContentProviderUtils.class, "[getFileTypeFromUri] err", th);
            }
        }
        C454850Hlo.LIZ.LIZJ.put(str, type);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFileTypeFromUri cost = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(", filePath = ");
        sb2.append(str);
        C1765120vvP.LIZ("TEContentProviderUtils", StringBuilderCache.release(sb2));
        return type;
    }

    public static int getFd(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Application applicationContext = getApplicationContext();
        int iDetachFd = -1;
        if (applicationContext != null) {
            try {
                ContentResolver contentResolver = applicationContext.getContentResolver();
                Uri uri = Uri.parse(str);
                if (uri != null && contentResolver != null) {
                    iDetachFd = contentResolver.openFileDescriptor(uri, str2).detachFd();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.nativePort.TEContentProviderUtils", "getFd", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZIZ(TEContentProviderUtils.class, "[getFd] err", th);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFd cost = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(", filePath = ");
        sb.append(str);
        C1765120vvP.LIZ("TEContentProviderUtils", StringBuilderCache.release(sb));
        return iDetachFd;
    }

    public static String convertUriPath(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (checkExternalStorageDoc(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
                    sb.append("/");
                    sb.append(strArrSplit[1]);
                    return StringBuilderCache.release(sb);
                }
            } else {
                if (checkDownloadsDoc(uri)) {
                    return getColumnByUri(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(DocumentsContract.getDocumentId(uri))), null, null);
                }
                if (checkMediaDoc(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    String str = strArrSplit2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if (UGCMonitor.TYPE_VIDEO.equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return getColumnByUri(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if (MiPushMessage.KEY_CONTENT.equalsIgnoreCase(uri.getScheme())) {
                if (checkGooglePhotosUri(uri)) {
                    return uri.getLastPathSegment();
                }
                return getColumnByUri(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    public static String getColumnByUri(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_data"}, str, strArr, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
