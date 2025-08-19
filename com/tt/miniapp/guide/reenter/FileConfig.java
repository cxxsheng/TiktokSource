package com.tt.miniapp.guide.reenter;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class FileConfig {
    public int appCnt;
    public int gameCnt;
    public long timestamp;

    private byte[] data2Bytes() {
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(0, this.timestamp);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 0, 8);
        byteBufferAllocate.putInt(0, this.appCnt);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 8, 4);
        byteBufferAllocate.putInt(0, this.gameCnt);
        System.arraycopy(byteBufferAllocate.array(), 0, bArr, 12, 4);
        return bArr;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.timestamp);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.appCnt);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.gameCnt);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    private void bytes2Data(byte[] bArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.put(bArr, 0, 8);
        byteBufferAllocate.flip();
        this.timestamp = byteBufferAllocate.getLong();
        byteBufferAllocate.rewind();
        byteBufferAllocate.put(bArr, 8, 4);
        byteBufferAllocate.flip();
        this.appCnt = byteBufferAllocate.getInt();
        byteBufferAllocate.rewind();
        byteBufferAllocate.put(bArr, 12, 4);
        byteBufferAllocate.flip();
        this.gameCnt = byteBufferAllocate.getInt();
    }

    public void cfg2File(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(data2Bytes());
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("__Reenter__FileCfg", e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("__Reenter__FileCfg", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("__Reenter__FileCfg", e4);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                fileOutputStream2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.gu.ree1.fil12", "cffi", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("__Reenter__FileCfg", e5);
                throw th;
            }
        }
    }

    public void file2Cfg(File file) throws Throwable {
        FileInputStream fileInputStream;
        if (file.length() != 16) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("__Reenter__FileCfg", "r64091: !!!file length is not 16 !!!");
            }
            cfg2File(file);
            return;
        }
        byte[] bArr = new byte[16];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
                if (fileInputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileInputStream.read(bArr);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("__Reenter__FileCfg", e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("__Reenter__FileCfg", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("__Reenter__FileCfg", e4);
                }
            }
            bytes2Data(bArr);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.gu.ree1.fil12", "fil4cfg", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("__Reenter__FileCfg", e5);
                throw th;
            }
        }
        bytes2Data(bArr);
    }
}
