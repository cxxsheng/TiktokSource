package com.xiaomi.livephoto;

import X.C1A32;
import X.C21742819wN;
import X.C2375811Hse;
import X.C2375931Hsq;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.adobe.xmp.XMPException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.exif.e;
import com.xiaomi.exif.i;
import com.xiaomi.exif.m;
import com.xiaomi.exif.o;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* loaded from: classes41.dex */
public class MiLivePhotoTools {
    public static void closeCursor(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    public static void closeStream(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* renamed from: com_xiaomi_livephoto_MiLivePhotoTools_-1475967244_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1136xe8d6e363(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1475967244);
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

    /* renamed from: com_xiaomi_livephoto_MiLivePhotoTools_-337190097_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1137xa15386fb(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-337190097);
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

    /* renamed from: com_xiaomi_livephoto_MiLivePhotoTools_-413993347_android_content_ContentResolver_delete, reason: not valid java name */
    public static int m1138x8b20965(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-413993347);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    public static int com_xiaomi_livephoto_MiLivePhotoTools_1348778072_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1348778072);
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

    public static int com_xiaomi_livephoto_MiLivePhotoTools_559217725_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(559217725);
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

    public static boolean deleteFileUri(Context context, Uri uri) {
        if (uri != null && !uri.toString().isEmpty() && context != null) {
            if (uri.toString().startsWith("content://")) {
                m1138x8b20965(context.getContentResolver(), uri, null, null);
            } else if (uri.toString().startsWith("file://")) {
                File file = new File(uri.getPath());
                if (file.exists() && file.isFile()) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
        return false;
    }

    public static void deleteLivephotInfo(MiLivePhotoInfo miLivePhotoInfo, i iVar, String str) throws Throwable {
        C1A32 c1a32C;
        String str2;
        if (miLivePhotoInfo.isMotionPhotoVersion()) {
            c1a32C = iVar.c();
            c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
            c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
            str2 = "MotionPhotoPresentationTimestampUs";
        } else {
            c1a32C = iVar.c();
            c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoVersion");
            c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideo");
            c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", "MicroVideoOffset");
            str2 = "MicroVideoPresentationTimestampUs";
        }
        c1a32C.LJJJI("http://ns.google.com/photos/1.0/camera/", str2);
        o.a(str, c1a32C);
    }

    public static String getRelativePath(File file) {
        String parent = file.getParent();
        if (parent.toLowerCase().contains("sdcard")) {
            return parent.substring(parent.toLowerCase().indexOf("sdcard/") + 7);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append("/");
        return file.getParent().replace(StringBuilderCache.release(sb), "");
    }

    public static Uri insertToMediaStore(Context context, String str) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mime_type", "image/jpeg");
            if (Build.VERSION.SDK_INT >= 29) {
                File file = new File(str);
                contentValues.put("relative_path", getRelativePath(file));
                contentValues.put("_display_name", file.getName());
            } else {
                contentValues.put("_data", str);
            }
            Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            Objects.toString(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
            context.getContentResolver().notifyChange(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, null);
            return uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static boolean isBitSet(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    public static Uri queryUri(Context context, String str) {
        String[] strArr = {"_id", "_data"};
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, strArr, "_data=?", new String[]{str}, null);
        if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
            closeCursor(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
            return null;
        }
        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(com_xiaomi_livephoto_MiLivePhotoTools_1348778072_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, strArr[0]));
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        return ContentUris.withAppendedId(uri, j);
    }

    public static boolean updateImage(Context context, Uri uri) {
        if (uri != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_pending", (Integer) 0);
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(context.getContentResolver(), uri, contentValues, null, null);
                uri.toString();
                return true;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static long uriFileLength(Context context, Uri uri) {
        long length = 0;
        if (uri == null || uri.toString().isEmpty() || context == null) {
            return 0L;
        }
        if (!uri.toString().startsWith("content://")) {
            if (uri.toString().startsWith("file://")) {
                return new File(uri.getPath()).length();
            }
            return 0L;
        }
        try {
            length = context.getContentResolver().openAssetFileDescriptor(uri, "r").getLength();
            return length;
        } catch (FileNotFoundException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return length;
        }
    }

    public static InputStream uriOpenInstream(Context context, Uri uri) {
        if (uri != null && !uri.toString().isEmpty() && context != null) {
            try {
                if (uri.toString().startsWith("content://")) {
                    return context.getContentResolver().openInputStream(uri);
                }
                if (uri.toString().startsWith("file://")) {
                    return new FileInputStream(new File(uri.getPath()));
                }
                uri.toString();
                return null;
            } catch (FileNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static OutputStream uriOpenOutstream(Context context, Uri uri) {
        if (uri != null && !uri.toString().isEmpty() && context != null) {
            try {
                if (uri.toString().startsWith("content://")) {
                    return context.getContentResolver().openOutputStream(uri);
                }
                if (uri.toString().startsWith("file://")) {
                    return new FileOutputStream(new File(uri.getPath()));
                }
                uri.toString();
                return null;
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static String uriToFile(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }
        if (uri.toString().startsWith("file://")) {
            return uri.getPath();
        }
        if (!uri.toString().startsWith("content://")) {
            return null;
        }
        String[] strArr = {"_data"};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, strArr, null, null, null);
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(m1137xa15386fb(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, strArr[0]));
        closeCursor(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
        return string;
    }

    static {
        try {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2375931Hsq.LIZLLL("http://ns.xiaomi.com/photos/1.0/camera/", "MiCamera");
        } catch (XMPException unused) {
        }
    }

    public static boolean isDeviceSupportLivePhoto() throws NumberFormatException {
        int i = Integer.parseInt(m.a("ro.product.camera.livephoto.support", "0"));
        int i2 = 0;
        boolean zIsBitSet = isBitSet(i, 0);
        boolean zIsBitSet2 = isBitSet(i, 1);
        boolean zContains = m.a("ro.product.mod_device", "").contains("_global");
        if (zContains) {
            if (zIsBitSet2) {
                return true;
            }
            if (zContains) {
                return false;
            }
        }
        if (zIsBitSet) {
            return true;
        }
        while (true) {
            b bVar = c.b;
            if (i2 >= bVar.size()) {
                break;
            }
            if (Build.DEVICE.equals(bVar.get(i2))) {
                c.a = true;
                break;
            }
            i2++;
        }
        return c.a;
    }

    public static void deleteFile(String str) {
        if (str != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void deleteFile(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean isLivePhotoFile(String str) {
        MiLivePhotoInfo miLivePhotoInfoA;
        boolean zIsMotionPhoto = false;
        try {
            zIsMotionPhoto = isMotionPhoto(new i(str));
            if (!zIsMotionPhoto && (miLivePhotoInfoA = o.a(str)) != null && miLivePhotoInfoA.getVideoOffset() > 0) {
                if (miLivePhotoInfoA.getType() == 1) {
                    return true;
                }
                return zIsMotionPhoto;
            }
            return zIsMotionPhoto;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zIsMotionPhoto;
        }
    }

    public static boolean isMotionPhoto(i iVar) {
        int iB;
        if (iVar == null) {
            return false;
        }
        e eVarB = iVar.b("livePhoto");
        if (eVarB != null) {
            try {
                iB = eVarB.b(iVar.i);
            } catch (NumberFormatException unused) {
            }
        } else {
            iB = 0;
        }
        if (iB != 1) {
            e eVarB2 = iVar.b("motionPhoto");
            if (eVarB2 == null) {
                return false;
            }
            try {
                if (eVarB2.b(iVar.i) != 1) {
                    return false;
                }
            } catch (NumberFormatException unused2) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkVideoAvailable(String str) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        if (!TextUtils.isEmpty(str)) {
            MediaMetadataRetriever mediaMetadataRetriever2 = null;
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                mediaMetadataRetriever.setDataSource(str);
                boolean zIsEmpty = TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
                mediaMetadataRetriever.close();
                mediaMetadataRetriever.release();
                if (!zIsEmpty) {
                    return true;
                }
                return false;
            } catch (Exception unused2) {
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                mediaMetadataRetriever2.close();
                mediaMetadataRetriever2.release();
                return false;
            } catch (Throwable th2) {
                th = th2;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                mediaMetadataRetriever2.close();
                mediaMetadataRetriever2.release();
                throw th;
            }
        }
        return false;
    }

    public static boolean checkVideoAvailable(Context context, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        if (uri != null) {
            MediaMetadataRetriever mediaMetadataRetriever2 = null;
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                boolean zIsEmpty = TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
                mediaMetadataRetriever.close();
                mediaMetadataRetriever.release();
                if (!zIsEmpty) {
                    return true;
                }
                return false;
            } catch (Exception unused2) {
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                mediaMetadataRetriever2.close();
                mediaMetadataRetriever2.release();
                return false;
            } catch (Throwable th2) {
                th = th2;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                mediaMetadataRetriever2.close();
                mediaMetadataRetriever2.release();
                throw th;
            }
        }
        return false;
    }

    public static boolean isLivePhoto(Context context, String str) throws Throwable {
        boolean z;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                String[] strArr = {"_id", "_data", "xmp"};
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "_data=?", new String[]{str}, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    byte[] blob = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getBlob(com_xiaomi_livephoto_MiLivePhotoTools_559217725_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, strArr[2]));
                    if (blob == null) {
                        return false;
                    }
                    return new String(blob).contains("MicroVideo");
                }
            } finally {
                closeCursor(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            boolean zIsMotionPhoto = isMotionPhoto(new i(str));
            if (!zIsMotionPhoto) {
                try {
                    MiLivePhotoInfo miLivePhotoInfoA = o.a(str);
                    if (miLivePhotoInfoA != null && miLivePhotoInfoA.getVideoOffset() > 0) {
                        if (miLivePhotoInfoA.getType() == 1) {
                            return true;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return z;
                }
            }
            return zIsMotionPhoto;
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
    }

    public static boolean isLivePhotoFile(Context context, Uri uri) throws IOException {
        C1A32 c1a32C;
        MiLivePhotoInfo miLivePhotoInfoA;
        boolean zIsMotionPhoto = false;
        InputStream inputStreamUriOpenInstream = null;
        try {
            try {
                inputStreamUriOpenInstream = uriOpenInstream(context, uri);
                i iVar = new i(inputStreamUriOpenInstream);
                zIsMotionPhoto = isMotionPhoto(iVar);
                if (!zIsMotionPhoto && (c1a32C = iVar.c()) != null && (miLivePhotoInfoA = o.a(c1a32C)) != null && miLivePhotoInfoA.getVideoOffset() > 0) {
                    if (miLivePhotoInfoA.getType() == 1) {
                        zIsMotionPhoto = true;
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return zIsMotionPhoto;
        } finally {
            closeStream(inputStreamUriOpenInstream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isLivePhoto(android.content.Context r10, android.net.Uri r11) throws java.lang.Throwable {
        /*
            r3 = 0
            r7 = 0
            r5 = r11
            java.lang.String r2 = "_id"
            java.lang.String r1 = "_data"
            java.lang.String r0 = "xmp"
            java.lang.String[] r6 = new java.lang.String[]{r2, r1, r0}     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            r8 = r7
            r9 = r7
            android.database.Cursor r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            if (r2 == 0) goto L48
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            if (r0 == 0) goto L48
            r0 = 2
            r0 = r6[r0]     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            int r0 = m1136xe8d6e363(r2, r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            if (r0 == 0) goto L3b
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            java.lang.String r0 = "MicroVideo"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L83
            closeCursor(r2)
            return r0
        L3b:
            closeCursor(r2)
            return r3
        L3f:
            r0 = move-exception
            goto L45
        L41:
            r0 = move-exception
            goto L85
        L43:
            r0 = move-exception
            r2 = r7
        L45:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L83
        L48:
            closeCursor(r2)
            java.io.InputStream r7 = uriOpenInstream(r10, r5)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            com.xiaomi.exif.i r0 = new com.xiaomi.exif.i     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            r0.<init>(r7)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            boolean r3 = isMotionPhoto(r0)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            if (r3 != 0) goto L7a
            X.1A32 r0 = r0.c()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            if (r0 == 0) goto L7a
            com.xiaomi.livephoto.MiLivePhotoInfo r1 = com.xiaomi.exif.o.a(r0)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            if (r1 == 0) goto L7a
            int r0 = r1.getVideoOffset()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            if (r0 <= 0) goto L7a
            int r1 = r1.getType()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L7e
            goto L76
        L71:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L7e
            goto L7a
        L76:
            r0 = 1
            if (r1 != r0) goto L7a
            r3 = 1
        L7a:
            closeStream(r7)
            return r3
        L7e:
            r0 = move-exception
            closeStream(r7)
            throw r0
        L83:
            r0 = move-exception
            r7 = r2
        L85:
            closeCursor(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.livephoto.MiLivePhotoTools.isLivePhoto(android.content.Context, android.net.Uri):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.xiaomi.livephoto.MiLivePhotoInfo decodeLivephoto(java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.livephoto.MiLivePhotoTools.decodeLivephoto(java.lang.String, java.lang.String, java.lang.String):com.xiaomi.livephoto.MiLivePhotoInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.xiaomi.livephoto.MiLivePhotoInfo decodeLivephoto(android.content.Context r16, android.net.Uri r17, android.net.Uri r18, android.net.Uri r19) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.livephoto.MiLivePhotoTools.decodeLivephoto(android.content.Context, android.net.Uri, android.net.Uri, android.net.Uri):com.xiaomi.livephoto.MiLivePhotoInfo");
    }

    public static boolean muxLivephoto(Context context, String str, String str2, long j, String str3) {
        return muxLivephoto(context, str, str2, j, str3, true);
    }

    public static boolean muxLivephoto(Context context, Uri uri, Uri uri2, long j, Uri uri3) {
        return muxLivephoto(context, uri, uri2, j, uri3, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.xiaomi.exif.i] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.1A32] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.Closeable, java.io.InputStream] */
    public static boolean muxLivephoto(Context context, Uri uri, Uri uri2, long j, Uri uri3, boolean z) throws Throwable {
        File fileCreateTempFile;
        InputStream inputStreamUriOpenInstream;
        OutputStream outputStreamUriOpenOutstream;
        Uri uriFromFile;
        InputStream inputStreamUriOpenInstream2;
        Closeable closeable;
        OutputStream outputStreamUriOpenOutstream2 = null;
        boolean zUpdateImage = false;
        try {
            try {
                fileCreateTempFile = File.createTempFile("temp", "temp");
                try {
                    uriFromFile = Uri.fromFile(fileCreateTempFile);
                    inputStreamUriOpenInstream = uriOpenInstream(context, uri);
                } catch (Exception e) {
                    e = e;
                    inputStreamUriOpenInstream = null;
                    outputStreamUriOpenOutstream = null;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        deleteFile(fileCreateTempFile);
                        closeStream(inputStreamUriOpenInstream);
                        closeStream(outputStreamUriOpenOutstream2);
                        closeStream(outputStreamUriOpenOutstream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        closeStream(inputStreamUriOpenInstream);
                        closeStream(outputStreamUriOpenOutstream2);
                        closeStream(outputStreamUriOpenOutstream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamUriOpenInstream = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileCreateTempFile = null;
        }
        try {
            ?? UriOpenInstream = uriOpenInstream(context, uri);
            try {
                outputStreamUriOpenOutstream = uriOpenOutstream(context, uriFromFile);
            } catch (Exception e3) {
                e = e3;
                outputStreamUriOpenOutstream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStreamUriOpenOutstream = null;
            }
            try {
                ?? iVar = new i(inputStreamUriOpenInstream);
                iVar.a("livePhoto", String.valueOf(1));
                C1A32 c1a32C = iVar.c();
                ?? c2375811Hse = c1a32C;
                if (c1a32C == null) {
                    C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                    c2375811Hse = new C2375811Hse();
                }
                long jUriFileLength = uriFileLength(context, uri2);
                c2375811Hse.LJJIJLIJ(1, "MicroVideoVersion");
                c2375811Hse.LJJIJLIJ(1, "MicroVideo");
                ?? UriOpenInstream2 = (int) jUriFileLength;
                c2375811Hse.LJJIJLIJ(UriOpenInstream2, "MicroVideoOffset");
                c2375811Hse.LJJL(j);
                iVar.a(c2375811Hse);
                iVar.a(UriOpenInstream, outputStreamUriOpenOutstream);
                closeStream(inputStreamUriOpenInstream);
                closeStream(UriOpenInstream);
                closeStream(outputStreamUriOpenOutstream);
                try {
                    try {
                        UriOpenInstream2 = uriOpenInstream(context, uriFromFile);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    try {
                        inputStreamUriOpenInstream2 = uriOpenInstream(context, uri2);
                        try {
                            outputStreamUriOpenOutstream2 = uriOpenOutstream(context, uri3);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = UriOpenInstream2.read(bArr);
                                if (i <= 0) {
                                    while (true) {
                                        int i2 = inputStreamUriOpenInstream2.read(bArr);
                                        if (i2 > 0) {
                                            if (!Thread.interrupted()) {
                                                outputStreamUriOpenOutstream2.write(bArr, 0, i2);
                                            } else {
                                                closeStream(UriOpenInstream2);
                                                closeStream(inputStreamUriOpenInstream2);
                                                closeStream(outputStreamUriOpenOutstream2);
                                                deleteFile(fileCreateTempFile);
                                                return false;
                                            }
                                        } else if (!z) {
                                            zUpdateImage = true;
                                            closeable = UriOpenInstream2;
                                        } else if (uri3.toString().startsWith("content://")) {
                                            zUpdateImage = updateImage(context, uri3);
                                            closeable = UriOpenInstream2;
                                        } else {
                                            closeable = UriOpenInstream2;
                                            if (uri3.toString().startsWith("file://")) {
                                                Uri uriQueryUri = queryUri(context, uri3.getPath());
                                                if (uriQueryUri == null) {
                                                    uriQueryUri = insertToMediaStore(context, uri3.getPath());
                                                }
                                                zUpdateImage = updateImage(context, uriQueryUri);
                                                closeable = UriOpenInstream2;
                                            }
                                        }
                                    }
                                } else if (!Thread.interrupted()) {
                                    outputStreamUriOpenOutstream2.write(bArr, 0, i);
                                } else {
                                    closeStream(UriOpenInstream2);
                                    closeStream(inputStreamUriOpenInstream2);
                                    closeStream(outputStreamUriOpenOutstream2);
                                    deleteFile(fileCreateTempFile);
                                    return false;
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            closeable = UriOpenInstream2;
                            closeStream(closeable);
                            closeStream(inputStreamUriOpenInstream2);
                            closeStream(outputStreamUriOpenOutstream2);
                            deleteFile(fileCreateTempFile);
                            return zUpdateImage;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        inputStreamUriOpenInstream2 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        c2375811Hse = 0;
                        closeStream(UriOpenInstream2);
                        closeStream(c2375811Hse);
                        closeStream(null);
                        deleteFile(fileCreateTempFile);
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    inputStreamUriOpenInstream2 = null;
                    UriOpenInstream2 = 0;
                } catch (Throwable th6) {
                    th = th6;
                    c2375811Hse = 0;
                    UriOpenInstream2 = 0;
                }
            } catch (Exception e7) {
                e = e7;
                outputStreamUriOpenOutstream2 = UriOpenInstream;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                deleteFile(fileCreateTempFile);
                closeStream(inputStreamUriOpenInstream);
                closeStream(outputStreamUriOpenOutstream2);
                closeStream(outputStreamUriOpenOutstream);
                return false;
            } catch (Throwable th7) {
                th = th7;
                outputStreamUriOpenOutstream2 = UriOpenInstream;
                closeStream(inputStreamUriOpenInstream);
                closeStream(outputStreamUriOpenOutstream2);
                closeStream(outputStreamUriOpenOutstream);
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            outputStreamUriOpenOutstream = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            deleteFile(fileCreateTempFile);
            closeStream(inputStreamUriOpenInstream);
            closeStream(outputStreamUriOpenOutstream2);
            closeStream(outputStreamUriOpenOutstream);
            return false;
        } catch (Throwable th8) {
            th = th8;
            outputStreamUriOpenOutstream = null;
            closeStream(inputStreamUriOpenInstream);
            closeStream(outputStreamUriOpenOutstream2);
            closeStream(outputStreamUriOpenOutstream);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        r1 = r6.read(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ba, code lost:
    
        if (r1 <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (java.lang.Thread.interrupted() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        r2.write(r5, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c7, code lost:
    
        if (r17 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        r4 = updateImage(r11, r8);
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cf, code lost:
    
        r1 = r2;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d1, code lost:
    
        r2 = r7;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e7, code lost:
    
        closeStream(r7);
        closeStream(r6);
        closeStream(r2);
        deleteFile(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f3, code lost:
    
        return false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00b6 A[EDGE_INSN: B:103:0x00b6->B:36:0x00b6 BREAK  A[LOOP:0: B:30:0x00a5->B:35:0x00b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[Catch: Exception -> 0x00d3, all -> 0x00f4, TryCatch #11 {Exception -> 0x00d3, all -> 0x00f4, blocks: (B:29:0x009d, B:30:0x00a5, B:32:0x00ab, B:35:0x00b2, B:36:0x00b6, B:38:0x00bc, B:41:0x00c3, B:43:0x00c9), top: B:96:0x009d }] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.xiaomi.exif.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean muxLivephoto(android.content.Context r11, java.lang.String r12, java.lang.String r13, long r14, java.lang.String r16, boolean r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.livephoto.MiLivePhotoTools.muxLivephoto(android.content.Context, java.lang.String, java.lang.String, long, java.lang.String, boolean):boolean");
    }
}
