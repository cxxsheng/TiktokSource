package com.hihonor.mcs.media.datacenter.livephoto;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes30.dex */
public class MotionPhotoUtils {
    public static InputStream extractImageStream(String str) {
        return extractImageStream(new FileInputStream(str));
    }

    public static InputStream extractVideoStream(String str) {
        return extractVideoStream(new FileInputStream(str));
    }

    public static LivePhoto decode(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            LivePhoto livePhotoDecode = decode(fileInputStream);
            fileInputStream.close();
            return livePhotoDecode;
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

    public static boolean isLivePhoto(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        try {
            boolean zIsLivePhoto = MediaUtils.isLivePhoto(fileInputStream);
            fileInputStream.close();
            return zIsLivePhoto;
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

    public static LivePhoto decode(FileInputStream fileInputStream) throws IOException {
        if (fileInputStream == null) {
            return null;
        }
        int iAvailable = fileInputStream.available();
        XmpInfo xmpInfo = XmpParser.getXmpInfo(fileInputStream);
        if (xmpInfo == null || xmpInfo.getMotionPhoto() == 0) {
            return null;
        }
        int motionPhotoVideoLength = xmpInfo.getMotionPhotoVideoLength();
        long j = iAvailable - motionPhotoVideoLength;
        long j2 = motionPhotoVideoLength;
        VideoData videoDataRetrieveVideoMetadata = MediaUtils.retrieveVideoMetadata(fileInputStream, j, j2);
        adjustXmpPresentationTimestampUs(xmpInfo, videoDataRetrieveVideoMetadata);
        int iCalculateFrameIndex = MediaUtils.calculateFrameIndex(xmpInfo.getMotionPhotoPresentationTimestampUs() / 1000, videoDataRetrieveVideoMetadata.getDuration(), videoDataRetrieveVideoMetadata.getFrameCount());
        LivePhoto livePhoto = new LivePhoto();
        livePhoto.setStart(xmpInfo.getVideoStartUs() / 1000);
        livePhoto.setDuration((xmpInfo.getVideoEndUs() - xmpInfo.getVideoStartUs()) / 1000);
        livePhoto.setFrameIndex(iCalculateFrameIndex);
        livePhoto.setVideoOffset(j);
        livePhoto.setVideoLength(j2);
        return livePhoto;
    }

    public static InputStream extractImageStream(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    File fileCreateTmpFile = Utils.createTmpFile();
                    if (fileCreateTmpFile != null) {
                        try {
                            if (extractImage(inputStream, fileCreateTmpFile)) {
                                Utils.saveInputStreamToFile(new FileInputStream(fileCreateTmpFile), byteArrayOutputStream);
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.close();
                                Utils.deleteFile(fileCreateTmpFile);
                                Utils.closeSilently(inputStream);
                                return byteArrayInputStream;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    byteArrayOutputStream.close();
                    Utils.deleteFile(fileCreateTmpFile);
                    Utils.closeSilently(inputStream);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException unused) {
                Utils.deleteFile((File) null);
                Utils.closeSilently(inputStream);
                return null;
            } catch (Throwable th4) {
                th = th4;
                Utils.deleteFile((File) null);
                Utils.closeSilently(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            Utils.deleteFile((File) null);
            Utils.closeSilently(inputStream);
            return null;
        } catch (Throwable th5) {
            th = th5;
            Utils.deleteFile((File) null);
            Utils.closeSilently(inputStream);
            throw th;
        }
    }

    public static InputStream extractVideoStream(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                bufferedInputStream.mark(UserPublishActiveness.INVALID_VALUE);
                XmpInfo xmpInfo = XmpParser.getXmpInfo(bufferedInputStream);
                if (xmpInfo != null && xmpInfo.getMotionPhoto() != 0) {
                    int motionPhotoVideoLength = xmpInfo.getMotionPhotoVideoLength();
                    byte[] bArr = new byte[motionPhotoVideoLength];
                    bufferedInputStream.reset();
                    writeVideoStream(bufferedInputStream, bArr, motionPhotoVideoLength);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    bufferedInputStream.close();
                    return byteArrayInputStream;
                }
                bufferedInputStream.close();
                return null;
            } finally {
            }
        } finally {
            Utils.closeSilently(inputStream);
        }
    }

    public static BufferedInputStream getJpegStream(LivePhoto livePhoto) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(livePhoto.getPhoto());
            try {
                bufferedInputStream.mark(UserPublishActiveness.INVALID_VALUE);
                String imgMimeType = MediaUtils.getImgMimeType(bufferedInputStream, null);
                if (!"image/jpeg".equals(imgMimeType) && !"image/heic".equals(imgMimeType) && !"image/heif".equals(imgMimeType)) {
                    Utils.closeSilently(bufferedInputStream);
                    return null;
                }
                bufferedInputStream.reset();
                if (!"image/heic".equals(imgMimeType) && !"image/heif".equals(imgMimeType)) {
                    return bufferedInputStream;
                }
                ByteArrayInputStream byteArrayInputStreamConvertHeifToJpg = MediaUtils.convertHeifToJpg(bufferedInputStream);
                if (byteArrayInputStreamConvertHeifToJpg == null) {
                    Utils.closeSilently(bufferedInputStream);
                    return null;
                }
                BufferedInputStream bufferedInputStream3 = new BufferedInputStream(byteArrayInputStreamConvertHeifToJpg);
                Utils.closeSilently(bufferedInputStream);
                return bufferedInputStream3;
            } catch (IOException unused) {
                Utils.closeSilently(bufferedInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                Utils.closeSilently(bufferedInputStream2);
                throw th;
            }
        } catch (IOException unused2) {
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean extractImage(String str, File file) {
        if (file == null) {
            return false;
        }
        return extractImage(new FileInputStream(str), file);
    }

    public static boolean extractVideo(String str, File file) {
        if (file == null) {
            return false;
        }
        return extractVideo(new FileInputStream(str), file);
    }

    public static void adjustXmpPresentationTimestampUs(XmpInfo xmpInfo, VideoData videoData) {
        if (xmpInfo.getMotionPhotoPresentationTimestampUs() == -1) {
            xmpInfo.setMotionPhotoPresentationTimestampUs((videoData.getDuration() * 1000) / 2);
        }
    }

    public static InputStream extractImageStream(Context context, Uri uri) {
        return extractImageStream(context.getContentResolver().openInputStream(uri));
    }

    public static InputStream extractVideoStream(Context context, Uri uri) {
        return extractVideoStream(context.getContentResolver().openInputStream(uri));
    }

    public static boolean isLivePhoto(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        try {
            boolean zIsLivePhoto = MediaUtils.isLivePhoto(inputStreamOpenInputStream);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return zIsLivePhoto;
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

    public static LivePhoto decode(Context context, Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        try {
            LivePhoto livePhotoDecode = decode((FileInputStream) inputStreamOpenInputStream);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return livePhotoDecode;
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

    public static boolean extractVideo(InputStream inputStream, File file) {
        boolean z = false;
        if (inputStream == null) {
            return false;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedInputStream.mark(UserPublishActiveness.INVALID_VALUE);
                    XmpInfo xmpInfo = XmpParser.getXmpInfo(bufferedInputStream);
                    if (xmpInfo != null && xmpInfo.getMotionPhoto() != 0) {
                        int motionPhotoVideoLength = xmpInfo.getMotionPhotoVideoLength();
                        bufferedInputStream.reset();
                        if (Utils.saveTailInputStreamToFile(bufferedInputStream, fileOutputStream, motionPhotoVideoLength) == motionPhotoVideoLength) {
                            z = true;
                        }
                        fileOutputStream.close();
                        bufferedInputStream.close();
                        return z;
                    }
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    return false;
                } finally {
                }
            } finally {
            }
        } finally {
            Utils.closeSilently(inputStream);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean encode(java.io.File r11, com.hihonor.mcs.media.datacenter.livephoto.LivePhoto r12) throws java.lang.Throwable {
        /*
            r8 = 0
            java.io.BufferedInputStream r6 = getJpegStream(r12)     // Catch: java.lang.Throwable -> Lcd
            r5 = 0
            if (r6 != 0) goto Ld
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r8)
            goto L92
        Ld:
            java.io.File r4 = com.hihonor.mcs.media.datacenter.livephoto.Utils.createTmpFile()     // Catch: java.lang.Throwable -> Lc0
            if (r4 != 0) goto L17
            r6.close()     // Catch: java.lang.Throwable -> L44
            goto L8f
        L17:
            java.io.InputStream r0 = r12.getVideo()     // Catch: java.lang.Throwable -> Lbc
            com.hihonor.mcs.media.datacenter.livephoto.Utils.saveInputStreamToFile(r0, r4, r5)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = r4.getCanonicalPath()     // Catch: java.lang.Throwable -> Lbc
            com.hihonor.mcs.media.datacenter.livephoto.VideoData r10 = com.hihonor.mcs.media.datacenter.livephoto.MediaUtils.retrieveVideoMetadata(r0)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = "video/mp4"
            java.lang.String r0 = r10.getMimeType()     // Catch: java.lang.Throwable -> Lbc
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lbc
            if (r0 != 0) goto L48
            java.lang.String r1 = "video/quicktime"
            java.lang.String r0 = r10.getMimeType()     // Catch: java.lang.Throwable -> Lbc
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lbc
            if (r0 != 0) goto L48
            r6.close()     // Catch: java.lang.Throwable -> L44
            goto L8f
        L44:
            r1 = move-exception
            r7 = r8
            goto Ld1
        L48:
            int r0 = r12.getFrameIndex()     // Catch: java.lang.Throwable -> Lbc
            long r2 = (long) r0     // Catch: java.lang.Throwable -> Lbc
            long r0 = r10.getDuration()     // Catch: java.lang.Throwable -> Lbc
            int r7 = r10.getFrameCount()     // Catch: java.lang.Throwable -> Lbc
            long r2 = com.hihonor.mcs.media.datacenter.livephoto.MediaUtils.calculateTimeStamp(r2, r0, r7)     // Catch: java.lang.Throwable -> Lbc
            com.hihonor.mcs.media.datacenter.livephoto.JpegLiveCreator r7 = new com.hihonor.mcs.media.datacenter.livephoto.JpegLiveCreator     // Catch: java.lang.Throwable -> Lbc
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lbc
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lbc
            r7.<init>(r6, r0, r11)     // Catch: java.lang.Throwable -> Lbc
            long r0 = r12.getStart()     // Catch: java.lang.Throwable -> Lba
            int r9 = (int) r0     // Catch: java.lang.Throwable -> Lba
            long r0 = r12.getDuration()     // Catch: java.lang.Throwable -> Lba
            int r8 = (int) r0     // Catch: java.lang.Throwable -> Lba
            int r1 = (int) r2     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = r10.getMimeType()     // Catch: java.lang.Throwable -> Lba
            boolean r0 = r7.writeJpegData(r9, r8, r1, r0)     // Catch: java.lang.Throwable -> Lba
            if (r0 != 0) goto L7f
            r6.close()     // Catch: java.lang.Throwable -> Ld0
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r4)
            goto L8b
        L7f:
            boolean r0 = r7.writeVideoData()     // Catch: java.lang.Throwable -> Lba
            if (r0 != 0) goto La1
            r6.close()     // Catch: java.lang.Throwable -> Ld0
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r4)
        L8b:
            r7.release()
            goto L92
        L8f:
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r4)
        L92:
            java.io.InputStream r0 = r12.getPhoto()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            java.io.InputStream r0 = r12.getVideo()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            return r5
        La1:
            r6.close()     // Catch: java.lang.Throwable -> Ld0
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r4)
            r7.release()
            java.io.InputStream r0 = r12.getPhoto()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            java.io.InputStream r0 = r12.getVideo()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            r0 = 1
            return r0
        Lba:
            r1 = move-exception
            goto Lbe
        Lbc:
            r1 = move-exception
            r7 = r8
        Lbe:
            r8 = r4
            goto Lc2
        Lc0:
            r1 = move-exception
            r7 = r8
        Lc2:
            r6.close()     // Catch: java.lang.Throwable -> Lc6
            goto Lca
        Lc6:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> Lcb
        Lca:
            throw r1     // Catch: java.lang.Throwable -> Lcb
        Lcb:
            r1 = move-exception
            goto Ld2
        Lcd:
            r1 = move-exception
            r7 = r8
            goto Ld2
        Ld0:
            r1 = move-exception
        Ld1:
            r8 = r4
        Ld2:
            com.hihonor.mcs.media.datacenter.livephoto.Utils.deleteFile(r8)
            if (r7 == 0) goto Lda
            r7.release()
        Lda:
            java.io.InputStream r0 = r12.getPhoto()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            java.io.InputStream r0 = r12.getVideo()
            com.hihonor.mcs.media.datacenter.livephoto.Utils.closeSilently(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.mcs.media.datacenter.livephoto.MotionPhotoUtils.encode(java.io.File, com.hihonor.mcs.media.datacenter.livephoto.LivePhoto):boolean");
    }

    public static boolean extractImage(InputStream inputStream, File file) throws Throwable {
        ByteArrayInputStream byteArrayInputStreamConvertHeifToJpg;
        if (inputStream == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                bufferedInputStream2.mark(UserPublishActiveness.INVALID_VALUE);
                String imgMimeType = MediaUtils.getImgMimeType(bufferedInputStream2, null);
                if ("image/jpeg".equals(imgMimeType) || "image/heic".equals(imgMimeType) || "image/heif".equals(imgMimeType)) {
                    bufferedInputStream2.reset();
                    if (!"image/heic".equals(imgMimeType) && !"image/heif".equals(imgMimeType)) {
                        JpegLiveReader jpegLiveReader = new JpegLiveReader(bufferedInputStream2, false);
                        XmpInfo xmpInfo = jpegLiveReader.getXmpInfo();
                        if (xmpInfo != null && xmpInfo.getMotionPhoto() != 0) {
                            boolean zWriteCoverImage = writeCoverImage(jpegLiveReader, file, xmpInfo.getMotionPhotoVideoLength() + xmpInfo.getMotionPhotoPadding());
                            Utils.closeSilently(bufferedInputStream2);
                            Utils.closeSilently(null);
                            Utils.closeSilently(inputStream);
                            return zWriteCoverImage;
                        }
                        Utils.closeSilently(bufferedInputStream2);
                        Utils.closeSilently(null);
                    } else {
                        byteArrayInputStreamConvertHeifToJpg = MediaUtils.convertHeifToJpg(bufferedInputStream2);
                        if (byteArrayInputStreamConvertHeifToJpg == null) {
                            Utils.closeSilently(bufferedInputStream2);
                            Utils.closeSilently(byteArrayInputStreamConvertHeifToJpg);
                        } else {
                            try {
                                Utils.saveInputStreamToFile(byteArrayInputStreamConvertHeifToJpg, file);
                                XmpParser.setXmpStr(file, null);
                                Utils.closeSilently(bufferedInputStream2);
                                Utils.closeSilently(byteArrayInputStreamConvertHeifToJpg);
                                Utils.closeSilently(inputStream);
                                return true;
                            } catch (Throwable th) {
                                th = th;
                                bufferedInputStream = bufferedInputStream2;
                                Utils.closeSilently(bufferedInputStream);
                                Utils.closeSilently(byteArrayInputStreamConvertHeifToJpg);
                                Utils.closeSilently(inputStream);
                                throw th;
                            }
                        }
                    }
                } else {
                    Utils.closeSilently(bufferedInputStream2);
                    Utils.closeSilently(null);
                }
                Utils.closeSilently(inputStream);
                return false;
            } catch (Throwable th2) {
                th = th2;
                byteArrayInputStreamConvertHeifToJpg = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStreamConvertHeifToJpg = null;
        }
    }

    public static boolean extractImage(Context context, Uri uri, File file) {
        if (file == null) {
            return false;
        }
        return extractImage(context.getContentResolver().openInputStream(uri), file);
    }

    public static boolean extractVideo(Context context, Uri uri, File file) {
        if (file == null) {
            return false;
        }
        return extractVideo(context.getContentResolver().openInputStream(uri), file);
    }

    public static boolean writeCoverImage(JpegLiveReader jpegLiveReader, File file, int i) {
        JpegNormalCreator jpegNormalCreator = new JpegNormalCreator(jpegLiveReader, file);
        jpegNormalCreator.updateXmpSection();
        jpegNormalCreator.updateMpfSection();
        jpegNormalCreator.removeVideoData(i);
        return jpegNormalCreator.writeJpegData();
    }

    public static boolean writeVideoStream(InputStream inputStream, byte[] bArr, int i) {
        if (inputStream == null || bArr == null || i <= 0 || bArr.length != i || inputStream.available() < i) {
            return false;
        }
        int iAvailable = inputStream.available() - i;
        if (MediaUtils.skipStream(inputStream, iAvailable) != iAvailable || inputStream.read(bArr) != i) {
            return false;
        }
        return true;
    }
}
