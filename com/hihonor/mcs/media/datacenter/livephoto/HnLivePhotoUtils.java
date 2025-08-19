package com.hihonor.mcs.media.datacenter.livephoto;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.media.MediaFileEx;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;

/* loaded from: classes30.dex */
public class HnLivePhotoUtils {
    public static boolean supportRotation;
    public static boolean supportRotationByOffset;

    static {
        boolean z;
        boolean z2 = true;
        try {
            if (MediaFileEx.class.getMethod("setVideoRotation", String.class, Integer.TYPE) != null) {
                z = true;
            } else {
                z = false;
            }
            supportRotation = z;
        } catch (Throwable unused) {
            supportRotation = false;
        }
        try {
            Class cls = Integer.TYPE;
            if (MediaFileEx.class.getMethod("setVideoRotation", String.class, cls, cls, cls) == null) {
                z2 = false;
            }
            supportRotationByOffset = z2;
        } catch (Throwable unused2) {
            supportRotationByOffset = false;
        }
    }

    public static void closeSilently(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    public static boolean checkMediaInfo(long[] jArr) {
        if (jArr != null && jArr.length == 3) {
            long j = jArr[0];
            long j2 = jArr[1];
            if (j > 0 && j2 > 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isLivePhoto(String str) {
        return isLivePhoto(new FileInputStream(new File(str)));
    }

    public static LivePhoto decode(String str) {
        return decode(new FileInputStream(str), getMediaInfo(new FileInputStream(str)));
    }

    public static InputStream extractImageStream(String str) {
        return extractImageStream(new FileInputStream(str), getMediaInfo(new FileInputStream(str)));
    }

    public static int[] getInfoFromTag(String str) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[vV](\\d+)_[fF](\\d+).*").matcher(str.trim());
        if (matcher.matches()) {
            return new int[]{parseIntSafely(matcher.group(1), -1), parseIntSafely(matcher.group(2), -1)};
        }
        return new int[0];
    }

    public static String getSightTrembleTag(LivePhoto livePhoto) {
        StringBuilder sb = new StringBuilder(20);
        sb.append(livePhoto.getStart());
        sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        sb.append(livePhoto.getDuration());
        int length = 20 - sb.length();
        for (int i = 0; i < length; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String getVersionPositionTag(long j) {
        Object objValueOf;
        StringBuilder sb = new StringBuilder(20);
        sb.append("v2_f");
        if (j < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0");
            sb2.append(j);
            objValueOf = StringBuilderCache.release(sb2);
        } else {
            objValueOf = Long.valueOf(j);
        }
        sb.append(objValueOf);
        int length = 20 - sb.length();
        for (int i = 0; i < length; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String getVideoInfoTag(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LIVE_");
        sb.append(j + 20);
        String strRelease = StringBuilderCache.release(sb);
        StringBuffer stringBuffer = new StringBuffer(20);
        stringBuffer.append(strRelease);
        int length = 20 - stringBuffer.length();
        for (int i = 0; i < length; i++) {
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    public static long[] getMetadataPlayInfos(InputStream inputStream) {
        byte[] bArr = new byte[20];
        if (inputStream.read(bArr) != 20) {
            return null;
        }
        if (new String(bArr, "UTF-8").trim().split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR).length < 2) {
            return null;
        }
        long[] jArr = {0, 0};
        try {
            jArr[0] = Integer.parseInt(r2[0]);
            jArr[1] = Integer.parseInt(r2[1]);
        } catch (NumberFormatException unused) {
        }
        long j = jArr[0];
        if (j < 0 || jArr[1] <= j) {
            jArr[0] = 0;
            jArr[1] = 500;
        }
        return jArr;
    }

    public static boolean isLivePhoto(InputStream inputStream) {
        if (inputStream == null) {
            return false;
        }
        try {
            long jAvailable = inputStream.available();
            if (jAvailable < 60) {
                return false;
            }
            inputStream.skip(jAvailable - 20);
            byte[] bArr = new byte[20];
            if (inputStream.read(bArr) != 20) {
                return false;
            }
            if (!new String(bArr, "UTF-8").trim().startsWith("LIVE_")) {
                return false;
            }
            closeSilently(inputStream);
            return true;
        } finally {
            closeSilently(inputStream);
        }
    }

    public static InputStream extractVideoStream(String str) throws Throwable {
        long[] mediaInfo = getMediaInfo(new FileInputStream(str));
        File file = null;
        if (!checkMediaInfo(mediaInfo)) {
            return null;
        }
        int i = (int) mediaInfo[2];
        if (supportRotation && i <= 2) {
            int imageRotation = MediaUtils.getImageRotation(str);
            if (imageRotation != 1 && imageRotation != 0) {
                try {
                    File fileCreateTmpFile = Utils.createTmpFile();
                    if (fileCreateTmpFile == null) {
                        Utils.deleteFile(fileCreateTmpFile);
                        return null;
                    }
                    try {
                        if (!extractVideo(new FileInputStream(str), mediaInfo, fileCreateTmpFile)) {
                            Utils.deleteFile(fileCreateTmpFile);
                            return null;
                        }
                        if (!MediaUtils.rotateVideoWithImgRotationForDecode(fileCreateTmpFile, imageRotation)) {
                            Utils.deleteFile(fileCreateTmpFile);
                            return null;
                        }
                        InputStream inputStreamCreateInputStream = createInputStream(new FileInputStream(fileCreateTmpFile), fileCreateTmpFile.length());
                        Utils.deleteFile(fileCreateTmpFile);
                        return inputStreamCreateInputStream;
                    } catch (Throwable th) {
                        th = th;
                        file = fileCreateTmpFile;
                        Utils.deleteFile(file);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                return extractVideoStream(new FileInputStream(str), mediaInfo);
            }
        } else {
            return extractVideoStream(new FileInputStream(str), mediaInfo);
        }
    }

    public static long[] getMediaInfo(InputStream inputStream) {
        long jAvailable;
        int i;
        long j;
        long j2;
        if (inputStream == null) {
            closeSilently(inputStream);
            return null;
        }
        try {
            jAvailable = inputStream.available();
        } catch (NumberFormatException unused) {
        } catch (Throwable th) {
            closeSilently(inputStream);
            throw th;
        }
        if (jAvailable < 60) {
            closeSilently(inputStream);
            return null;
        }
        inputStream.skip(((jAvailable - 20) - 20) - 20);
        byte[] bArr = new byte[20];
        if (inputStream.read(bArr) != 20) {
            closeSilently(inputStream);
            return null;
        }
        int[] infoFromTag = getInfoFromTag(new String(bArr, StandardCharsets.UTF_8).trim());
        if (infoFromTag.length == 2) {
            i = infoFromTag[0];
        } else {
            i = -1;
        }
        inputStream.skip(20L);
        byte[] bArr2 = new byte[20];
        if (inputStream.read(bArr2) != 20) {
            closeSilently(inputStream);
            return null;
        }
        String strTrim = new String(bArr2, "UTF-8").trim();
        if (strTrim.startsWith("LIVE_")) {
            String[] strArrSplit = strTrim.split("_");
            if (strArrSplit.length <= 1) {
                closeSilently(inputStream);
                return null;
            }
            if (i == -1) {
                j = Long.parseLong(strArrSplit[1]);
                j2 = jAvailable - j;
            } else {
                j = Long.parseLong(strArrSplit[1]) - 20;
                j2 = (jAvailable - j) - 20;
            }
            long[] jArr = {(j2 - 20) - 20, j, i};
            closeSilently(inputStream);
            return jArr;
        }
        closeSilently(inputStream);
        return null;
    }

    public static InputStream getJpegData(InputStream inputStream, long j) {
        return createInputStream(inputStream, j);
    }

    public static InputStream getVideoData(InputStream inputStream, long j) {
        return createInputStream(inputStream, j);
    }

    public static boolean isLivePhoto(Context context, Uri uri) {
        return isLivePhoto(context.getContentResolver().openInputStream(uri));
    }

    public static int parseIntSafely(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static LivePhoto decode(Context context, Uri uri) throws FileNotFoundException {
        ContentResolver contentResolver = context.getContentResolver();
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        return decode(contentResolver.openInputStream(uri), getMediaInfo(inputStreamOpenInputStream));
    }

    public static InputStream extractImageStream(Context context, Uri uri) throws FileNotFoundException {
        ContentResolver contentResolver = context.getContentResolver();
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        return extractImageStream(contentResolver.openInputStream(uri), getMediaInfo(inputStreamOpenInputStream));
    }

    public static boolean encode(File file, LivePhoto livePhoto) throws IOException {
        long jSaveInputStreamToFile;
        InputStream photo = livePhoto.getPhoto();
        InputStream video = livePhoto.getVideo();
        long jSaveInputStreamToFile2 = Utils.saveInputStreamToFile(photo, file, false);
        if (supportRotation) {
            jSaveInputStreamToFile = encodeVideoRotated(file, video);
            if (jSaveInputStreamToFile == 0) {
                return false;
            }
        } else {
            jSaveInputStreamToFile = Utils.saveInputStreamToFile(video, file, true);
        }
        long jSaveMetaDataToFile = saveMetaDataToFile(livePhoto, file, jSaveInputStreamToFile);
        if (jSaveInputStreamToFile2 <= 0 || jSaveInputStreamToFile <= 0 || jSaveMetaDataToFile <= 0) {
            return false;
        }
        return true;
    }

    public static boolean extractImage(String str, File file) {
        return extractImage(new FileInputStream(str), getMediaInfo(new FileInputStream(str)), file);
    }

    public static InputStream extractVideoStream(InputStream inputStream, long[] jArr) {
        if (inputStream == null) {
            return null;
        }
        try {
            long j = jArr[0];
            long j2 = jArr[1];
            if (inputStream.skip(j) != j) {
                return null;
            }
            return getVideoData(inputStream, j2);
        } finally {
            closeSilently(inputStream);
        }
    }

    public static String getMetadata(LivePhoto livePhoto, long j) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(getVersionPositionTag(livePhoto.getFrameIndex()));
        sb.append(getSightTrembleTag(livePhoto));
        sb.append(getVideoInfoTag(j));
        return sb.toString();
    }

    public static int getMetadataFrameIndex(InputStream inputStream, int i) {
        if (i == -1) {
            return 0;
        }
        byte[] bArr = new byte[20];
        if (inputStream.read(bArr) != 20) {
            return -1;
        }
        int[] infoFromTag = getInfoFromTag(new String(bArr, StandardCharsets.UTF_8).trim());
        if (infoFromTag.length != 2) {
            return -1;
        }
        return infoFromTag[1];
    }

    public static boolean rotateVideo(InputStream inputStream, File file) {
        if (inputStream == null) {
            return false;
        }
        try {
            int imageRotation = MediaUtils.getImageRotation(inputStream);
            if (imageRotation == 1 || imageRotation == 0) {
                return true;
            }
            return MediaUtils.rotateVideoWithImgRotationForDecode(file, imageRotation);
        } catch (Exception unused) {
            return false;
        } finally {
            closeSilently(inputStream);
        }
    }

    public static InputStream createInputStream(InputStream inputStream, long j) throws Throwable {
        int i = 32768;
        byte[] bArr = new byte[32768];
        if (j < 32768) {
            i = (int) j;
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i2 = inputStream.read(bArr, 0, i);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i2);
                    j -= i2;
                    if (j > 0 && j < 32768) {
                        i = (int) j;
                    } else if (j <= 0) {
                        break;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    closeSilently(byteArrayOutputStream);
                    closeSilently(inputStream);
                    throw th;
                }
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
            closeSilently(byteArrayOutputStream2);
            closeSilently(inputStream);
            return byteArrayInputStream;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static LivePhoto decode(InputStream inputStream, long[] jArr) {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                if (!checkMediaInfo(jArr)) {
                    return null;
                }
                long j = jArr[0];
                long j2 = jArr[1];
                long j3 = j + j2;
                if (inputStream.skip(j3) != j3) {
                    return null;
                }
                int metadataFrameIndex = getMetadataFrameIndex(inputStream, (int) jArr[2]);
                if (metadataFrameIndex < 0) {
                    return null;
                }
                long[] metadataPlayInfos = getMetadataPlayInfos(inputStream);
                if (metadataPlayInfos == null) {
                    return null;
                }
                LivePhoto livePhoto = new LivePhoto();
                livePhoto.setVideoOffset(j);
                livePhoto.setVideoLength(j2);
                livePhoto.setFrameIndex(metadataFrameIndex);
                livePhoto.setStart(metadataPlayInfos[0]);
                livePhoto.setDuration(metadataPlayInfos[1]);
                return livePhoto;
            } catch (IOException e) {
                throw new IOException(e.getMessage());
            }
        } finally {
            closeSilently(inputStream);
        }
    }

    public static long encodeVideoRotated(File file, InputStream inputStream) throws IOException {
        long jSaveInputStreamToFile;
        File fileCreateTmpFile = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                int imageRotation = MediaUtils.getImageRotation(file.getCanonicalPath());
                if (imageRotation != 1 && imageRotation != 0) {
                    if (supportRotationByOffset) {
                        long length = file.length();
                        long jSaveInputStreamToFile2 = Utils.saveInputStreamToFile(inputStream, fileOutputStream);
                        MediaUtils.rotateVideoWithImgRotationForEncode(file, imageRotation, (int) length, (int) (length + jSaveInputStreamToFile2));
                        fileOutputStream.close();
                        return jSaveInputStreamToFile2;
                    }
                    fileCreateTmpFile = Utils.createTmpFile();
                    if (fileCreateTmpFile != null) {
                        if (Utils.saveInputStreamToFile(inputStream, fileCreateTmpFile, false) == inputStream.available()) {
                            MediaUtils.rotateVideoWithImgRotationForEncode(fileCreateTmpFile, imageRotation);
                            jSaveInputStreamToFile = Utils.saveInputStreamToFile(new FileInputStream(fileCreateTmpFile), fileOutputStream);
                        }
                    }
                    fileOutputStream.close();
                    return 0L;
                }
                jSaveInputStreamToFile = Utils.saveInputStreamToFile(inputStream, fileOutputStream);
                fileOutputStream.close();
                return jSaveInputStreamToFile;
            } finally {
            }
        } finally {
            Utils.deleteFile((File) null);
            Utils.closeSilently(inputStream);
        }
    }

    public static InputStream extractImageStream(InputStream inputStream, long[] jArr) {
        if (inputStream == null) {
            return null;
        }
        try {
            if (!checkMediaInfo(jArr)) {
                return null;
            }
            return getJpegData(inputStream, jArr[0]);
        } finally {
            closeSilently(inputStream);
        }
    }

    public static boolean extractVideo(String str, File file) {
        long[] mediaInfo = getMediaInfo(new FileInputStream(str));
        if (!checkMediaInfo(mediaInfo)) {
            return false;
        }
        boolean zExtractVideo = extractVideo(new FileInputStream(str), mediaInfo, file);
        int i = (int) mediaInfo[2];
        if (supportRotation && zExtractVideo && i <= 2) {
            return rotateVideo(new FileInputStream(str), file);
        }
        return zExtractVideo;
    }

    public static InputStream extractVideoStream(Context context, Uri uri) throws Throwable {
        ContentResolver contentResolver = context.getContentResolver();
        long[] mediaInfo = getMediaInfo(contentResolver.openInputStream(uri));
        File file = null;
        if (!checkMediaInfo(mediaInfo)) {
            return null;
        }
        int i = (int) mediaInfo[2];
        if (supportRotation && i <= 2) {
            int imageRotation = MediaUtils.getImageRotation(uri, context);
            if (imageRotation != 1 && imageRotation != 0) {
                try {
                    File fileCreateTmpFile = Utils.createTmpFile();
                    if (fileCreateTmpFile == null) {
                        Utils.deleteFile(fileCreateTmpFile);
                        return null;
                    }
                    try {
                        if (!extractVideo(contentResolver.openInputStream(uri), mediaInfo, fileCreateTmpFile)) {
                            Utils.deleteFile(fileCreateTmpFile);
                            return null;
                        }
                        if (!MediaUtils.rotateVideoWithImgRotationForDecode(fileCreateTmpFile, imageRotation)) {
                            Utils.deleteFile(fileCreateTmpFile);
                            return null;
                        }
                        InputStream inputStreamCreateInputStream = createInputStream(new FileInputStream(fileCreateTmpFile), fileCreateTmpFile.length());
                        Utils.deleteFile(fileCreateTmpFile);
                        return inputStreamCreateInputStream;
                    } catch (Throwable th) {
                        th = th;
                        file = fileCreateTmpFile;
                        Utils.deleteFile(file);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                return extractVideoStream(contentResolver.openInputStream(uri), mediaInfo);
            }
        } else {
            return extractVideoStream(contentResolver.openInputStream(uri), mediaInfo);
        }
    }

    public static boolean extractImage(Context context, Uri uri, File file) throws FileNotFoundException {
        ContentResolver contentResolver = context.getContentResolver();
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return false;
        }
        return extractImage(contentResolver.openInputStream(uri), getMediaInfo(inputStreamOpenInputStream), file);
    }

    public static boolean extractVideo(Context context, Uri uri, File file) {
        ContentResolver contentResolver = context.getContentResolver();
        long[] mediaInfo = getMediaInfo(contentResolver.openInputStream(uri));
        if (!checkMediaInfo(mediaInfo)) {
            return false;
        }
        boolean zExtractVideo = extractVideo(contentResolver.openInputStream(uri), mediaInfo, file);
        int i = (int) mediaInfo[2];
        if (supportRotation && zExtractVideo && i <= 2) {
            return rotateVideo(contentResolver.openInputStream(uri), file);
        }
        return zExtractVideo;
    }

    public static int saveMetaDataToFile(LivePhoto livePhoto, File file, long j) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            String metadata = getMetadata(livePhoto, j);
            fileOutputStream.write(metadata.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.flush();
            int length = metadata.length();
            fileOutputStream.close();
            return length;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static boolean extractImage(InputStream inputStream, long[] jArr, File file) {
        if (inputStream == null || file == null) {
            return false;
        }
        try {
            if (!checkMediaInfo(jArr)) {
                return false;
            }
            return saveToFile(inputStream, jArr[0], file);
        } finally {
            closeSilently(inputStream);
        }
    }

    public static boolean saveToFile(InputStream inputStream, long j, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            if (!file.exists() && !file.createNewFile()) {
                closeSilently(inputStream);
                closeSilently(null);
                return false;
            }
            int i = 32768;
            byte[] bArr = new byte[32768];
            if (j < 32768) {
                i = (int) j;
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            while (true) {
                try {
                    int i2 = inputStream.read(bArr, 0, i);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i2);
                    j -= i2;
                    if (j <= 0) {
                        break;
                    }
                    if (j < 32768) {
                        i = (int) j;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    closeSilently(inputStream);
                    closeSilently(fileOutputStream);
                    throw th;
                }
            }
            closeSilently(inputStream);
            closeSilently(fileOutputStream2);
            return true;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean extractVideo(InputStream inputStream, long[] jArr, File file) {
        if (inputStream == null || file == null) {
            return false;
        }
        try {
            long j = jArr[0];
            long j2 = jArr[1];
            if (inputStream.skip(j) != j) {
                return false;
            }
            return saveToFile(inputStream, j2, file);
        } finally {
            closeSilently(inputStream);
        }
    }
}
