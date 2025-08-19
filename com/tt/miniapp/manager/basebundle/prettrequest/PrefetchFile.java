package com.tt.miniapp.manager.basebundle.prettrequest;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PrefetchFile {
    public BufferedInputStream bufferedInputStream;
    public BufferedOutputStream bufferedOutputStream;
    public File file;
    public InputStream inputStream;
    public OutputStream outputStream;
    public final String tag;

    public final File getFile() {
        return this.file;
    }

    public final boolean delete() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.file);
    }

    public final boolean exists() {
        return this.file.exists();
    }

    public final void flush() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.bufferedOutputStream;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        OutputStream outputStream = this.outputStream;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public final BufferedInputStream getInputStream() {
        if (checkReadEnv()) {
            return this.bufferedInputStream;
        }
        return null;
    }

    public final String readString() {
        int i = readInt();
        if (i == -1) {
            return null;
        }
        return readStringOnly(i);
    }

    public final boolean closeInputStream() {
        try {
            BufferedInputStream bufferedInputStream = this.bufferedInputStream;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                inputStream.close();
                return true;
            }
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre22", "cloinpstr1", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean closeOutputStream() throws IOException {
        try {
            BufferedOutputStream bufferedOutputStream = this.bufferedOutputStream;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
            OutputStream outputStream = this.outputStream;
            if (outputStream != null) {
                outputStream.close();
                return true;
            }
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre22", "closeOutputStream", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean deleteOnExit() {
        if (this.file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(this.file);
            return true;
        }
        return false;
    }

    public final int readInt() {
        byte[] bArr = new byte[4];
        int i = 0;
        do {
            bArr[i] = 0;
            i++;
        } while (i < 4);
        read(bArr, 0, 4);
        return byteArrayToInt(bArr);
    }

    public final JSONObject readJSONObject() {
        String string = readString();
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.man.bas3.pre5.pre22", "reajsonob", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final long readLong() {
        byte[] bArr = new byte[8];
        int i = 0;
        do {
            bArr[i] = 0;
            i++;
        } while (i < 8);
        read(bArr, 0, 8);
        return byteArrayToLong(bArr);
    }

    private final boolean checkReadEnv() {
        if (this.file.exists() && this.file.isFile()) {
            if (this.inputStream == null) {
                this.inputStream = new FileInputStream(this.file);
                this.bufferedInputStream = new BufferedInputStream(this.inputStream);
                return true;
            }
            return true;
        }
        return false;
    }

    private final boolean checkWriteEnv() throws IOException {
        if (!this.file.exists() || !this.file.isFile()) {
            createNewFile();
        }
        if (this.outputStream == null) {
            this.outputStream = new FileOutputStream(this.file);
            this.bufferedOutputStream = new BufferedOutputStream(this.outputStream);
            return true;
        }
        return true;
    }

    public final File createNewFile() throws IOException {
        try {
            if (this.file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.file);
            } else {
                File parentFile = this.file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
            }
            this.file.createNewFile();
            return this.file;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre22", "createNewFile", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.tag, e);
            return null;
        }
    }

    public final void setFile(File file) {
        Intrinsics.checkNotNullParameter(file, "<set-?>");
        this.file = file;
    }

    public final void writeInt(int i) {
        write(intToByteArray(i));
    }

    public final void writeLong(long j) {
        write(longToByteArray(j));
    }

    public PrefetchFile(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.tag = "PrefetchFile";
    }

    private final int byteArrayToInt(byte[] bArr) {
        return ByteBuffer.wrap(bArr).getInt();
    }

    private final long byteArrayToLong(byte[] bArr) {
        return ByteBuffer.wrap(bArr).getLong();
    }

    public final void writeJSONObject(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    private final byte[] intToByteArray(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "allocate(Int.SIZE_BYTES).putInt(num).array()");
        return bArrArray;
    }

    private final byte[] longToByteArray(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "allocate(Long.SIZE_BYTES).putLong(num).array()");
        return bArrArray;
    }

    public final String readStringOnly(int i) {
        if (i <= 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        do {
            bArr[i2] = 0;
            i2++;
        } while (i2 < i);
        read(bArr, 0, i);
        return new String(bArr, Charsets.UTF_8);
    }

    public final void writeString(String str) {
        if (str == null) {
            writeInt(-1);
        } else {
            writeInt(str.length());
            writeStringOnly(str);
        }
    }

    public final void writeStringOnly(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        write(bytes);
    }

    public final boolean renameTo(File pathFile) {
        Intrinsics.checkNotNullParameter(pathFile, "pathFile");
        if (pathFile.isFile() && pathFile.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pathFile);
        } else if (pathFile.isDirectory()) {
            return false;
        }
        return this.file.renameTo(pathFile);
    }

    public final boolean write(byte[] byteArray) {
        BufferedOutputStream bufferedOutputStream;
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (!checkWriteEnv() || (bufferedOutputStream = this.bufferedOutputStream) == null) {
            return false;
        }
        try {
            bufferedOutputStream.write(byteArray);
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre22", "wr", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("write to prefetchfile error", e);
            return false;
        }
    }

    public final int read(byte[] byteArray, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        int i3 = 0;
        if (!checkReadEnv()) {
            return 0;
        }
        BufferedInputStream bufferedInputStream = this.bufferedInputStream;
        if (bufferedInputStream != null) {
            try {
                i3 = bufferedInputStream.read(byteArray, i, i2);
                return i3;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.bas3.pre5.pre22", "rea", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return i3;
    }
}
