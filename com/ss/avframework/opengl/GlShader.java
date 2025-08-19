package com.ss.avframework.opengl;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes30.dex */
public class GlShader {
    public int program;

    public void release() {
        AVLog.d("GlShader", "Deleting shader.");
        int i = this.program;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.program = -1;
        }
    }

    public void useProgram() {
        int i = this.program;
        if (i != -1) {
            GLES20.glUseProgram(i);
            GlUtil.checkNoGLES2Error("glUseProgram");
            return;
        }
        throw new RuntimeException("The program has been released");
    }

    public int getAttribLocation(String str) {
        int i = this.program;
        if (i != -1) {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, str);
            if (iGlGetAttribLocation >= 0) {
                return iGlGetAttribLocation;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not locate '");
            sb.append(str);
            sb.append("' in program");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("The program has been released");
    }

    public int getUniformLocation(String str) {
        int i = this.program;
        if (i != -1) {
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, str);
            if (iGlGetUniformLocation >= 0) {
                return iGlGetUniformLocation;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not locate uniform '");
            sb.append(str);
            sb.append("' in program");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("The program has been released");
    }

    public static int compileShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = {0};
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 1) {
                GlUtil.checkNoGLES2Error("compileShader");
                return iGlCreateShader;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not compile shader ");
            sb.append(i);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            AVLog.e("GlShader", StringBuilderCache.release(sb));
            throw new RuntimeException(GLES20.glGetShaderInfoLog(iGlCreateShader));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("glCreateShader() failed. GLES20 error: ");
        sb2.append(GLES20.glGetError());
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public GlShader(String str, String str2) {
        int iCompileShader = compileShader(35633, str);
        int iCompileShader2 = compileShader(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.program = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iCompileShader);
            GLES20.glAttachShader(this.program, iCompileShader2);
            GLES20.glLinkProgram(this.program);
            int[] iArr = {0};
            GLES20.glGetProgramiv(this.program, 35714, iArr, 0);
            if (iArr[0] == 1) {
                GLES20.glDeleteShader(iCompileShader);
                GLES20.glDeleteShader(iCompileShader2);
                GlUtil.checkNoGLES2Error("Creating GlShader");
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not link program: ");
                sb.append(GLES20.glGetProgramInfoLog(this.program));
                AVLog.e("GlShader", StringBuilderCache.release(sb));
                throw new RuntimeException(GLES20.glGetProgramInfoLog(this.program));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("glCreateProgram() failed. GLES20 error: ");
        sb2.append(GLES20.glGetError());
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public void setVertexAttribArray(String str, int i, FloatBuffer floatBuffer) {
        setVertexAttribArray(str, i, 0, floatBuffer);
    }

    public void setVertexAttribArray(String str, int i, int i2, FloatBuffer floatBuffer) {
        if (this.program != -1) {
            int attribLocation = getAttribLocation(str);
            GLES20.glEnableVertexAttribArray(attribLocation);
            GLES20.glVertexAttribPointer(attribLocation, i, 5126, false, i2, (Buffer) floatBuffer);
            GlUtil.checkNoGLES2Error("setVertexAttribArray");
            return;
        }
        throw new RuntimeException("The program has been released");
    }
}
