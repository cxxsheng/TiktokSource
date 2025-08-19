package com.ss.texturerender;

import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class ShaderHelper {
    public static int compileShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader != 0) {
            int[] iArr = new int[1];
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fail to compile shader");
                sb.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
                TextureRenderLog.e(-1, "ShaderHelper", StringBuilderCache.release(sb));
                GLES20.glDeleteShader(iGlCreateShader);
                iGlCreateShader = 0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EGL Error: ");
                sb2.append(GLUtils.getEGLErrorString(GLES20.glGetError()));
                TextureRenderLog.e(-1, "ShaderHelper", StringBuilderCache.release(sb2));
            }
        } else {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("EGL Error: ");
            sb22.append(GLUtils.getEGLErrorString(GLES20.glGetError()));
            TextureRenderLog.e(-1, "ShaderHelper", StringBuilderCache.release(sb22));
        }
        return iGlCreateShader;
    }

    public static int createAndLinkProgram(int i, int i2, String[] strArr) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            int[] iArr = new int[1];
            GLES20.glAttachShader(iGlCreateProgram, i2);
            GLES20.glAttachShader(iGlCreateProgram, i);
            if (strArr != null) {
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    GLES20.glBindAttribLocation(iGlCreateProgram, i3, strArr[i3]);
                }
            }
            GLES20.glLinkProgram(iGlCreateProgram);
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to compile program: ");
                sb.append(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                TextureRenderLog.e(-1, "ShaderHelper", StringBuilderCache.release(sb));
                GLES20.glDeleteProgram(iGlCreateProgram);
                return 0;
            }
            return iGlCreateProgram;
        }
        return iGlCreateProgram;
    }
}
