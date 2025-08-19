package com.bytedance.codecx.video;

import android.opengl.GLES20;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes8.dex */
public class GlUtil {
    public static void clearGLES2Error(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("clear opengl error: ");
            sb.append(iGlGetError);
            CodecXLogging.w("clearGLES2Error", StringBuilderCache.release(sb));
        }
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static void checkNoGLES2Error(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("error: ");
            sb.append(iGlGetError);
            CodecXLogging.e("checkNoGLES2Error", StringBuilderCache.release(sb));
            if (iGlGetError != 1285) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(": GLES20 error: ");
                sb2.append(iGlGetError);
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
        }
    }

    public static int generateTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        GLES20.glTexParameterf(i, 10241, 9729.0f);
        GLES20.glTexParameterf(i, 10240, 9729.0f);
        GLES20.glTexParameterf(i, 10242, 33071.0f);
        GLES20.glTexParameterf(i, 10243, 33071.0f);
        checkNoGLES2Error("generateTexture");
        return i2;
    }
}
