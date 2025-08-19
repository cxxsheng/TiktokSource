package com.vivo.external_livephoto.utils;

import X.C0H5K;
import X.C1789750wZ8;
import X.C21693619oR;
import X.C21742519wK;
import X.C21742619wL;
import X.C2177221A2r;
import X.C2177241A2t;
import X.C2177291A2y;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.FileUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.media.common.ErrorCode;
import com.vivo.media.common.motionphoto.MotionPhotoMetadata;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardOpenOption;
import java.security.InvalidParameterException;
import java.util.HashMap;

/* loaded from: classes41.dex */
public class MotionPhotoUtils {
    public static boolean DEBUG;
    public static String SAFE_CENTER;
    public static final String TAG = "MotionPhotoUtils";
    public static int SUPPORT = C0H5K.LIZIZ("ro.vivo.camera.livephoto.support", 0);
    public static int VERSION = C0H5K.LIZIZ("ro.vivo.camera.livephoto.version", 0);
    public static String PRODUCT = C0H5K.LIZ("ro.product.model.bbk", "").toUpperCase();

    static {
        boolean z = false;
        try {
            z = Boolean.parseBoolean(C0H5K.LIZ("debug.vivo.livephoto", Boolean.toString(false)));
        } catch (Exception unused) {
        }
        DEBUG = z;
        SAFE_CENTER = "com.vivo.safecenter";
    }

    public static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String queryLivePhoto(String str) {
        return (String) C21693619oR.LIZJ(str);
    }

    public static boolean isMotionPhoto(String str) {
        return queryLivePhoto(str).startsWith("motionphoto");
    }

    public static void postCheck(C2177291A2y c2177291A2y) {
        if (SAFE_CENTER.equals(c2177291A2y.LIZLLL)) {
            System.currentTimeMillis();
            c2177291A2y.LIZJ = (String) C21693619oR.LIZJ(c2177291A2y.LIZIZ);
        }
    }

    public static boolean isMotionPhoto(Context context, Uri uri) throws Throwable {
        System.currentTimeMillis();
        C2177291A2y c2177291A2yQueryLivePhoto = queryLivePhoto(context, uri);
        if (c2177291A2yQueryLivePhoto != null && c2177291A2yQueryLivePhoto.LIZJ.startsWith("motionphoto")) {
            return true;
        }
        return false;
    }

