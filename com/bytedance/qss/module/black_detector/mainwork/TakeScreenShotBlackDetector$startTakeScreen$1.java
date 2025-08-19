package com.bytedance.qss.module.black_detector.mainwork;

import X.C02HI;
import X.C1255290if6;
import X.C1GTT;
import X.C2337291GUi;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Environment;
import android.view.PixelCopy;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TakeScreenShotBlackDetector$startTakeScreen$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2337291GUi a;

    public TakeScreenShotBlackDetector$startTakeScreen$1(C2337291GUi c2337291GUi) {
        this.a = c2337291GUi;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0HTM] */
    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        final C2337291GUi c2337291GUi = this.a;
        final Bitmap bitmap = c2337291GUi.LIZ;
        if (bitmap == null) {
            Intrinsics.throwNpe();
        }
        final ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 170);
        try {
            if (Build.VERSION.SDK_INT >= 26 && (window = C1255290if6.b) != null) {
                Rect rect = C1GTT.LIZ;
                ?? r1 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0HTM
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) throws IOException {
                        if (i == 0) {
                            C2337291GUi c2337291GUi2 = c2337291GUi;
                            Bitmap bitmap2 = bitmap;
                            c2337291GUi2.getClass();
                            if (Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                                if (!externalStoragePublicDirectory.exists()) {
                                    externalStoragePublicDirectory.mkdirs();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("takefile_");
                                sb.append(System.currentTimeMillis());
                                sb.append(".png");
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStoragePublicDirectory, StringBuilderCache.release(sb)));
                                    bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            Intrinsics.checkNotNullExpressionValue(String.format("onPixelCopyFinished SUCCESS", Arrays.copyOf(new Object[0], 0)), "java.lang.String.format(format, *args)");
                            aLambdaS935S0100000_51.invoke(bitmap);
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(String.format("onPixelCopyFinished Failed", Arrays.copyOf(new Object[0], 0)), "java.lang.String.format(format, *args)");
                    }
                };
                TransmitHandler transmitHandler = C02HI.LIZ;
                if (transmitHandler == null) {
                    Intrinsics.throwNpe();
                }
                C2337291GUi.LIZ(window, rect, bitmap, r1, transmitHandler);
            }
        } catch (Exception unused) {
        }
    }
}
