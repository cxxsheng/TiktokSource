package com.ss.android.ugc.aweme.lancet;

import X.C1275970jCS;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoBitmapGetPixelOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.FileDescriptor;
import java.io.InputStream;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class BitmapLancet {
    public static Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Bitmap bitmap2 = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap2;
        }
        C1275970jCS.LIZ(bitmap2);
        return bitmap2;
    }

    public static Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        Bitmap bitmap2 = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap2;
        }
        C1275970jCS.LIZ(bitmap2);
        return bitmap2;
    }

    public static Bitmap createBitmap(int[] iArr, int i, int i2, int i3, int i4, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public void onCompleted(Bitmap bitmap) {
        C1275970jCS.LIZ(bitmap);
        Origin.callVoid();
    }

    public static Bitmap decodeFile(String str) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor fileDescriptor) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap decodeStream(InputStream inputStream) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(Picture picture) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap2;
        }
        C1275970jCS.LIZ(bitmap2);
        return bitmap2;
    }

    public static Bitmap decodeFile(String str, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public int getPixel(int i, int i2) {
        Bitmap bitmap;
        if (!ABFrescoBitmapGetPixelOpt.LIZ()) {
            return ((Integer) Origin.call()).intValue();
        }
        try {
            bitmap = (Bitmap) This.get();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.BitmapLancet", "getPixel", "java/lang/Throwable", ProfileManager.VERSION);
            bitmap = null;
        }
        try {
            return ((Integer) Origin.call()).intValue();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.BitmapLancet", "getPixel", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap.copy(Bitmap.Config.ARGB_8888, false), i, i2);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.la.BitmapLancet", "getPixel", "java/lang/Throwable", ProfileManager.VERSION);
                return 0;
            }
        }
    }

    public static Bitmap decodeByteArray(byte[] bArr, int i, int i2) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap decodeFileDescriptor(FileDescriptor fileDescriptor, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(int[] iArr, int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        Bitmap bitmap2 = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap2;
        }
        C1275970jCS.LIZ(bitmap2);
        return bitmap2;
    }

    public static Bitmap decodeByteArray(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) Origin.call();
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(int i, int i2, Bitmap.Config config, boolean z) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(Picture picture, int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(int i, int i2, Bitmap.Config config, boolean z, ColorSpace colorSpace) {
        Bitmap bitmap = (Bitmap) Origin.call();
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bitmap;
        }
        C1275970jCS.LIZ(bitmap);
        return bitmap;
    }

    public void getPixels(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        Bitmap bitmap;
        if (!ABFrescoBitmapGetPixelOpt.LIZ()) {
            Origin.callVoid();
        }
        try {
            bitmap = (Bitmap) This.get();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.BitmapLancet", "getPixels", "java/lang/Throwable", ProfileManager.VERSION);
            bitmap = null;
        }
        try {
            Origin.callVoid();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.BitmapLancet", "getPixels", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap.copy(Bitmap.Config.ARGB_8888, false), iArr, i, i2, i3, i4, i5, i6);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.la.BitmapLancet", "getPixels", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
