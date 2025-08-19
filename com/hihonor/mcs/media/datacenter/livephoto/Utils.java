package com.hihonor.mcs.media.datacenter.livephoto;

import android.os.Build;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;

/* loaded from: classes30.dex */
public class Utils {
    public static File createTmpFile() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return new File(Files.createTempFile(null, ".tmp", new FileAttribute[0]).toString());
            }
        } catch (IOException unused) {
        }
        return null;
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

    public static void deleteFile(File file) throws IOException {
        if (file != null && file.exists()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    Files.deleteIfExists(file.toPath());
                }
            } catch (IOException unused) {
            }
        }
    }

    public static boolean validateFile(File file) {
        if (file != null) {
            if (!file.exists() && !file.createNewFile()) {
                return false;
            }
            return true;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static void deleteFile(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Files.deleteIfExists(Paths.get(str, new String[0]));
            }
        } catch (IOException unused) {
        }
    }

    public static boolean validateParameters(LivePhoto livePhoto) {
        if (livePhoto != null) {
            if (livePhoto.getPhoto() != null && livePhoto.getVideo() != null) {
                if (livePhoto.getDuration() <= 0) {
                    return false;
                }
                if (livePhoto.getFrameIndex() < 0) {
                    livePhoto.setFrameIndex(0);
                }
                if (livePhoto.getStart() < 0) {
                    livePhoto.setStart(0L);
                    return true;
                }
                return true;
            }
            throw new NullPointerException("LivePhoto param is invalid");
        }
        throw new NullPointerException("input param is invalid");
    }

    public static long saveInputStreamToFile(InputStream inputStream, File file) throws IOException {
        if (inputStream != null && file != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                long jSaveInputStreamToFile = saveInputStreamToFile(inputStream, fileOutputStream);
                fileOutputStream.close();
                return jSaveInputStreamToFile;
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
        return -1L;
    }

    public static long saveInputStreamToFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream != null) {
            if (outputStream == null) {
                return -1L;
            }
            try {
                byte[] bArr = new byte[32768];
                long j = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        outputStream.write(bArr, 0, i);
                        j += i;
                    } else {
                        return j;
                    }
                }
            } finally {
                inputStream.close();
            }
        } else {
            return -1L;
        }
    }

    public static long saveInputStreamToFile(InputStream inputStream, File file, boolean z) throws IOException {
        if (inputStream != null && file != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            try {
                long jSaveInputStreamToFile = saveInputStreamToFile(inputStream, fileOutputStream);
                fileOutputStream.close();
                return jSaveInputStreamToFile;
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
        return -1L;
    }

    public static long saveTailInputStreamToFile(InputStream inputStream, OutputStream outputStream, int i) {
        if (inputStream != null && outputStream != null && i <= inputStream.available()) {
            int iAvailable = inputStream.available() - i;
            if (MediaUtils.skipStream(inputStream, iAvailable) != iAvailable) {
                return 0L;
            }
            return saveInputStreamToFile(inputStream, outputStream);
        }
        return -1L;
    }
}
