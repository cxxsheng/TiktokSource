package pl.droidsonroids.gif;

import X.C21713419rd;
import X.C2355291H1o;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import com.GlobalProxyLancet;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public final class GifInfoHandle {
    public static final /* synthetic */ int LIZIZ = 0;
    public volatile long LIZ;

    public static native void bindSurface(long j, Surface surface, long[] jArr);

    public static native int createTempNativeFileDescriptor();

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z);

    public static native void free(long j);

    public static native long getAllocationByteCount(long j);

    public static native String getComment(long j);

    public static native int getCurrentFrameIndex(long j);

    public static native int getCurrentLoop(long j);

    public static native int getCurrentPosition(long j);

    public static native int getDuration(long j);

    public static native int getFrameDuration(long j, int i);

    public static native int getHeight(long j);

    public static native int getLoopCount(long j);

    public static native long getMetadataByteCount(long j);

    public static native int getNativeErrorCode(long j);

    public static native int getNumberOfFrames(long j);

    public static native long[] getSavedState(long j);

    public static native long getSourceLength(long j);

    public static native int getWidth(long j);

    public static native void glTexImage2D(long j, int i, int i2);

    public static native void glTexSubImage2D(long j, int i, int i2);

    public static native void initTexImageDescriptor(long j);

    public static native boolean isAnimationCompleted(long j);

    public static native boolean isOpaque(long j);

    public static native long openByteArray(byte[] bArr);

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer);

    public static native long openFile(String str);

    public static native long openNativeFileDescriptor(int i, long j);

    public static native long openStream(InputStream inputStream);

    public static native void postUnbindSurface(long j);

    public static native long renderFrame(long j, Bitmap bitmap);

    public static native boolean reset(long j);

    public static native long restoreRemainder(long j);

    public static native int restoreSavedState(long j, long[] jArr, Bitmap bitmap);

    public static native void saveRemainder(long j);

    public static native void seekToFrame(long j, int i, Bitmap bitmap);

    public static native void seekToFrameGL(long j, int i);

    public static native void seekToTime(long j, int i, Bitmap bitmap);

    public static native void setLoopCount(long j, char c);

    public static native void setOptions(long j, char c, boolean z);

    public static native void setSpeedFactor(long j, float f);

    public static native void startDecoderThread(long j);

    public static native void stopDecoderThread(long j);

    public GifInfoHandle() {
    }

    public final synchronized long LIZ() {
        return getAllocationByteCount(this.LIZ);
    }

    public final synchronized int LIZIZ() {
        return getCurrentFrameIndex(this.LIZ);
    }

    public final synchronized int LIZJ() {
        return getCurrentLoop(this.LIZ);
    }

    public final synchronized int LIZLLL() {
        return getCurrentPosition(this.LIZ);
    }

    public final synchronized int LJ() {
        return getDuration(this.LIZ);
    }

    public final synchronized int LJFF() {
        return getHeight(this.LIZ);
    }

    public final synchronized int LJI() {
        return getLoopCount(this.LIZ);
    }

    public final synchronized long LJII() {
        return getMetadataByteCount(this.LIZ);
    }

    public final synchronized int LJIIIIZZ() {
        return getNativeErrorCode(this.LIZ);
    }

    public final synchronized int LJIIIZ() {
        return getNumberOfFrames(this.LIZ);
    }

    public final synchronized int LJIIJ() {
        return getWidth(this.LIZ);
    }

    public final synchronized boolean LJIIJJI() {
        return isOpaque(this.LIZ);
    }

    public final synchronized void LJIILJJIL() {
        free(this.LIZ);
        this.LIZ = 0L;
    }

    public final synchronized boolean LJIILLIIL() {
        return reset(this.LIZ);
    }

    public final synchronized long LJIIZILJ() {
        return restoreRemainder(this.LIZ);
    }

    public final synchronized void LJIJ() {
        saveRemainder(this.LIZ);
    }

    public final void finalize() throws Throwable {
        try {
            LJIILJJIL();
        } finally {
            super.finalize();
        }
    }

    public final synchronized boolean LJIIL() {
        boolean z;
        if (this.LIZ != 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            if (C2355291H1o.LIZ == null) {
                try {
                    C2355291H1o.LIZ = (Context) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]), null, new Object[0]);
                } catch (Exception e) {
                    throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e);
                }
            }
            new C21713419rd().LIZIZ(C2355291H1o.LIZ);
        }
    }

    public GifInfoHandle(FileDescriptor fileDescriptor) {
        this.LIZ = LJIILIIL(fileDescriptor, 0L, true);
    }

    public final synchronized long LJIILL(Bitmap bitmap) {
        return renderFrame(this.LIZ, bitmap);
    }

    public GifInfoHandle(byte[] bArr) {
        this.LIZ = openByteArray(bArr);
    }

    public GifInfoHandle(ByteBuffer byteBuffer) {
        this.LIZ = openDirectByteBuffer(byteBuffer);
    }

    public GifInfoHandle(String str) {
        this.LIZ = openFile(str);
    }

    public GifInfoHandle(InputStream inputStream) {
        if (inputStream.markSupported()) {
            this.LIZ = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.LIZ = LJIILIIL(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    public final synchronized void LJIJI(int i, Bitmap bitmap) {
        seekToTime(this.LIZ, i, bitmap);
    }

    /* JADX WARN: Finally extract failed */
    public static long LJIILIIL(FileDescriptor fileDescriptor, long j, boolean z) throws GifIOException, ErrnoException {
        int iCreateTempNativeFileDescriptor;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                try {
                    iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
                    Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
                    if (z) {
                        Os.close(fileDescriptor);
                    }
                } catch (Throwable th) {
                    if (z) {
                        Os.close(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Exception e) {
                throw new GifIOException(GifError.OPEN_FAILED.errorCode, e.getMessage());
            }
        } else {
            iCreateTempNativeFileDescriptor = extractNativeFileDescriptor(fileDescriptor, z);
        }
        return openNativeFileDescriptor(iCreateTempNativeFileDescriptor, j);
    }
}
