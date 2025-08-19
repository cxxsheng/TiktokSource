package com.ss.android.medialib.qr;

import X.C1765120vvP;
import X.InterfaceC1763340vsX;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.vesdk.utils.BitmapLoader;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes30.dex */
public class PicScanner {
    public long handle = nativeCreate();
    public InterfaceC1763340vsX listener;
    public boolean success;

    private native long nativeCreate();

    private native EnigmaResult nativeGetEnigmaResult(long j);

    private native void nativeRelease(long j);

    private native int nativeStart(long j, Bitmap bitmap, ScanSettings scanSettings);

    private native void nativeStop(long j);

    public void onResult(boolean z) {
    }

    public void setListener(InterfaceC1763340vsX interfaceC1763340vsX) {
    }

    static {
        TENativeLibsLoader.loadRecorder();
    }

    public boolean isSuccess() {
        return this.success;
    }

    public boolean isValid() {
        if (this.handle != 0) {
            return true;
        }
        return false;
    }

    public void stop() {
        long j = this.handle;
        if (j == 0) {
            return;
        }
        nativeStop(j);
    }

    public EnigmaResult getEnigmaResult() {
        long j = this.handle;
        if (j == 0) {
            return null;
        }
        EnigmaResult enigmaResultNativeGetEnigmaResult = nativeGetEnigmaResult(j);
        if (enigmaResultNativeGetEnigmaResult != null && enigmaResultNativeGetEnigmaResult.getResult() != null) {
            this.success = true;
        }
        return enigmaResultNativeGetEnigmaResult;
    }

    public synchronized void release() {
        C1765120vvP.LJI("PicScanner", BuildConfig.BUILD_TYPE);
        long j = this.handle;
        if (j == 0) {
            C1765120vvP.LJIIIIZZ("PicScanner", "release skip");
        } else {
            nativeRelease(j);
            this.handle = 0L;
        }
    }

    public int start(Bitmap bitmap, ScanSettings scanSettings) {
        if (bitmap == null) {
            return -1;
        }
        this.success = false;
        nativeStart(this.handle, bitmap, scanSettings);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return 0;
    }

    public int start(String str, ScanSettings scanSettings) throws Throwable {
        if (this.handle == 0) {
            return -1;
        }
        Bitmap bitmapCopy = null;
        try {
            try {
                Bitmap bitmapLoadBitmap = BitmapLoader.loadBitmap(str, scanSettings.width, scanSettings.height);
                if (bitmapLoadBitmap != null) {
                    try {
                        int width = bitmapLoadBitmap.getWidth();
                        int height = bitmapLoadBitmap.getHeight();
                        if (width * height > 4000000) {
                            float fSqrt = (float) (1.0d / Math.sqrt((width * height) / 4000000.0f));
                            Matrix matrix = new Matrix();
                            matrix.postScale(fSqrt, fSqrt);
                            bitmapCopy = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLoadBitmap, 0, 0, width, height, matrix, true);
                        } else {
                            bitmapCopy = bitmapLoadBitmap.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        if (!bitmapLoadBitmap.isRecycled()) {
                            bitmapLoadBitmap.recycle();
                        } else if (bitmapLoadBitmap != null && !bitmapLoadBitmap.isRecycled()) {
                            bitmapLoadBitmap.recycle();
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.medialib.qr.PicScanner", "st", "java/lang/Exception", ProfileManager.VERSION);
                        if (bitmapCopy != null && !bitmapCopy.isRecycled()) {
                            bitmapCopy.recycle();
                            return -2;
                        }
                        return -2;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.medialib.qr.PicScanner", "st", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        if (bitmapCopy != null && !bitmapCopy.isRecycled()) {
                            bitmapCopy.recycle();
                            return -3;
                        }
                        return -3;
                    } finally {
                        th = th;
                        if (!bitmapCopy.isRecycled()) {
                            bitmapCopy.recycle();
                            throw th;
                        }
                    }
                }
                return start(bitmapCopy, scanSettings);
            } catch (Throwable th) {
                th = th;
                if (0 == 0) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            e = e3;
        } catch (OutOfMemoryError e4) {
            e = e4;
        }
    }
}
