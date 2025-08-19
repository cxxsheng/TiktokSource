package com.ss.avframework.utils;

import X.AbstractC626790ObS;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.live.VeLivePusherDef$VeLivePixelFormat;
import com.ss.avframework.live.VeLivePusherDef$VeLiveVideoBufferType;
import com.ss.avframework.live.VeLiveVideoFrame;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.YuvHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class DebugHelper {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public ByteBuffer buffer;
    public int fbo;
    public int[] pbo;
    public final Object textureFence = new Object();
    public int pboCnt = 2;
    public int pboIdx = 0;

    private native void nativeProcessByteBuffer(ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0() {
        int i = this.fbo;
        if (i > 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.fbo = 0;
        }
        int[] iArr = this.pbo;
        if (iArr != null) {
            GLES30.glDeleteBuffers(this.pboCnt, iArr, 0);
            this.pbo = null;
        }
    }

    public void release() {
        synchronized (this.textureFence) {
            Runnable runnable = new Runnable() { // from class: X.0ObR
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

    private boolean checkGLEnv() {
        if (!GlUtil.nativeIsOpenGlThread()) {
            return false;
        }
        synchronized (this.textureFence) {
            if (this.fbo <= 0) {
                try {
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GlUtil.checkNoGLES2Error("glGenFramebuffers");
                    this.fbo = iArr[0];
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.DebugHelper", "chglenv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return false;
                }
            }
        }
        return true;
    }

    public static Bitmap convertFromI420Buffer(VideoFrame.I420Buffer i420Buffer) {
        return convertFromI420Buffer(i420Buffer, 0);
    }

    public static Bitmap convertFromVideoFrame(VideoFrame videoFrame) {
        boolean z;
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        if (buffer instanceof VideoFrame.TextureBuffer) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
            int textureId = textureBuffer.getTextureId();
            if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                z = true;
            } else {
                z = false;
            }
            return convertFromTexture(textureId, z, textureBuffer.getWidth(), textureBuffer.getHeight(), videoFrame.getRotation(), textureBuffer.getTransformMatrix());
        }
        if (buffer instanceof VideoFrame.I420Buffer) {
            return convertFromI420Buffer((VideoFrame.I420Buffer) videoFrame.getBuffer(), videoFrame.getRotation());
        }
        return null;
    }

    public static Bitmap convertFromVeLiveVideoFrame(VeLiveVideoFrame veLiveVideoFrame) {
        if (veLiveVideoFrame != null && veLiveVideoFrame.LIZIZ.get() > 0) {
            if (VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeTexture == null) {
                if (VeLivePusherDef$VeLivePixelFormat.VeLivePixelFormatOesTexture != null && VeLivePusherDef$VeLivePixelFormat.VeLivePixelFormat2DTexture != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buffer type ");
                    sb.append((Object) null);
                    sb.append(" and pixel format ");
                    sb.append((Object) null);
                    sb.append(" don't match.");
                    StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buffer type is ");
                    sb2.append((Object) null);
                    sb2.append(" but texture id is ");
                    sb2.append(0);
                    StringBuilderCache.release(sb2);
                    return null;
                }
            } else {
                VeLivePusherDef$VeLiveVideoBufferType veLivePusherDef$VeLiveVideoBufferType = VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeByteBuffer;
                if (veLivePusherDef$VeLiveVideoBufferType != null && VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeByteArray != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unsupported buffer type ");
                    sb3.append((Object) null);
                    StringBuilderCache.release(sb3);
                    return null;
                }
                if (VeLivePusherDef$VeLivePixelFormat.VeLivePixelFormatNV12 != null && VeLivePusherDef$VeLivePixelFormat.VeLivePixelFormatNV21 != null) {
                    if (VeLivePusherDef$VeLivePixelFormat.VeLivePixelFormatI420 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("buffer type ");
                        sb4.append((Object) null);
                        sb4.append(" and pixel format ");
                        sb4.append((Object) null);
                        sb4.append(" don't match.");
                        StringBuilderCache.release(sb4);
                        return null;
                    }
                    if (veLivePusherDef$VeLiveVideoBufferType == null && !(veLiveVideoFrame instanceof AbstractC626790ObS)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("buffer type ");
                        sb5.append((Object) null);
                        sb5.append(" but buffer ");
                        sb5.append("is null.");
                        StringBuilderCache.release(sb5);
                        return null;
                    }
                    if (VeLivePusherDef$VeLiveVideoBufferType.VeLiveVideoBufferTypeByteArray == null) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("buffer type ");
                        sb6.append((Object) null);
                        sb6.append(" but data ");
                        sb6.append("is null.");
                        StringBuilderCache.release(sb6);
                        return null;
                    }
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("with buffer type ");
                    sb7.append((Object) null);
                    sb7.append(", pixel format ");
                    sb7.append((Object) null);
                    sb7.append(" is unsupported yet.");
                    StringBuilderCache.release(sb7);
                    return null;
                }
            }
        }
        return null;
    }

    public static Bitmap convertFromI420Buffer(VideoFrame.I420Buffer i420Buffer, int i) {
        return convertFromYUVBuffers(i420Buffer.getDataY(), i420Buffer.getDataU(), i420Buffer.getDataV(), i420Buffer.getWidth(), i420Buffer.getHeight(), i);
    }

    private boolean checkInitPbo(int i, int i2) {
        if (!checkGLEnv()) {
            return false;
        }
        if (this.pbo == null) {
            int i3 = this.pboCnt;
            int[] iArr = new int[i3];
            this.pbo = iArr;
            int i4 = i * i2 * 4;
            GLES30.glGenBuffers(i3, iArr, 0);
            for (int i5 = 0; i5 < this.pboCnt; i5++) {
                GLES30.glBindBuffer(35051, this.pbo[i5]);
                GLES30.glBufferData(35051, i4, null, 35040);
            }
            GLES30.glBindBuffer(35051, 0);
            return true;
        }
        return true;
    }

    public static Bitmap convertFromYUVBuffer(ByteBuffer byteBuffer, int i, int i2) {
        return convertFromYUVBuffer(byteBuffer, i, i2, 0);
    }

    public static Bitmap convertFromYUVData(byte[] bArr, int i, int i2) {
        return convertFromYUVData(bArr, i, i2, 0);
    }

    public static boolean writeToFile(Bitmap bitmap, String str, String str2) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str + str2 + "_" + bitmap.getWidth() + "x" + bitmap.getHeight() + ".png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.DebugHelper", "wrtfi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean writeToFile(VideoFrame.I420Buffer i420Buffer, String str, String str2) throws IOException {
        try {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(new File(str + str2 + "_" + i420Buffer.getWidth() + "x" + i420Buffer.getHeight() + ".yuv"), false));
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataY());
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataU());
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataV());
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.DebugHelper", "wrtfi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static Bitmap convertFromTexture(int i, boolean z, int i2, int i3) {
        return convertFromTexture(i, z, i2, i3, 0, null);
    }

    public static Bitmap convertFromYUVData(byte[] bArr, int i, int i2, int i3) {
        int i4 = i * i2;
        int i5 = i4 / 4;
        return convertFromYUVBuffers(ByteBuffer.wrap(bArr, 0, i4), ByteBuffer.wrap(bArr, i4, i5), ByteBuffer.wrap(bArr, (i4 * 5) / 4, i5), i, i2, i3);
    }

    public static Bitmap convertFromYUVBuffer(ByteBuffer byteBuffer, int i, int i2, int i3) {
        byteBuffer.position(0);
        int i4 = i * i2;
        byteBuffer.limit(i4);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBuffer.position(i4);
        int i5 = (i4 * 5) / 4;
        byteBuffer.limit(i5);
        ByteBuffer byteBufferSlice2 = byteBuffer.slice();
        byteBuffer.position(i5);
        byteBuffer.limit((i4 * 3) / 2);
        return convertFromYUVBuffers(byteBufferSlice, byteBufferSlice2, byteBuffer.slice(), i, i2, i3);
    }

    public void readPixels(int i, boolean z, int i2, int i3) {
        int i4;
        if (!checkGLEnv()) {
            return;
        }
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null || byteBuffer.capacity() < i2 * i3 * 4) {
            this.buffer = ByteBuffer.allocateDirect(i2 * i3 * 4);
        }
        this.buffer.clear();
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr));
        GLES20.glBindFramebuffer(36160, this.fbo);
        int i5 = 36197;
        if (z) {
            i4 = 36197;
        } else {
            i4 = 3553;
        }
        GLES20.glFramebufferTexture2D(36160, 36064, i4, i, 0);
        GLES20.glCheckFramebufferStatus(36160);
        GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, this.buffer);
        if (!z) {
            i5 = 3553;
        }
        GLES20.glFramebufferTexture2D(36160, 36064, i5, 0, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GlUtil.checkAnyGLES2Error("glReadPixels");
        this.buffer.clear();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(this.buffer);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
    }

    public static void dumpJavaThreadStack(Thread thread, String str, boolean z, boolean z2) throws JSONException {
        if (thread == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String strRelease = "";
            for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(stackTraceElement.toString());
                sb.append("\n");
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("name", thread.getName()).put("id", thread.getId()).put("status", thread.getState()).put("stack", strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(".ANR");
            String strRelease2 = StringBuilderCache.release(sb2);
            if (z2) {
                AVLog.logKibanaEvent(6, null, strRelease2, false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
            }
            if (z) {
                AVLog.ioe(strRelease2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            if (!z2 && !z) {
                AVLog.e(strRelease2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.DebugHelper", "dumpJavaThreadStack", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void pboReadPixels(int i, boolean z, int i2, int i3) {
        int i4;
        int i5;
        if (!checkInitPbo(i2, i3)) {
            return;
        }
        int i6 = this.pboIdx;
        int i7 = (i6 + 1) % this.pboCnt;
        this.pboIdx = i7;
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr));
        GLES20.glBindFramebuffer(36160, this.fbo);
        if (z) {
            i4 = 36197;
        } else {
            i4 = 3553;
        }
        GLES20.glFramebufferTexture2D(36160, 36064, i4, i, 0);
        GLES20.glCheckFramebufferStatus(36160);
        GLES30.glReadBuffer(36064);
        GLES30.glBindBuffer(35051, this.pbo[i6]);
        GLES30.glReadPixels(0, 0, i2, i3, 6408, 5121, 0);
        GLES30.glBindBuffer(35051, this.pbo[i7]);
        ByteBuffer byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, i2 * i3 * 4, 1);
        this.buffer = byteBuffer;
        byteBuffer.clear();
        nativeProcessByteBuffer(this.buffer);
        GLES30.glUnmapBuffer(35051);
        GLES30.glBindBuffer(35051, 0);
        if (z) {
            i5 = 36197;
        } else {
            i5 = 3553;
        }
        GLES20.glFramebufferTexture2D(36160, 36064, i5, 0, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GlUtil.checkAnyGLES2Error("PBO glReadPixels");
    }

    public static Bitmap convertFromYUVBuffers(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
        int i4 = i / 2;
        YuvHelper.I420ToARGB(byteBuffer, i, byteBuffer2, i4, byteBuffer3, i4, byteBufferAllocateDirect, i, i2);
        byteBufferAllocateDirect.clear();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        if (i3 != 0 && i3 % 90 == 0) {
            Matrix matrix = new Matrix();
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preRotate(i3 % 360);
            matrix.preTranslate(-0.5f, -0.5f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, i, i2, matrix, true);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap convertFromTexture(int r13, boolean r14, int r15, int r16, int r17, android.graphics.Matrix r18) {
        /*
            r9 = r15
            r1 = 1
            r2 = r18
            if (r2 == 0) goto La3
            r0 = 9
            float[] r0 = new float[r0]
            r2.getValues(r0)
            r0 = r0[r1]
            float r0 = java.lang.Math.abs(r0)
            double r3 = (double) r0
            r5 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto La3
            r8 = r16
        L1f:
            int r0 = r8 * r9
            int r0 = r0 * 4
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.allocateDirect(r0)
            r12.clear()
            int[] r3 = new int[r1]
            r6 = 0
            android.opengl.GLES20.glGenFramebuffers(r1, r3, r6)
            int[] r5 = new int[r1]
            r1 = 36006(0x8ca6, float:5.0455E-41)
            java.nio.IntBuffer r0 = java.nio.IntBuffer.wrap(r5)
            android.opengl.GLES20.glGetIntegerv(r1, r0)
            r0 = r3[r6]
            r4 = 36160(0x8d40, float:5.0671E-41)
            android.opengl.GLES20.glBindFramebuffer(r4, r0)
            if (r14 == 0) goto La0
            r1 = 36197(0x8d65, float:5.0723E-41)
        L49:
            r0 = 36064(0x8ce0, float:5.0536E-41)
            android.opengl.GLES20.glFramebufferTexture2D(r4, r0, r1, r13, r6)
            r10 = 6408(0x1908, float:8.98E-42)
            r11 = 5121(0x1401, float:7.176E-42)
            r1 = 36064(0x8ce0, float:5.0536E-41)
            r7 = r6
            android.opengl.GLES20.glReadPixels(r6, r7, r8, r9, r10, r11, r12)
            if (r14 == 0) goto L9d
            r0 = 36197(0x8d65, float:5.0723E-41)
        L5f:
            android.opengl.GLES20.glFramebufferTexture2D(r4, r1, r0, r6, r6)
            r0 = r5[r6]
            android.opengl.GLES20.glBindFramebuffer(r4, r0)
            r0 = 1
            android.opengl.GLES20.glDeleteFramebuffers(r0, r3, r6)
            r12.clear()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r8, r9, r0)
            r5.copyPixelsFromBuffer(r12)
            android.graphics.Matrix r10 = new android.graphics.Matrix
            r10.<init>(r2)
            r0 = 1056964608(0x3f000000, float:0.5)
            r10.preTranslate(r0, r0)
            r0 = r17
            float r0 = (float) r0
            r10.preRotate(r0)
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            r10.preTranslate(r0, r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r10.preScale(r1, r0)
            r11 = 1
            r7 = r6
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r5, r6, r7, r8, r9, r10, r11)
            r5.recycle()
            return r0
        L9d:
            r0 = 3553(0xde1, float:4.979E-42)
            goto L5f
        La0:
            r1 = 3553(0xde1, float:4.979E-42)
            goto L49
        La3:
            r8 = r9
            r9 = r16
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.utils.DebugHelper.convertFromTexture(int, boolean, int, int, int, android.graphics.Matrix):android.graphics.Bitmap");
    }
}
