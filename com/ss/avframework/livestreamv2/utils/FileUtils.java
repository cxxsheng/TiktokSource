package com.ss.avframework.livestreamv2.utils;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class FileUtils {

    public static class File {
        public FileOutputStream mFileOutputStream;
        public String mName;

        public String name() {
            return this.mName;
        }

        public void close() throws IOException {
            try {
                this.mFileOutputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.FileUtils$File", "clo", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public void write(ByteBuffer byteBuffer) throws IOException {
            byteBuffer.position(0);
            byte[] bArr = new byte[byteBuffer.capacity()];
            byteBuffer.get(bArr);
            write(bArr);
        }

        public void write(Buffer buffer) throws IOException {
            if (buffer instanceof ByteBuffer) {
                write((ByteBuffer) buffer);
                return;
            }
            throw new AndroidRuntimeException("Unsupport");
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.mFileOutputStream.write(bArr);
                this.mFileOutputStream.flush();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.FileUtils$File", "wr", "java/io/IOException", ProfileManager.VERSION);
                throw new AndroidRuntimeException(e.getMessage());
            }
        }

        public File(FileOutputStream fileOutputStream, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Open write file ");
            sb.append(str);
            AVLog.w("Utils.File", StringBuilderCache.release(sb));
            this.mFileOutputStream = fileOutputStream;
            this.mName = str;
        }
    }

    public static File CreateWriteFile(String str) {
        try {
            return new File(new FileOutputStream(new java.io.File(str)), str);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.FileUtils", "CreateWriteFile", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new AndroidRuntimeException(e.getMessage());
        }
    }
}
