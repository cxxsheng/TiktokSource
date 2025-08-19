package com.ttnet.org.chromium.base;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class ContentUriUtils {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static FileProviderUtil sFileProviderUtil;
    public static final Object sLock = new Object();

    public interface FileProviderUtil {
        Uri getContentUriFromFile(File file);
    }

    /* renamed from: com_ttnet_org_chromium_base_ContentUriUtils_-1495062916_android_content_ContentResolver_delete, reason: not valid java name */
    public static int m1073x178ff8e3(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1495062916);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    /* renamed from: com_ttnet_org_chromium_base_ContentUriUtils_-2050489167_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1074xa85e7658(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-2050489167);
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

    public static int com_ttnet_org_chromium_base_ContentUriUtils_85601989_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(85601989);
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

    public static boolean contentUriExists(String str) throws IOException {
        AssetFileDescriptor assetFileDescriptor = getAssetFileDescriptor(str);
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
                return true;
            } catch (IOException unused) {
                return true;
            }
        }
        return false;
    }

    public static void setFileProviderUtil(FileProviderUtil fileProviderUtil) {
        synchronized (sLock) {
            sFileProviderUtil = fileProviderUtil;
        }
    }

    public static boolean delete(String str) {
        if (m1073x178ff8e3(ContextUtils.getApplicationContext().getContentResolver(), Uri.parse(str), null, null) > 0) {
            return true;
        }
        return false;
    }

    public static Uri getContentUriFromFile(File file) {
        synchronized (sLock) {
            FileProviderUtil fileProviderUtil = sFileProviderUtil;
            if (fileProviderUtil != null) {
                return fileProviderUtil.getContentUriFromFile(file);
            }
            return null;
        }
    }

    public static boolean hasVirtualFlag(Cursor cursor) {
        int iM1074xa85e7658;
        if (Build.VERSION.SDK_INT < 24 || (iM1074xa85e7658 = m1074xa85e7658(cursor, "flags")) <= -1 || (cursor.getLong(iM1074xa85e7658) & 512) == 0) {
            return false;
        }
        return true;
    }

    public static boolean isContentUri(String str) {
        Uri uri;
        if (str == null || (uri = Uri.parse(str)) == null || !MiPushMessage.KEY_CONTENT.equals(uri.getScheme())) {
            return false;
        }
        return true;
    }

    public static int openContentUriForRead(String str) throws IOException {
        AssetFileDescriptor assetFileDescriptor = getAssetFileDescriptor(str);
        if (assetFileDescriptor != null) {
            return assetFileDescriptor.getParcelFileDescriptor().detachFd();
        }
        return -1;
    }

    public static String getContentUriFromFilePath(String str) {
        try {
            Uri contentUriFromFile = getContentUriFromFile(new File(str));
            if (contentUriFromFile != null) {
                return contentUriFromFile.toString();
            }
            return null;
        } catch (IllegalArgumentException e) {
            Log.e("ContentUriUtils", "Cannot retrieve content uri from file: %s", str, e);
            return null;
        }
    }

    public static String getMimeType(String str) {
        ContentResolver contentResolver = ContextUtils.getApplicationContext().getContentResolver();
        Uri uri = Uri.parse(str);
        if (isVirtualDocument(uri)) {
            String[] streamTypes = contentResolver.getStreamTypes(uri, "*/*");
            if (streamTypes != null && streamTypes.length > 0) {
                return streamTypes[0];
            }
            return null;
        }
        return contentResolver.getType(uri);
    }

    public static String maybeGetDisplayName(String str) {
        try {
            String displayName = getDisplayName(Uri.parse(str), ContextUtils.getApplicationContext(), "_display_name");
            if (TextUtils.isEmpty(displayName)) {
                return null;
            }
            return displayName;
        } catch (Exception e) {
            Log.w("ContentUriUtils", "Cannot open content uri: %s", str, e);
            return null;
        }
    }

    public static AssetFileDescriptor getAssetFileDescriptor(String str) throws IOException {
        ContentResolver contentResolver = ContextUtils.getApplicationContext().getContentResolver();
        Uri uri = Uri.parse(str);
        try {
            if (isVirtualDocument(uri)) {
                String[] streamTypes = contentResolver.getStreamTypes(uri, "*/*");
                if (streamTypes != null && streamTypes.length > 0) {
                    AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uri, streamTypes[0], null);
                    if (assetFileDescriptorOpenTypedAssetFileDescriptor != null && assetFileDescriptorOpenTypedAssetFileDescriptor.getStartOffset() != 0) {
                        try {
                            assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                        } catch (IOException unused) {
                        }
                        throw new SecurityException("Cannot open files with non-zero offset type.");
                    }
                    return assetFileDescriptorOpenTypedAssetFileDescriptor;
                }
            } else {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    return new AssetFileDescriptor(parcelFileDescriptorOpenFileDescriptor, 0L, -1L);
                }
            }
        } catch (Exception e) {
            Log.w("ContentUriUtils", "Cannot open content uri: %s", str, e);
        }
        return null;
    }

    public static boolean isVirtualDocument(Uri uri) {
        if (uri == null || !DocumentsContract.isDocumentUri(ContextUtils.getApplicationContext(), uri)) {
            return false;
        }
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(ContextUtils.getApplicationContext().getContentResolver(), uri, null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() >= 1) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                        boolean zHasVirtualFlag = hasVirtualFlag(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return zHasVirtualFlag;
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return false;
                } finally {
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    public static String getDisplayName(Uri uri, Context context, String str) {
        String[] streamTypes;
        String extensionFromMimeType;
        if (uri == null) {
            return "";
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() >= 1) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                        int iCom_ttnet_org_chromium_base_ContentUriUtils_85601989_android_database_Cursor_getColumnIndex = com_ttnet_org_chromium_base_ContentUriUtils_85601989_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, str);
                        if (iCom_ttnet_org_chromium_base_ContentUriUtils_85601989_android_database_Cursor_getColumnIndex == -1) {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            return "";
                        }
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iCom_ttnet_org_chromium_base_ContentUriUtils_85601989_android_database_Cursor_getColumnIndex);
                        if (hasVirtualFlag(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query) && (streamTypes = contentResolver.getStreamTypes(uri, "*/*")) != null && streamTypes.length > 0 && (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(streamTypes[0])) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(string);
                            sb.append(".");
                            sb.append(extensionFromMimeType);
                            string = StringBuilderCache.release(sb);
                        }
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return string;
                    }
                } finally {
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
        } catch (NullPointerException unused) {
        }
        return "";
    }
}
