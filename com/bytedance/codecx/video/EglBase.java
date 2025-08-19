package com.bytedance.codecx.video;

import android.graphics.SurfaceTexture;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.bytedance.codecx.video.EglBase10;
import com.bytedance.codecx.video.EglBase14;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes48.dex */
public interface EglBase {
    public static final int[] CONFIG_PIXEL_BUFFER;
    public static final int[] CONFIG_PIXEL_RGBA_BUFFER;
    public static final int[] CONFIG_PLAIN;
    public static final int[] CONFIG_RECORDABLE;
    public static final int[] CONFIG_RGBA;
    public static final int[] ES2_CONFIG_PIXEL_BUFFER;
    public static final int[] ES2_CONFIG_PIXEL_RGBA_BUFFER;
    public static final int[] ES2_CONFIG_PLAIN;
    public static final int[] ES2_CONFIG_RECORDABLE;
    public static final int[] ES2_CONFIG_RGBA;
    public static final Object lock = new Object();
    public static final int[] ES3_CONFIG_PLAIN = {12324, 8, 12323, 8, 12322, 8, 12352, 64, 12344};
    public static final int[] ES3_CONFIG_RGBA = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344};
    public static final int[] ES3_CONFIG_PIXEL_BUFFER = {12324, 8, 12323, 8, 12322, 8, 12352, 64, 12339, 1, 12344};
    public static final int[] ES3_CONFIG_PIXEL_RGBA_BUFFER = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12339, 1, 12344};
    public static final int[] ES3_CONFIG_RECORDABLE = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12610, 1, 12344};

    public enum Config {
        CONFIG_PLAIN,
        CONFIG_RGBA,
        CONFIG_PIXEL_BUFFER,
        CONFIG_PIXEL_RGBA_BUFFER,
        CONFIG_RECORDABLE
    }

    public interface Context {
        EGLContext getEgl10Context();

        android.opengl.EGLContext getEgl14Context();

        int getGLESVersion();

        long getNativeEglContext();
    }

    public interface EglContextChecker {
        void EglContextDestoryEnd();

        void EglContextDestoryStart();
    }

    public static class EglLock {
        public static boolean enableEglLock = true;
    }

    void createDummyPbufferSurface();

    void createPbufferSurface(int i, int i2);

    void createSurface(SurfaceTexture surfaceTexture);

    void createSurface(Surface surface);

    void detachCurrent();

    EGLDisplay getDisplay();

    Context getEglBaseContext();

    int getGLESVersion();

    EGLSurface getSurface();

    boolean hasSurface();

    void makeCurrent();

    void release();

    void releaseSurface();

    int surfaceHeight();

    int surfaceWidth();

    void swapBuffers();

    void swapBuffers(long j);

    /* renamed from: com.bytedance.codecx.video.EglBase$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void eglContextDestoryEnd() {
            EglBaseCheckerHelper.EglContextDestoryEnd();
        }

        public static void eglContextDestoryStart() {
            EglBaseCheckerHelper.EglContextDestoryStart();
        }

        public static EglBase create() {
            return create(null, getEGLConfig(EglVersion.getPreferredEglVersion(), Config.CONFIG_PLAIN));
        }

        public static void setEglContextChecker(EglContextChecker eglContextChecker) {
            EglBaseCheckerHelper.setEglContextChecker(eglContextChecker);
        }

        public static EglBase createEgl10(int[] iArr) {
            return new EglBase10(null, iArr);
        }

        public static EglBase create(Context context) {
            return create(context, getEGLConfig(EglVersion.getPreferredEglVersion(), Config.CONFIG_PLAIN));
        }

        public static EglBase createEgl14(int[] iArr) {
            return new EglBase14(EglVersion.getPreferredEglVersion(), null, iArr);
        }

        public static EglBase createEgl10(EGLContext eGLContext, int[] iArr) {
            return new EglBase10(new EglBase10.Context(eGLContext), createModifiedEGLConfigArray(iArr, 12352, 64, 4));
        }

        public static EglBase createEgl14(android.opengl.EGLContext eGLContext, int[] iArr) {
            return new EglBase14(EglVersion.getPreferredEglVersion(), new EglBase14.Context(eGLContext, EglVersion.getPreferredEglVersion()), iArr);
        }

        public static EglBase create(Context context, int[] iArr) {
            EglBase10.Context context2;
            EglBase14.Context context3;
            if (EglBase14.isEGL14Supported()) {
                if (context != null && !(context instanceof EglBase14.Context)) {
                    context3 = new EglBase14.Context(context.getEgl14Context(), context.getGLESVersion());
                } else {
                    context3 = (EglBase14.Context) context;
                }
                return new EglBase14(EglVersion.getPreferredEglVersion(), context3, iArr);
            }
            if (context != null && !(context instanceof EglBase10.Context)) {
                context2 = new EglBase10.Context(context.getEgl10Context());
            } else {
                context2 = (EglBase10.Context) context;
            }
            return new EglBase10(context2, iArr);
        }

        public static int[] getEGLConfig(int i, Config config) {
            int i2 = AnonymousClass1.$SwitchMap$com$bytedance$codecx$video$EglBase$Config[config.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i == 3) {
                                return EglBase.ES3_CONFIG_PLAIN;
                            }
                            return EglBase.ES2_CONFIG_PLAIN;
                        }
                        if (i == 3) {
                            return EglBase.ES3_CONFIG_RECORDABLE;
                        }
                        return EglBase.ES2_CONFIG_RECORDABLE;
                    }
                    if (i == 3) {
                        return EglBase.ES3_CONFIG_PIXEL_RGBA_BUFFER;
                    }
                    return EglBase.ES2_CONFIG_PIXEL_RGBA_BUFFER;
                }
                if (i == 3) {
                    return EglBase.ES3_CONFIG_PIXEL_BUFFER;
                }
                return EglBase.ES2_CONFIG_PIXEL_BUFFER;
            }
            if (i == 3) {
                return EglBase.ES3_CONFIG_RGBA;
            }
            return EglBase.ES2_CONFIG_RGBA;
        }

        public static int[] createModifiedEGLConfigArray(int[] iArr, int i, int i2, int i3) {
            int i4;
            int[] iArr2 = (int[]) iArr.clone();
            int i5 = 0;
            while (true) {
                if (i5 < iArr2.length) {
                    if (iArr2[i5] == i && (i4 = i5 + 1) < iArr2.length && iArr2[i4] == i2) {
                        iArr2[i4] = i3;
                        break;
                    }
                    i5++;
                } else {
                    break;
                }
            }
            return iArr2;
        }
    }

    public static class EglVersion {
        public static int PREFERRED_EGL_VERSION = 2;

        public static int getPreferredEglVersion() {
            return PREFERRED_EGL_VERSION;
        }

        public static void setPreferredEglVersion(int i) {
            PREFERRED_EGL_VERSION = i;
        }
    }

    /* renamed from: com.bytedance.codecx.video.EglBase$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$codecx$video$EglBase$Config;

        static {
            int[] iArr = new int[Config.values().length];
            $SwitchMap$com$bytedance$codecx$video$EglBase$Config = iArr;
            try {
                iArr[Config.CONFIG_RGBA.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.EglBase$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$EglBase$Config[Config.CONFIG_PIXEL_BUFFER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.EglBase$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$EglBase$Config[Config.CONFIG_PIXEL_RGBA_BUFFER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.EglBase$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$EglBase$Config[Config.CONFIG_RECORDABLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.EglBase$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$EglBase$Config[Config.CONFIG_PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.codecx.vi.EglBase$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    static {
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12344};
        ES2_CONFIG_PLAIN = iArr;
        int[] iArr2 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};
        ES2_CONFIG_RGBA = iArr2;
        int[] iArr3 = {12324, 8, 12323, 8, 12322, 8, 12352, 4, 12339, 1, 12344};
        ES2_CONFIG_PIXEL_BUFFER = iArr3;
        int[] iArr4 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344};
        ES2_CONFIG_PIXEL_RGBA_BUFFER = iArr4;
        int[] iArr5 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12610, 1, 12344};
        ES2_CONFIG_RECORDABLE = iArr5;
        CONFIG_PLAIN = iArr;
        CONFIG_RGBA = iArr2;
        CONFIG_PIXEL_BUFFER = iArr3;
        CONFIG_PIXEL_RGBA_BUFFER = iArr4;
        CONFIG_RECORDABLE = iArr5;
    }
}
