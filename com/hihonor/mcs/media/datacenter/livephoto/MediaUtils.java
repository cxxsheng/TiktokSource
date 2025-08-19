package com.hihonor.mcs.media.datacenter.livephoto;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.media.HeifUtilsEx;
import com.hihonor.android.media.MediaFileEx;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

/* loaded from: classes30.dex */
public class MediaUtils {
    public static int com_hihonor_mcs_media_datacenter_livephoto_MediaUtils_532098953_android_media_ExifInterface_getAttributeInt(ExifInterface exifInterface, String str, int i) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, i);
        }
        Object[] objArr = {str, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(532098953);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, i);
    }

    public static int getImageRotation(InputStream inputStream) {
        if (inputStream == null) {
            return -1;
        }
        return com_hihonor_mcs_media_datacenter_livephoto_MediaUtils_532098953_android_media_ExifInterface_getAttributeInt(new ExifInterface(inputStream), "Orientation", 1);
    }

    public static boolean isLivePhoto(InputStream inputStream) {
        XmpInfo xmpInfo;
        if (inputStream == null || (xmpInfo = XmpParser.getXmpInfo(inputStream)) == null || xmpInfo.getMotionPhoto() != 1) {
            return false;
        }
        return true;
    }

    public static VideoData retrieveVideoMetadata(String str) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            VideoData videoDataRetrieveVideoMetadata = retrieveVideoMetadata(mediaMetadataRetriever);
            mediaMetadataRetriever.close();
            return videoDataRetrieveVideoMetadata;
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static int getImageRotation(String str) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int imageRotation = getImageRotation(fileInputStream);
                fileInputStream.close();
                return imageRotation;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        throw new NullPointerException("path is empty");
    }

    public static VideoData retrieveVideoMetadata(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        int i;
        int i2;
        long j = Long.parseLong(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9));
        if (TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24))) {
            i = 0;
        } else {
            i = Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24));
        }
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 32);
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata)) {
            i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
        } else {
            i2 = 0;
        }
        return new VideoData(j, i, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 12));
    }

    public static ByteArrayInputStream convertHeifToJpg(InputStream inputStream) throws Throwable {
        File fileCreateTmpFile;
        String strRelease;
        try {
            fileCreateTmpFile = Utils.createTmpFile();
        } catch (IOException unused) {
            strRelease = null;
            fileCreateTmpFile = null;
        } catch (Throwable th) {
            th = th;
            fileCreateTmpFile = null;
            strRelease = null;
        }
        if (fileCreateTmpFile == null) {
            Utils.deleteFile(fileCreateTmpFile);
            Utils.deleteFile((String) null);
            return null;
        }
        try {
        } catch (IOException unused2) {
            strRelease = null;
        } catch (Throwable th2) {
            th = th2;
            strRelease = null;
        }
        if (Utils.saveInputStreamToFile(inputStream, fileCreateTmpFile, false) <= 0) {
            Utils.deleteFile(fileCreateTmpFile);
            Utils.deleteFile((String) null);
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCreateTmpFile.getCanonicalPath());
        sb.append(".jpg");
        strRelease = StringBuilderCache.release(sb);
        try {
        } catch (IOException unused3) {
        } catch (Throwable th3) {
            th = th3;
            Utils.deleteFile(fileCreateTmpFile);
            Utils.deleteFile(strRelease);
            throw th;
        }
        if (HeifUtilsEx.convertHeifToJpg(fileCreateTmpFile.getCanonicalPath(), strRelease) != 0) {
            Utils.deleteFile(fileCreateTmpFile);
            Utils.deleteFile(strRelease);
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Files.readAllBytes(Paths.get(strRelease, new String[0])));
            Utils.deleteFile(fileCreateTmpFile);
            Utils.deleteFile(strRelease);
            return byteArrayInputStream;
        }
        Utils.deleteFile(fileCreateTmpFile);
        Utils.deleteFile(strRelease);
        return null;
    }

    public static String getImgMimeType(InputStream inputStream, Rect rect) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream, rect, options);
        return options.outMimeType;
    }

    public static int calculateActualRotation(int i, int i2) {
        if (i != 3) {
            if (i != 6) {
                if (i == 8) {
                    i2 += 270;
                }
            } else {
                i2 += 90;
            }
        } else {
            i2 += 180;
        }
        return i2 % 360;
    }

    public static int calculateExportDegrees(int i, int i2) {
        if (i != 3) {
            if (i != 6) {
                if (i == 8) {
                    i2 -= 270;
                }
            } else {
                i2 -= 90;
            }
        } else {
            i2 -= 180;
        }
        return (i2 + 360) % 360;
    }

    public static boolean rotateVideoWithImgRotationForDecode(File file, int i) {
        if (MediaFileEx.setVideoRotation(file.getCanonicalPath(), calculateActualRotation(i, retrieveVideoMetadata(file.getCanonicalPath()).getRotation())) == 0) {
            return true;
        }
        return false;
    }

    public static boolean rotateVideoWithImgRotationForEncode(File file, int i) {
        if (MediaFileEx.setVideoRotation(file.getCanonicalPath(), calculateExportDegrees(i, retrieveVideoMetadata(file.getCanonicalPath()).getRotation())) == 0) {
            return true;
        }
        return false;
    }

    public static long skipStream(InputStream inputStream, int i) throws IOException {
        if (inputStream == null || i <= 0 || inputStream.available() < i) {
            return 0L;
        }
        long j = 0;
        while (true) {
            long j2 = i;
            if (j >= j2) {
                break;
            }
            long jSkip = inputStream.skip(j2 - j);
            if (jSkip == 0) {
                break;
            }
            j += jSkip;
        }
        return j;
    }

    public static int getImageRotation(Uri uri, Context context) throws IOException {
        if (context == null) {
            return -1;
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        try {
            int imageRotation = getImageRotation(inputStreamOpenInputStream);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return imageRotation;
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static int calculateFrameIndex(long j, long j2, int i) {
        if (j2 != 0 && i != 0) {
            if (j >= j2) {
                return i;
            }
            return (int) Math.round((j / j2) * i);
        }
        return 0;
    }

    public static long calculateTimeStamp(long j, long j2, int i) {
        if (j <= 0 || i == 0) {
            return 0L;
        }
        if (j >= i) {
            return j2;
        }
        return Math.round((j2 / i) * j);
    }

    public static VideoData retrieveVideoMetadata(FileInputStream fileInputStream, long j, long j2) throws IOException {
        if (j2 != 0) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(fileInputStream.getFD(), j, j2);
                VideoData videoDataRetrieveVideoMetadata = retrieveVideoMetadata(mediaMetadataRetriever);
                mediaMetadataRetriever.close();
                return videoDataRetrieveVideoMetadata;
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        throw new IOException("file length invalid");
    }

    public static boolean rotateVideoWithImgRotationForEncode(File file, int i, int i2, int i3) throws IOException {
        boolean z;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            if (MediaFileEx.setVideoRotation(file.getCanonicalPath(), calculateExportDegrees(i, retrieveVideoMetadata(fileInputStream, i2, i3 - i2).getRotation()), i2, i3) != 0) {
                z = false;
            } else {
                z = true;
            }
            fileInputStream.close();
            return z;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
