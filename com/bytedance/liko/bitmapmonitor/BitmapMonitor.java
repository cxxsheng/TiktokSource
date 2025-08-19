package com.bytedance.liko.bitmapmonitor;

import X.C1258980il3;
import X.C1278270jGA;
import X.C1278370jGK;
import Y.AConsumerS185S0000000_27;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.liko.bitmapmonitor.BitmapMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class BitmapMonitor {
    public static C1278370jGK imageUtils = new C1278370jGK();

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0jGJ] */
    public static void installObserver() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getAppId() > 0) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BitmapMonitor_installObserver_handler");
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS185S0000000_27(transmitHandler, new Runnable() { // from class: X.0jGJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    System.gc();
                    synchronized (this) {
                        Iterator<Map.Entry<Bitmap, C1258980il3>> it = BitmapMonitor.imageUtils.LIZ.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().LIZ();
                        }
                    }
                }
            }, 3));
            Context applicationContext = appContextManager.getApplicationContext();
            applicationContext.getResources().getDisplayMetrics();
            applicationContext.getResources().getDisplayMetrics();
        }
    }

    public static void report(C1258980il3 c1258980il3) throws JSONException {
        c1258980il3.LIZ();
    }

    public static void getBitmapInfo(Bitmap bitmap) {
    }

    public static Bitmap decodeFile(String str) {
        Bitmap bitmap = (Bitmap) new Object();
        getBitmapInfo(bitmap);
        return bitmap;
    }

    public static void setImageBitmap(Bitmap bitmap) {
        ImageView imageView = (ImageView) new Object();
        if (bitmap != null) {
            checkBitmapOverView(bitmap.getHeight(), bitmap.getWidth(), imageView);
        }
    }

    public static void setImageDrawable(Drawable drawable) {
        ImageView imageView = (ImageView) new Object();
        if (drawable != null) {
            checkBitmapOverView(drawable.getIntrinsicHeight(), drawable.getIntrinsicWidth(), imageView);
        }
    }

    public static void setImageResource(int i) throws Resources.NotFoundException {
        ImageView imageView = (ImageView) new Object();
        try {
            Drawable drawable = AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(i);
            if (drawable != null) {
                checkBitmapOverView(drawable.getIntrinsicHeight(), drawable.getIntrinsicWidth(), imageView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.bitmapmonitor.BitmapMonitor", "seimres2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Bitmap createBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = (Bitmap) new Object();
        getBitmapInfo(bitmap2);
        return bitmap2;
    }

    public static Bitmap decodeFile(String str, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) new Object();
        getBitmapInfo(bitmap);
        return bitmap;
    }

    public static Bitmap decodeResource(Resources resources, int i) {
        Bitmap bitmap = (Bitmap) new Object();
        getBitmapInfo(bitmap);
        return bitmap;
    }

    public static void checkBitmapOverView(int i, int i2, ImageView imageView) {
    }

    public static Bitmap decodeStream(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        Bitmap bitmap = (Bitmap) new Object();
        getBitmapInfo(bitmap);
        return bitmap;
    }

    public static Bitmap createBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) new Object();
        getBitmapInfo(bitmap);
        return bitmap;
    }

    public static Bitmap createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        Bitmap bitmap2 = (Bitmap) new Object();
        getBitmapInfo(bitmap2);
        return bitmap2;
    }

    public static void report(final int i, final int i2, final int i3, final int i4) {
        final String strLIZ;
        RuntimeException runtimeException = new RuntimeException("BitmapWarning:BitmapOverViewEvent");
        int i5 = C1278270jGA.LIZ;
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        if (3 < stackTrace.length && length > 3 && length <= stackTrace.length) {
            runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 3, length));
            strLIZ = C1278270jGA.LIZ(runtimeException);
            runtimeException.setStackTrace(stackTrace);
        } else {
            strLIZ = null;
        }
        Task.callInBackground(new Callable<Object>() { // from class: X.0il4
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String str = strLIZ;
                String name = ThreadMethodProxy.currentThread().getName();
                C1258980il3 c1258980il3 = new C1258980il3(i, System.currentTimeMillis(), i2, str, name, "BitmapOverViewEvent");
                c1258980il3.LJII = i4;
                c1258980il3.LJI = i3;
                BitmapMonitor.report(c1258980il3);
                return null;
            }
        });
    }

    public static Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Bitmap bitmap2 = (Bitmap) new Object();
        getBitmapInfo(bitmap2);
        return bitmap2;
    }

    public static Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        Bitmap bitmap2 = (Bitmap) new Object();
        getBitmapInfo(bitmap2);
        return bitmap2;
    }
}