    public static void notifyMediaChange(Context context, File file) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        context.sendBroadcast(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int exportImage(String str, String str2) throws Throwable {
        OutputStream outputStream;
        InputStream inputStreamNewInputStream;
        MotionPhotoMetadata motionPhotoMetadataLIZ = C2177241A2t.LIZ(str);
        if (motionPhotoMetadataLIZ != null && motionPhotoMetadataLIZ.e > 0 && motionPhotoMetadataLIZ.d >= 0) {
            OutputStream outputStreamNewOutputStream = null;
            try {
                inputStreamNewInputStream = Files.newInputStream(FileSystems.getDefault().getPath(str, new String[0]), new OpenOption[0]);
            } catch (IOException unused) {
                outputStream = null;
            } catch (Throwable th) {
                th = th;
                outputStream = null;
            }
            try {
                outputStreamNewOutputStream = Files.newOutputStream(FileSystems.getDefault().getPath(str2, new String[0]), StandardOpenOption.CREATE);
                copyStream(inputStreamNewInputStream, outputStreamNewOutputStream, motionPhotoMetadataLIZ.d);
                closeSilently(inputStreamNewInputStream);
                closeSilently(outputStreamNewOutputStream);
                return ErrorCode.OK.ordinal();
            } catch (IOException unused2) {
                outputStream = outputStreamNewOutputStream;
                outputStreamNewOutputStream = inputStreamNewInputStream;
                try {
                    int iOrdinal = ErrorCode.FILE_IO.ordinal();
                    closeSilently(outputStreamNewOutputStream);
                    closeSilently(outputStream);
                    return iOrdinal;
                } catch (Throwable th2) {
                    th = th2;
                    closeSilently(outputStreamNewOutputStream);
                    closeSilently(outputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = outputStreamNewOutputStream;
                outputStreamNewOutputStream = inputStreamNewInputStream;
                closeSilently(outputStreamNewOutputStream);
                closeSilently(outputStream);
                throw th;
            }
        }
        return ErrorCode.FILE_IO.ordinal();
    }

    public static C2177291A2y queryLivePhoto(Context context, Uri uri) throws Throwable {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Cursor cursor = null;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_id", "_data", "live_photo", "owner_package_name"}, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        C2177291A2y c2177291A2y = new C2177291A2y();
                        c2177291A2y.LIZ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0);
                        c2177291A2y.LIZIZ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(1);
                        c2177291A2y.LIZJ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(2);
                        c2177291A2y.LIZLLL = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(3);
                        postCheck(c2177291A2y);
                        closeSilently(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        return c2177291A2y;
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    closeSilently(cursor);
                    throw th;
                }
            }
        } catch (Exception unused2) {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        } catch (Throwable th2) {
            th = th2;
        }
        closeSilently(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
        return null;
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        int i;
        byte[] bArr = new byte[8192];
        while (j > 0 && (i = inputStream.read(bArr, 0, (int) Math.min(8192, j))) != -1) {
            outputStream.write(bArr, 0, i);
            j -= i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int exportVideo(String str, String str2, C1789750wZ8 c1789750wZ8) throws Throwable {
        OutputStream outputStream;
        MotionPhotoMetadata motionPhotoMetadataLIZ = C2177241A2t.LIZ(str);
        if (motionPhotoMetadataLIZ != null && motionPhotoMetadataLIZ.e > 0 && motionPhotoMetadataLIZ.d >= 0) {
            c1789750wZ8.LIZJ = motionPhotoMetadataLIZ.c;
            OutputStream outputStreamNewOutputStream = null;
            try {
                InputStream inputStreamNewInputStream = Files.newInputStream(FileSystems.getDefault().getPath(str, new String[0]), new OpenOption[0]);
                try {
                    inputStreamNewInputStream.skip(motionPhotoMetadataLIZ.d);
                    outputStreamNewOutputStream = Files.newOutputStream(FileSystems.getDefault().getPath(str2, new String[0]), StandardOpenOption.CREATE);
                    if (FileUtils.copy(inputStreamNewInputStream, outputStreamNewOutputStream) != motionPhotoMetadataLIZ.e) {
                        int iOrdinal = ErrorCode.OK.ordinal();
                        closeSilently(inputStreamNewInputStream);
                        closeSilently(outputStreamNewOutputStream);
                        return iOrdinal;
                    }
                    closeSilently(inputStreamNewInputStream);
                    closeSilently(outputStreamNewOutputStream);
                    return ErrorCode.OK.ordinal();
                } catch (IOException unused) {
                    outputStream = outputStreamNewOutputStream;
                    outputStreamNewOutputStream = inputStreamNewInputStream;
                    try {
                        int iOrdinal2 = ErrorCode.FILE_IO.ordinal();
                        closeSilently(outputStreamNewOutputStream);
                        closeSilently(outputStream);
                        return iOrdinal2;
                    } catch (Throwable th) {
                        th = th;
                        closeSilently(outputStreamNewOutputStream);
                        closeSilently(outputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = outputStreamNewOutputStream;
                    outputStreamNewOutputStream = inputStreamNewInputStream;
                    closeSilently(outputStreamNewOutputStream);
                    closeSilently(outputStream);
                    throw th;
                }
            } catch (IOException unused2) {
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        } else {
            return ErrorCode.FILE_IO.ordinal();
        }
    }

    public static boolean createMotionPhotoFile(String str, String str2, long j, boolean z, String str3, String str4, String str5, int i, int i2) {
        C2177221A2r c2177221A2r = new C2177221A2r();
        try {
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("motionphoto000");
            sb.append(i);
            map.put("com.android.camera.livephoto", String.format("%-28s", StringBuilderCache.release(sb)).replace(' ', '0'));
            if (C21693619oR.LIZ(str3, map, true) > 0) {
                boolean z2 = C21742519wK.LIZ;
                if (str != null) {
                    if (new File(str).exists()) {
                        c2177221A2r.LJFF = str;
                        if (str3 != null) {
                            if (new File(str3).exists()) {
                                c2177221A2r.LJI = str3;
                                if (str5 != null) {
                                    c2177221A2r.LIZ = str5;
                                    c2177221A2r.LIZJ = j;
                                    c2177221A2r.LJIIIIZZ = new File(str3).length();
                                    if (str2 != null && str2.startsWith("image/")) {
                                        c2177221A2r.LJ = str2;
                                    }
                                    if (str4 != null && str4.startsWith("video/")) {
                                        c2177221A2r.LIZLLL = str4;
                                    }
                                    c2177221A2r.LIZIZ = z;
                                    if (i > 0) {
                                        c2177221A2r.LJIIIZ = i;
                                    }
                                    c2177221A2r.LJIIJ = i2;
                                    ErrorCode errorCodeLIZ = c2177221A2r.LIZ();
                                    if (errorCodeLIZ == ErrorCode.OK) {
                                        C21742619wL.LIZ(c2177221A2r.LJIIJJI);
                                        C21742619wL.LIZ(c2177221A2r.LJIIL);
                                        return true;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("exportLivePhoto execute failed, errorCode:");
                                    sb2.append(errorCodeLIZ);
                                    throw new IOException(StringBuilderCache.release(sb2));
                                }
                                throw new InvalidParameterException("outputPath is null");
                            }
                            throw new FileNotFoundException("videoFile not found");
                        }
                        throw new InvalidParameterException("videoPath is null");
                    }
                    throw new FileNotFoundException("photoFile not found");
                }
                throw new InvalidParameterException("photoPath is null");
            }
            throw new IOException("exportLivePhoto appendExtendInfo failed");
        } catch (Throwable th) {
            boolean z3 = C21742519wK.LIZ;
            C21742619wL.LIZ(c2177221A2r.LJIIJJI);
            C21742619wL.LIZ(c2177221A2r.LJIIL);
            throw th;
        }
    }
}
