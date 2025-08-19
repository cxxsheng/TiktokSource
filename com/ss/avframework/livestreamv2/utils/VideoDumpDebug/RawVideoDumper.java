package com.ss.avframework.livestreamv2.utils.VideoDumpDebug;

import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes8.dex */
public class RawVideoDumper {
    public int currentCount;
    public final int dumpCount;
    public String dumpFileName;
    public final String dumpSaveDir;
    public final boolean exclusiveFileName;
    public String fileNamePart1;
    public int frameBufferId;
    public FileOutputStream outputStream;
    public ByteBuffer pixelBuffer;
    public final int startFrameCount;
    public int status;
    public final Object textureFence = new Object();
    public int textureHeight;
    public int textureWidth;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0() {
        GLES20.glDeleteFramebuffers(1, new int[]{this.frameBufferId}, 0);
        this.frameBufferId = 0;
    }

    public boolean checkFrameCount() {
        int i = this.currentCount + 1;
        this.currentCount = i;
        int i2 = this.startFrameCount;
        if (i >= i2 && i < i2 + this.dumpCount) {
            return true;
        }
        return false;
    }

    private boolean checkGLEnv() {
        if (this.status < 0) {
            return false;
        }
        if (!GlUtil.nativeIsOpenGlThread()) {
            this.status = -3;
            return false;
        }
        synchronized (this.textureFence) {
            if (this.frameBufferId <= 0) {
                try {
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GlUtil.checkNoGLES2Error("glGenFramebuffers");
                    this.frameBufferId = iArr[0];
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "chglenv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    this.status = -3;
                    return false;
                }
            }
        }
        return true;
    }

