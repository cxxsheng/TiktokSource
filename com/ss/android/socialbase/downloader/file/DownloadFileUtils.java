package com.ss.android.socialbase.downloader.file;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes35.dex */
public class DownloadFileUtils {
    public static SparseArray<MediaItem> MEDIA_STORE_DATA;
    public static volatile Boolean mEnableExternalDownload;

    /* renamed from: com_ss_android_socialbase_downloader_file_DownloadFileUtils_-1030125957_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m801x11e8db25(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1030125957);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* renamed from: com_ss_android_socialbase_downloader_file_DownloadFileUtils_-685318403_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m802x20f75f3c(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-685318403);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int com_ss_android_socialbase_downloader_file_DownloadFileUtils_1348007063_android_content_ContentResolver_delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1348007063);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    public static boolean isAtLeastAndroidQ() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static boolean isExternalDownloadEnabled() {
        boolean z;
        if (mEnableExternalDownload == null) {
            if (Build.VERSION.SDK_INT > 29 && DownloadSetting.obtainGlobal().optInt("enable_external_download") > 0) {
                z = true;
            } else {
                z = false;
            }
            mEnableExternalDownload = Boolean.valueOf(z);
        }
        return mEnableExternalDownload.booleanValue();
    }

    static {
        try {
            MEDIA_STORE_DATA = new SparseArray<>();
            if (isAtLeastAndroidQ()) {
                MEDIA_STORE_DATA.put(2, MediaItem.build(MediaStore.Images.Media.getContentUri("external_primary"), "_id"));
                MEDIA_STORE_DATA.put(3, MediaItem.build(MediaStore.Video.Media.getContentUri("external_primary"), "_id"));
                MEDIA_STORE_DATA.put(4, MediaItem.build(MediaStore.Audio.Media.getContentUri("external_primary"), "_id"));
                MEDIA_STORE_DATA.put(5, MediaItem.build(MediaStore.Downloads.EXTERNAL_CONTENT_URI, "_id"));
            } else {
                MEDIA_STORE_DATA.put(2, MediaItem.build(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id"));
                MEDIA_STORE_DATA.put(3, MediaItem.build(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_id"));
                MEDIA_STORE_DATA.put(4, MediaItem.build(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, "_id"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.DownloadFileUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadFileUtils", "init", "Error:" + th);
        }
        mEnableExternalDownload = null;
    }

    public static boolean isScopedStorage() {
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext == null) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadFileUtils", "isScopedStorage", "Context is null");
            }
            return false;
        }
        int i = appContext.getApplicationInfo().targetSdkVersion;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SDK_INT:");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(" targetSdkVersion:");
            sb.append(i);
            Logger.globalDebug("DownloadFileUtils", "isScopedStorage", StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT < 29) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadFileUtils", "isScopedStorage", "SDK_INT < Android Q");
            }
            return false;
        }
        if (i == 29) {
            if (!DownloadDirUtils.isExternalStorageLegacy(false)) {
                if (Logger.debug()) {
                    Logger.globalDebug("DownloadFileUtils", "isScopedStorage", "SDK_INT = Android Q and isExternalStorageLegacy");
                }
                return true;
            }
        } else if (i > 29) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadFileUtils", "isScopedStorage", "SDK_INT > Android Q");
            }
            return true;
        }
        if (Logger.debug()) {
            Logger.globalDebug("DownloadFileUtils", "isScopedStorage", "ScopedStorage = False");
        }
        return false;
    }

    public static void setEnableExternalDownload(boolean z) {
        mEnableExternalDownload = Boolean.valueOf(z);
    }

    public static boolean exists(Uri uri) {
        if (getLength(uri) > 0) {
            return true;
        }
        return false;
    }

    public static Pair<String, String> getParentAndNameFromUri(Uri uri) {
        return getParentAndNameFromRelativePath(getFilePathFromUri(uri));
    }

    public static boolean isMediaUri(String str) {
        if (getTypeByUri(str) > 1) {
            return true;
        }
        return false;
    }

    public static boolean checkUriInsert(String str) {
        try {
            checkUri(Uri.parse(str), getTypeByUri(str));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.DownloadFileUtils", "checkUriInsert", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void deleteUri(Uri uri) {
        com_ss_android_socialbase_downloader_file_DownloadFileUtils_1348007063_android_content_ContentResolver_delete(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext().getContentResolver(), uri, null, null);
    }

    public static boolean existsAndNotEmpty(DownloadFile downloadFile) {
        if (downloadFile.exists() && downloadFile.length() > 0) {
            return true;
        }
        return false;
    }

    public static Pair<String, String> getParentAndNameFromRelativePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            return new Pair<>(file.getParent(), file.getName());
        }
        return null;
    }

    public static boolean emptyFile(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.write(new byte[0]);
            fileOutputStream.close();
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.DownloadFileUtils", "emptyFile", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadFileUtils", "emptyFile", "Error:" + th);
            return false;
        }
    }

    public static String getContentUriString(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith(MiPushMessage.KEY_CONTENT)) {
            for (int i = 0; i < MEDIA_STORE_DATA.size(); i++) {
                MediaItem mediaItem = MEDIA_STORE_DATA.get(MEDIA_STORE_DATA.keyAt(i));
                if (str.startsWith(mediaItem.contentUriString)) {
                    return mediaItem.contentUriString;
                }
            }
            return null;
        }
        return null;
    }

    public static long getLength(Uri uri) {
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            parcelFileDescriptor = getParcelFileDescriptor(uri, "r");
            long statSize = parcelFileDescriptor.getStatSize();
            DownloadUtils.safeClose(parcelFileDescriptor);
            return statSize;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.DownloadFileUtils", "getLength", "java/lang/Throwable", ProfileManager.VERSION);
            DownloadUtils.safeClose(parcelFileDescriptor);
            return -1L;
        }
    }

    public static int getTypeByUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.startsWith(MiPushMessage.KEY_CONTENT)) {
            for (int i = 0; i < MEDIA_STORE_DATA.size(); i++) {
                int iKeyAt = MEDIA_STORE_DATA.keyAt(i);
                if (str.startsWith(MEDIA_STORE_DATA.get(iKeyAt).contentUriString)) {
                    return iKeyAt;
                }
            }
            return -1;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String getFilePathFromUri(Uri uri) throws Throwable {
        String[] strArr = {"_data"};
        String string = null;
        try {
            Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
            if (appContext == null) {
                DownloadUtils.safeClose(null);
                return null;
            }
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(appContext.getContentResolver(), uri, strArr, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != 0) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m802x20f75f3c(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, strArr[0]));
                    }
                } catch (Throwable th) {
                    th = th;
                    string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    DownloadUtils.safeClose(string);
                    throw th;
                }
            }
            DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
            return string;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Uri getUriFromFilePath(String str) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Uri rootContentUri = DownloadDirUtils.getRootContentUri();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext().getContentResolver(), MediaStore.setIncludePending(rootContentUri), new String[]{"_id"}, "_data=? ", new String[]{str}, null);
            } else {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(rootContentUri, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(m801x11e8db25(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_id")));
                        DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        return uriWithAppendedId;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    DownloadUtils.safeClose(cursor);
                    throw th;
                }
            }
            DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isFilePathInExternalPublicDir(String str) {
        if (isMediaUri(str)) {
            return true;
        }
        File externalStorageDirectory = DownloadDirUtils.getExternalStorageDirectory(false);
        if (externalStorageDirectory == null || !str.startsWith(externalStorageDirectory.getPath())) {
            return false;
        }
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext == null) {
            Logger.globalError("DownloadFileUtils", "isFilePathInExternalPublicDir", "Context is null");
            return false;
        }
        File externalCacheDir = DownloadDirUtils.getExternalCacheDir(appContext, false);
        if (externalCacheDir == null) {
            Logger.globalError("DownloadFileUtils", "isFilePathInExternalPublicDir", "ExternalCacheDir is null");
            return false;
        }
        String parent = externalCacheDir.getParent();
        if (parent != null && str.startsWith(parent)) {
            return false;
        }
        File obbDirStr = DownloadDirUtils.getObbDirStr(appContext, false);
        if ((obbDirStr == null || !str.startsWith(obbDirStr.getAbsolutePath())) && DownloadSetting.obtainGlobal().optInt("uncheck_external_public_dir", 0) <= 0) {
            return true;
        }
        return false;
    }

    public static class MediaItem {
        public String columnId;
        public Uri contentUri;
        public String contentUriString;

        public static MediaItem build(Uri uri, String str) {
            MediaItem mediaItem = new MediaItem();
            mediaItem.contentUri = uri;
            mediaItem.contentUriString = uri.toString();
            mediaItem.columnId = str;
            return mediaItem;
        }
    }

    public static FileDescriptor getFileDescriptor(Uri uri, String str) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = getParcelFileDescriptor(uri, str);
        if (parcelFileDescriptor != null) {
            return parcelFileDescriptor.getFileDescriptor();
        }
        throw new IOException("Fail to get FileDescriptor, ParcelFileDescriptor is null");
    }

    public static ParcelFileDescriptor getParcelFileDescriptor(Uri uri, String str) throws IOException {
        if (uri != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext().getContentResolver().openFileDescriptor(uri, str);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    return parcelFileDescriptorOpenFileDescriptor;
                }
                throw new IOException("Fail to get ParcelFileDescriptor, fileDescriptor is null");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.fil.DownloadFileUtils", "gpar3fides8", "java/lang/Exception", ProfileManager.VERSION);
                throw new IOException("Fail to get ParcelFileDescriptor", e);
            }
        }
        throw new IOException("Fail to get ParcelFileDescriptor, uri is null");
    }

    public static void checkUri(Uri uri, int i) throws Throwable {
        MediaItem mediaItem = MEDIA_STORE_DATA.get(i);
        if (mediaItem != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mediaItem.columnId);
            sb.append(" = ?");
            String strRelease = StringBuilderCache.release(sb);
            String[] strArr = {uri.getLastPathSegment()};
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            try {
                Uri includePending = mediaItem.contentUri;
                if (Build.VERSION.SDK_INT >= 29) {
                    includePending = MediaStore.setIncludePending(includePending);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext().getContentResolver(), includePending, null, strRelease, strArr, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                    return;
                }
                throw new Throwable("Fail to check Uri with cursor.");
            } catch (Throwable th) {
                DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                throw th;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Fail to check Uri, type error :");
        sb2.append(i);
        throw new Throwable(StringBuilderCache.release(sb2));
    }

    public static ContentValues createContentValues(String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", str);
        contentValues.put("_display_name", str2);
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        if (!TextUtils.isEmpty(str3)) {
            contentValues.put("mime_type", str3);
        }
        return contentValues;
    }

    public static String getExternalUriPath(String str, String str2, String str3) {
        Context appContext;
        Uri uriCreateUriAtLeastQ;
        if (!isExternalDownloadEnabled() || (appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()) == null) {
            return null;
        }
        List<DownloadInfo> downloadInfoList = Downloader.getInstance(appContext).getDownloadInfoList(str);
        if (downloadInfoList != null && !downloadInfoList.isEmpty()) {
            String str4 = null;
            for (DownloadInfo downloadInfo : downloadInfoList) {
                String savePath = downloadInfo.getSavePath();
                if (!TextUtils.isEmpty(str4) || (TextUtils.isEmpty(str4) && isMediaUri(savePath) && !checkUriInsert(savePath))) {
                    Downloader.getInstance(appContext).clearDownloadData(downloadInfo.getId());
                } else {
                    str4 = savePath;
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                return str4;
            }
        }
        try {
            uriCreateUriAtLeastQ = createUriAtLeastQ(MediaStore.Downloads.EXTERNAL_CONTENT_URI, DownloadDirUtils.getExternalRelativePath(), str2, str3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.fil.DownloadFileUtils", "getExternalUriPath", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadFileUtils", "getExternalSavePath", "Error:" + th);
            uriCreateUriAtLeastQ = null;
        }
        if (uriCreateUriAtLeastQ == null) {
            return null;
        }
        return uriCreateUriAtLeastQ.toString();
    }

    public static Uri getUriAtLeastQ(Uri uri, String str, String str2, String str3) throws Throwable {
        Uri uriQueryUriAtLeastQ = queryUriAtLeastQ(uri, str, str2, str3);
        if (uriQueryUriAtLeastQ == null) {
            return createUriAtLeastQ(uri, str, str2, str3);
        }
        return uriQueryUriAtLeastQ;
    }

    public static Uri createUriAtLeastQ(Uri uri, String str, String str2, String str3) {
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(appContext.getContentResolver(), uri, createContentValues(str, str2, str3));
    }

    public static Uri queryUriAtLeastQ(Uri uri, String str, String str2, String str3) throws Throwable {
        String str4;
        String[] strArr;
        Cursor cursor = null;
        if (uri == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        if (!str.endsWith("/")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/");
            str = StringBuilderCache.release(sb);
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("relative_path = ? AND _display_name = ?");
            if (TextUtils.isEmpty(str3)) {
                str4 = "";
            } else {
                str4 = " AND mime_type = ?";
            }
            sb2.append(str4);
            String strRelease = StringBuilderCache.release(sb2);
            if (TextUtils.isEmpty(str3)) {
                strArr = new String[]{str, str2};
            } else {
                strArr = new String[]{str, str2, str3};
            }
            Bundle bundle = new Bundle();
            bundle.putString("android:query-arg-sql-selection", strRelease);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
            if (Build.VERSION.SDK_INT > 30) {
                bundle.putInt("android:query-arg-match-pending", 1);
            }
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext().getContentResolver(), MediaStore.setIncludePending(uri), new String[]{"_id"}, bundle, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query.moveToFirst()) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query.getLong(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query.getColumnIndexOrThrow("_id")));
                        DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query);
                        return uriWithAppendedId;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query;
                    DownloadUtils.safeClose(cursor);
                    throw th;
                }
            }
            DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query);
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
