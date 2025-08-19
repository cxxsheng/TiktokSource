package com.ss.android.ttve.common;

import X.C1765120vvP;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class TESharedContext {
    public static boolean LJ;
    public EGLContext LIZ;
    public EGLConfig LIZIZ;
    public EGLDisplay LIZJ;
    public EGLSurface LIZLLL;

    public static native void refEGLDisplay();

    public static native boolean unrefEGLDisplay();

    public final EGLContext LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        EGLDisplay eGLDisplay = this.LIZJ;
        EGLSurface eGLSurface = this.LIZLLL;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.LIZ)) {
            LIZ("eglMakeCurrent");
            return false;
        }
        C1765120vvP.LIZ("TESharedContext", "java makeCurrent success 1");
        return true;
    }

    public final boolean LIZLLL() {
        EGLDisplay eGLDisplay = this.LIZJ;
        if (eGLDisplay == EGL14.EGL_NO_DISPLAY) {
            return false;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doneCurrent error: 0x");
            sb.append(Integer.toHexString(EGL14.eglGetError()));
            C1765120vvP.LIZJ("TESharedContext", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    public final void LJII() {
        C1765120vvP.LJI("TESharedContext", "#### CGESharedGLContext Destroying context... ####");
        EGLDisplay eGLDisplay = this.LIZJ;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.LIZJ, this.LIZ);
            EGL14.eglDestroySurface(this.LIZJ, this.LIZLLL);
            if (unrefEGLDisplay()) {
                EGL14.eglTerminate(this.LIZJ);
            }
        }
        this.LIZJ = EGL14.EGL_NO_DISPLAY;
        this.LIZLLL = EGL14.EGL_NO_SURFACE;
        this.LIZ = EGL14.EGL_NO_CONTEXT;
    }

    public static void LIZ(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError != 12288) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": EGL error: 0x");
            sb.append(Integer.toHexString(iEglGetError));
            C1765120vvP.LIZJ("TESharedContext", StringBuilderCache.release(sb));
            if (iEglGetError == 12294) {
                C1765120vvP.LIZJ("TESharedContext", "gl error EGL_BAD_CONTEXT");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(int r7, java.lang.Object r8) {
        /*
            r6 = this;
            android.opengl.EGLDisplay r1 = r6.LIZJ
            if (r1 == 0) goto Lb
            android.opengl.EGLSurface r0 = r6.LIZLLL
            if (r0 == 0) goto Lb
            android.opengl.EGL14.eglDestroySurface(r1, r0)
        Lb:
            r0 = 5
            int[] r5 = new int[r0]
            r5 = {x005e: FILL_ARRAY_DATA , data: [12375, 0, 12374, 0, 12344} // fill-array
            r4 = 0
            r2 = 2
            if (r7 == r2) goto L4d
            r0 = 4
            r1 = 12344(0x3038, float:1.7298E-41)
            if (r7 == r0) goto L38
            r0 = 12610(0x3142, float:1.767E-41)
            if (r7 == r0) goto L34
            android.opengl.EGLDisplay r1 = r6.LIZJ
            android.opengl.EGLConfig r0 = r6.LIZIZ
            android.opengl.EGLSurface r0 = android.opengl.EGL14.eglCreatePbufferSurface(r1, r0, r5, r4)
            r6.LIZLLL = r0
        L28:
            android.opengl.EGLSurface r1 = r6.LIZLLL
            android.opengl.EGLSurface r0 = android.opengl.EGL14.EGL_NO_SURFACE
            if (r1 != r0) goto L58
            java.lang.String r0 = "eglCreateSurface"
            LIZ(r0)
            return r4
        L34:
            r5[r4] = r1
            r5[r2] = r1
        L38:
            r0 = 1
            int[] r3 = new int[r0]
            r3[r4] = r1
            android.opengl.EGLDisplay r2 = r6.LIZJ
            android.opengl.EGLConfig r1 = r6.LIZIZ
            boolean r0 = com.ss.android.ttve.common.TESharedContext.LJ
            if (r0 == 0) goto L46
            r5 = r3
        L46:
            android.opengl.EGLSurface r0 = android.opengl.EGL14.eglCreateWindowSurface(r2, r1, r8, r5, r4)
            r6.LIZLLL = r0
            goto L28
        L4d:
            android.opengl.EGLDisplay r1 = r6.LIZJ
            android.opengl.EGLConfig r0 = r6.LIZIZ
            android.opengl.EGLSurface r0 = android.opengl.EGL14.eglCreatePixmapSurface(r1, r0, r4, r5, r4)
            r6.LIZLLL = r0
            goto L28
        L58:
            boolean r0 = r6.LJI()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.common.TESharedContext.LJIIIIZZ(int, java.lang.Object):boolean");
    }

    public final boolean LJ(EGLSurface eGLSurface, EGLContext eGLContext) {
        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
        if (eGLSurface == eGLSurface2) {
            eGLSurface = this.LIZLLL;
        }
        if (eGLSurface == eGLSurface2) {
            C1765120vvP.LIZJ("TESharedContext", "ensureContextCurrent Invalid Surface!");
            return false;
        }
        EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
        if (eGLContext == eGLContext2) {
            eGLContext = this.LIZ;
        }
        if (eGLContext == eGLContext2) {
            C1765120vvP.LIZJ("TESharedContext", "ensureContextCurrent Invalid Context!");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureContextCurrent CurrentContext: ");
        sb.append(EGL14.eglGetCurrentContext());
        sb.append(", context: ");
        sb.append(eGLContext);
        sb.append(", CurrentSurface: ");
        sb.append(EGL14.eglGetCurrentSurface(12377));
        sb.append(", surface: ");
        sb.append(eGLSurface);
        C1765120vvP.LIZ("TESharedContext", StringBuilderCache.release(sb));
        if (EGL14.eglGetCurrentContext() == eGLContext && EGL14.eglGetCurrentSurface(12377) == eGLSurface) {
            C1765120vvP.LIZ("TESharedContext", "ensureContextCurrent the context is already current");
            return false;
        }
        if (EGL14.eglMakeCurrent(this.LIZJ, eGLSurface, eGLSurface, eGLContext)) {
            C1765120vvP.LIZ("TESharedContext", "java makeCurrent success 2");
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ensureContextCurrent makeCurrent failed: 0x");
        sb2.append(Integer.toHexString(EGL14.eglGetError()));
        C1765120vvP.LIZJ("TESharedContext", StringBuilderCache.release(sb2));
        return false;
    }

    public static TESharedContext LIZJ(EGLContext eGLContext, EGLDisplay eGLDisplay, int i, boolean z) {
        int i2;
        int i3;
        TESharedContext tESharedContext = new TESharedContext();
        tESharedContext.LIZ = eGLContext;
        tESharedContext.LIZJ = eGLDisplay;
        tESharedContext.LIZLLL = null;
        LJ = z;
        if (z) {
            i2 = 10;
        } else {
            i2 = 8;
        }
        if (z) {
            i3 = 2;
        } else {
            i3 = 8;
        }
        int i4 = !z ? 1 : 0;
        int[] iArr = new int[13];
        iArr[0] = 12324;
        iArr[1] = i2;
        iArr[2] = 12323;
        iArr[3] = i2;
        int i5 = 4;
        iArr[4] = 12322;
        iArr[5] = i2;
        iArr[6] = 12321;
        iArr[7] = i3;
        iArr[8] = 12352;
        if (z) {
            i5 = 64;
        }
        iArr[9] = i5;
        iArr[10] = 12610;
        iArr[11] = i4;
        iArr[12] = 12344;
        if (i == 12610) {
            iArr[10] = 12610;
            iArr[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0);
        tESharedContext.LIZIZ = eGLConfigArr[0];
        return tESharedContext;
    }

    public static TESharedContext LIZIZ(EGLContext eGLContext, int i, Object obj, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        EGLContext eGLContext2 = eGLContext;
        TESharedContext tESharedContext = new TESharedContext();
        LJ = z;
        if (eGLContext2 == null) {
            eGLContext2 = EGL14.EGL_NO_CONTEXT;
        }
        int[] iArr = new int[3];
        iArr[0] = 12440;
        boolean z2 = LJ;
        if (z2) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        iArr[1] = i2;
        iArr[2] = 12344;
        if (z2) {
            i3 = 10;
            i4 = 2;
        } else {
            i3 = 8;
            i4 = 8;
        }
        int i8 = !z2 ? 1 : 0;
        int[] iArr2 = new int[13];
        iArr2[0] = 12324;
        iArr2[1] = i3;
        iArr2[2] = 12323;
        iArr2[3] = i3;
        iArr2[4] = 12322;
        iArr2[5] = i3;
        iArr2[6] = 12321;
        iArr2[7] = i4;
        iArr2[8] = 12352;
        if (z2) {
            i5 = 64;
        } else {
            i5 = 4;
        }
        iArr2[9] = i5;
        iArr2[10] = 12610;
        iArr2[11] = i8;
        iArr2[12] = 12344;
        if (i == 12610) {
            iArr2[10] = 12610;
            iArr2[11] = 1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        int[] iArr4 = {0, 1};
        int[] iArr5 = {12375, 64, 12374, 64, 12344};
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        tESharedContext.LIZJ = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            LIZ("eglGetDisplay");
        } else {
            int[] iArr6 = new int[2];
            if (!eGLContext2.equals(EGL14.EGL_NO_CONTEXT)) {
                i6 = 0;
                if (EGL14.eglQueryContext(tESharedContext.LIZJ, eGLContext2, 12440, iArr6, 0)) {
                    iArr[1] = iArr6[0];
                }
            } else {
                i6 = 0;
            }
            if (!EGL14.eglInitialize(tESharedContext.LIZJ, iArr4, i6, iArr4, 1)) {
                LIZ("eglInitialize");
            } else {
                refEGLDisplay();
                Object[] objArr = new Object[2];
                objArr[i6] = Integer.valueOf(iArr4[i6]);
                objArr[1] = Integer.valueOf(iArr4[1]);
                C1765120vvP.LJI("TESharedContext", String.format("eglInitialize - major: %d, minor: %d", objArr));
                if (!EGL14.eglChooseConfig(tESharedContext.LIZJ, iArr2, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                    LIZ("eglChooseConfig");
                } else {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Integer.valueOf(iArr3[0]);
                    if (eGLContext2 == EGL14.EGL_NO_CONTEXT) {
                        str = "NO";
                    } else {
                        str = "YES";
                    }
                    objArr2[1] = str;
                    C1765120vvP.LJI("TESharedContext", String.format("Config num: %d, has sharedContext: %s", objArr2));
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    tESharedContext.LIZIZ = eGLConfig;
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(tESharedContext.LIZJ, eGLConfig, eGLContext2, iArr, 0);
                    tESharedContext.LIZ = eGLContextEglCreateContext;
                    if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                        LIZ("eglCreateContext");
                    } else {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 12610) {
                                    tESharedContext.LIZLLL = EGL14.eglCreatePbufferSurface(tESharedContext.LIZJ, tESharedContext.LIZIZ, iArr5, 0);
                                } else {
                                    i7 = 12344;
                                    iArr5[0] = 12344;
                                    iArr5[2] = 12344;
                                }
                            } else {
                                i7 = 12344;
                            }
                            int[] iArr7 = {i7};
                            EGLDisplay eGLDisplay = tESharedContext.LIZJ;
                            EGLConfig eGLConfig2 = tESharedContext.LIZIZ;
                            if (LJ) {
                                iArr5 = iArr7;
                            }
                            tESharedContext.LIZLLL = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig2, obj, iArr5, 0);
                        } else {
                            tESharedContext.LIZLLL = EGL14.eglCreatePixmapSurface(tESharedContext.LIZJ, tESharedContext.LIZIZ, 0, iArr5, 0);
                        }
                        if (tESharedContext.LIZLLL == EGL14.EGL_NO_SURFACE) {
                            LIZ("eglCreateSurface");
                        } else if (tESharedContext.LJI()) {
                            int[] iArr8 = new int[1];
                            EGL14.eglQueryContext(tESharedContext.LIZJ, tESharedContext.LIZ, 12440, iArr8, 0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("EGLContext created, client version ");
                            sb.append(iArr8[0]);
                            sb.append(", mContext = ");
                            sb.append(tESharedContext.LIZ);
                            C1765120vvP.LJI("TESharedContext", StringBuilderCache.release(sb));
                            return tESharedContext;
                        }
                    }
                }
            }
        }
        tESharedContext.LJII();
        return null;
    }
}