    private String getTimeTag() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(new Date()));
        sb.append(String.format("%03d", Long.valueOf(System.currentTimeMillis() % 1000)));
        return StringBuilderCache.release(sb);
    }

    public void release() throws IOException {
        AVLog.iod("RawVideoDumper", BuildConfig.BUILD_TYPE);
        FileOutputStream fileOutputStream = this.outputStream;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
                this.outputStream.close();
                this.outputStream = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "rel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        synchronized (this.textureFence) {
            if (this.frameBufferId > 0) {
                Runnable runnable = new Runnable() { // from class: X.0ObD
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$release$0();
                    }
                };
                if (!GlUtil.nativeIsOpenGlThread()) {
                    GLThreadManager.getMainGlHandle().post(runnable);
                } else {
                    runnable.run();
                }
            }
        }
    }

    public void updateDumpFile(String str) {
        this.fileNamePart1 = str;
    }

    public RawVideoDumper(int i, int i2, String str, boolean z) {
        AVLog.iod("RawVideoDumper", "<init>");
        this.startFrameCount = i;
        this.dumpCount = i2;
        this.dumpSaveDir = str;
        this.exclusiveFileName = z;
    }

    private void textureToImage(int i, boolean z, int i2, int i3) throws IOException {
        int i4;
        try {
            this.pixelBuffer.clear();
            synchronized (this.textureFence) {
                int[] iArr = new int[1];
                GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr));
                int i5 = iArr[0];
                GLES20.glBindFramebuffer(36160, this.frameBufferId);
                int i6 = 36197;
                if (z) {
                    i4 = 36197;
                } else {
                    i4 = 3553;
                }
                GLES20.glFramebufferTexture2D(36160, 36064, i4, i, 0);
                GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, this.pixelBuffer);
                if (!z) {
                    i6 = 3553;
                }
                GLES20.glFramebufferTexture2D(36160, 36064, i6, 0, 0);
                GLES20.glBindFramebuffer(36160, i5);
            }
            this.pixelBuffer.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(this.outputStream).write(this.pixelBuffer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "textim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void onYuvFrame(ByteBuffer byteBuffer, int i, int i2, int i3, String str) throws IOException {
        if (!checkFile(i, i2, i3, str, ".yuv")) {
            return;
        }
        try {
            byteBuffer.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(this.outputStream).write(byteBuffer);
            this.outputStream.flush();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "oyufra", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private boolean checkFile(int i, int i2, int i3, String str, String str2) throws IOException {
        String str3;
        if (this.status < 0) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        String str4 = "";
        if (!this.exclusiveFileName) {
            str3 = "";
        } else {
            str3 = this.fileNamePart1 + "_";
        }
        sb.append(str3);
        sb.append(str);
        sb.append("_");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        sb.append("fps");
        String string = sb.toString();
        String str5 = this.dumpFileName;
        if (str5 == null || !str5.startsWith(string) || !this.dumpFileName.endsWith(str2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            if (this.exclusiveFileName) {
                str4 = "_" + getTimeTag();
            }
            sb2.append(str4);
            sb2.append(str2);
            this.dumpFileName = sb2.toString();
            FileOutputStream fileOutputStream = this.outputStream;
            this.outputStream = null;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "chfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (i != this.textureWidth || i2 != this.textureHeight) {
            this.pixelBuffer = null;
            this.textureWidth = i;
            this.textureHeight = i2;
        }
        if (this.outputStream != null) {
            return true;
        }
        File file = new File(this.dumpSaveDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists() && file.isDirectory()) {
            if (!file.canWrite()) {
                AVLog.ioe("RawVideoDumper", this.dumpSaveDir + " is forbidden to write.");
                this.status = -2;
                return false;
            }
            this.status = 1;
            String str6 = this.dumpSaveDir + "/" + this.dumpFileName;
            File file2 = new File(str6);
            if (file2.exists()) {
                if (!file2.isFile()) {
                    AVLog.ioe("RawVideoDumper", str6 + " is not a file.");
                    this.status = -2;
                    return false;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            try {
                this.outputStream = new FileOutputStream(str6);
                this.status = 2;
                if (this.pixelBuffer != null) {
                    return true;
                }
                try {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
                    this.pixelBuffer = byteBufferAllocateDirect;
                    byteBufferAllocateDirect.clear();
                    return true;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.vid3.raw", "chfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    this.status = -3;
                    return false;
                }
            } catch (FileNotFoundException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.liv2.ut.vid3.raw", "chfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                this.status = -2;
                return false;
            }
        }
        AVLog.ioe("RawVideoDumper", this.dumpSaveDir + " doesn't exist or is not a directory.");
        this.status = -1;
        return false;
    }

    public void onTextureFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, String str) throws IOException {
        if (!checkGLEnv() || !checkFile(i2, i3, i4, str, ".rgba")) {
            return;
        }
        textureToImage(i, z, i2, i3);
    }

    public void onYuvFrame(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, String str) throws Exception {
        if (!checkFile(i4, i5, i6, str, ".yuv")) {
            return;
        }
        try {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(this.outputStream);
            if (i != i4) {
                if (i > i4) {
                    for (int i7 = 0; i7 < i5; i7++) {
                        byteBuffer.limit(byteBuffer.position() + i4);
                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer);
                        byteBuffer.position(byteBuffer.position() + (i - i4));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("yStride(");
                    sb.append(i);
                    sb.append(") < width(");
                    sb.append(i4);
                    sb.append(")");
                    throw new AndroidRuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                byteBuffer.limit(byteBuffer.position() + (i4 * i5));
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer);
            }
            if (i2 != i4 / 2) {
                if (i2 > i4 / 2) {
                    for (int i8 = 0; i8 < i5 / 2; i8++) {
                        byteBuffer2.limit(byteBuffer2.position() + (i4 / 2));
                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer2);
                        byteBuffer2.position(byteBuffer2.position() + (i2 - (i4 / 2)));
                    }
                } else {
                    throw new AndroidRuntimeException("uStride(" + i2 + ") < width / 2(" + (i4 / 2) + ")");
                }
            } else {
                byteBuffer2.limit(byteBuffer2.position() + ((i4 * i5) / 4));
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer2);
            }
            if (i3 == i4 / 2) {
                byteBuffer3.limit(byteBuffer3.position() + ((i4 * i5) / 4));
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer3);
            } else if (i3 > i4 / 2 && byteBuffer3.remaining() >= (i3 * i5) / 2) {
                for (int i9 = 0; i9 < i5 / 2; i9++) {
                    byteBuffer3.limit(byteBuffer3.position() + (i4 / 2));
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer3);
                    byteBuffer3.position(byteBuffer3.position() + (i3 - (i4 / 2)));
                }
            } else {
                throw new AndroidRuntimeException("vStride(" + i3 + ") < width / 2(" + (i4 / 2) + ")");
            }
            this.outputStream.flush();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.vid3.raw", "oyufra", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof AndroidRuntimeException) {
                throw e;
            }
        }
    }
}
