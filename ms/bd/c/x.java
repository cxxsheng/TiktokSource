package ms.bd.c;

import O.O;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

/* loaded from: classes30.dex */
public final class x {
    public static String a;
    public static final String b;

    public static final class a {
        public EGLDisplay a;
        public EGLContext b;

        public a() {
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            this.a = eGLDisplay;
            this.b = EGL14.EGL_NO_CONTEXT;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "47447a", new byte[]{0, 18, 107, 0, 9, 122, 37, 19, 100, 96, 60, 117, 84, 69, 28, 54, 34, 6}));
            }
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.a = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b8ec28", new byte[]{102, 52, 23, 21, 1, 42, 33, 13, 59, 115, 116, 63, 2, 87, 40, 8, 77, 72, 96, 115, 119, 51, 5, 7, 1, 46, 120}));
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                this.a = null;
                throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "38c78d", new byte[]{55, 52, 17, 65, 11, 118, 112, 13, 61, 39, 43, 52, 25, 87, 14, 114, 60, 16, 40, 98, 98, 31, 55, 111, 86, 39}));
            }
            EGLConfig eGLConfigA = a(3);
            if (eGLConfigA != null) {
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.a, eGLConfigA, eGLContext, new int[]{12440, 3, 12344}, 0);
                if (EGL14.eglGetError() == 12288) {
                    this.b = eGLContextEglCreateContext;
                }
            }
            if (this.b == EGL14.EGL_NO_CONTEXT) {
                EGLConfig eGLConfigA2 = a(2);
                if (eGLConfigA2 == null) {
                    throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d0f141", new byte[]{64, 60, 20, 71, 7, 35, 39, 5, 56, 33, 115, 59, 27, 65, 75, 39, 39, 2, 34, 104, 97, 51, 23, 73, 14, 102, 66, 54, 27, 66, 122, 60, 19, 76, 12}));
                }
                EGLContext eGLContextEglCreateContext2 = EGL14.eglCreateContext(this.a, eGLConfigA2, eGLContext, new int[]{12440, 2, 12344}, 0);
                a((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e80655", new byte[]{113, 61, 79, 97, 24, 39, 103, 13, 100, 69, 123, 52, 87, 71, 18, 54}));
                this.b = eGLContextEglCreateContext2;
            }
            EGL14.eglQueryContext(this.a, this.b, 12440, new int[1], 0);
        }

        private EGLConfig a(int i) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(this.a, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i >= 3 ? 68 : 4, 12344, 0, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            return null;
        }

        public static void a(String str) {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                return;
            }
            new StringBuilder();
            throw new RuntimeException(O.C(str, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bf3da0", new byte[]{41, 36, 101, 55, 114, 103, 100, 85, 112, 59, 97, 62, 0, 64, 70}), Integer.toHexString(iEglGetError)));
        }

        public final void a() {
            EGLDisplay eGLDisplay = this.a;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroyContext(eGLDisplay, this.b);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(this.a);
            }
            this.a = EGL14.EGL_NO_DISPLAY;
            this.b = EGL14.EGL_NO_CONTEXT;
        }

        public final void a(EGLSurface eGLSurface) {
            if (!EGL14.eglMakeCurrent(this.a, eGLSurface, eGLSurface, this.b)) {
                throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "29a782", new byte[]{38, 60, 30, 110, 6, 46, 52, 59, 37, 117, 49, 62, 28, 87, 71, 35, 48, 17, 60, 98, 39}));
            }
        }

        public final void finalize() throws Throwable {
            try {
                if (this.a != EGL14.EGL_NO_DISPLAY) {
                    a();
                }
            } finally {
                super.finalize();
            }
        }
    }

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "60d068", new byte[]{102, 39, 25, 87, 28, 63, 37, 30, 39, 116, 34, 54, 86});
        b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7e2765", new byte[]{103, 98, 83, 81, 72});
    }

    public static String a() {
        String str = a;
        if (str != null) {
            return str;
        }
        new StringBuilder();
        try {
            a aVar = new a();
            aVar.a(EGL14.EGL_NO_SURFACE);
            a = O.C(GLES20.glGetString(7936), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2a7a31", new byte[]{63}), GLES20.glGetString(7937), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bc28a8", new byte[]{111}), GLES20.glGetString(7938));
            aVar.a();
        } catch (Exception unused) {
            a = b;
        }
        return a;
    }
}
