package com.ss.android.ugc.aweme.teen.base.utils;

import X.C0ODD;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BitmapUtilKt {
    public static final Bitmap LIZ(TextureView textureView, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(textureView, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            return textureView.getBitmap(Bitmap.createBitmap(textureView.getResources().getDisplayMetrics(), textureView.getWidth(), textureView.getHeight(), config));
        }
        return null;
    }

    public static final Bitmap getConfigBitmap(SurfaceView surfaceView, Bitmap.Config config) {
        SurfaceHolder holder;
        Surface surface;
        Intrinsics.checkNotNullParameter(surfaceView, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (surfaceView.getWidth() / 2.0d), (int) (surfaceView.getHeight() / 2.0d), config);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (Build.VERSION.SDK_INT >= 24 && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
            C0ODD c0odd = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ODD
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BitmapUtilKt_getConfigBitmap");
            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c0odd, transmitHandler};
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                    extraInfo.setHashTokenValue(-1750920795);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                }
            }
            PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c0odd, transmitHandler);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }
}
