package com.lynx.tasm.ui.image.helper;

import X.C1890170zB6;
import X.InterfaceC1890990zCQ;
import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes32.dex */
public class ByteDanceFrescoUtils {
    public static Method sPauseAnimationMethod = null;
    public static Method sSetCustomParam = null;
    public static Method sSetPreDecodeFrameCountMethod = null;
    public static Method sSetPrivateFrameSchedulerMethod = null;
    public static boolean sSupportPause = true;
    public static boolean sSupportSetCustomParam = true;

    static {
        try {
            sSetPreDecodeFrameCountMethod = ImageDecodeOptionsBuilder.class.getDeclaredMethod("setPreDecodeFrameCount", Integer.TYPE);
        } catch (Throwable th) {
            LLog.e("Fresco", Log.getStackTraceString(th));
        }
        try {
            sSetPrivateFrameSchedulerMethod = AnimatedDrawable2.class.getDeclaredMethod("setPrivateFrameScheduler", InterfaceC1890990zCQ.class);
        } catch (Throwable th2) {
            LLog.e("Fresco", Log.getStackTraceString(th2));
        }
    }

    public static ImageRequestBuilder fixAnimationBug(ImageRequestBuilder imageRequestBuilder) {
        fixAnimationBug(imageRequestBuilder, Bitmap.Config.ARGB_8888, false);
        return imageRequestBuilder;
    }

    public static void fixSlowBug(AnimatedDrawable2 animatedDrawable2) {
        if (sSetPrivateFrameSchedulerMethod == null) {
            return;
        }
        try {
            sSetPrivateFrameSchedulerMethod.invoke(animatedDrawable2, new C1890170zB6(animatedDrawable2.getAnimationBackend()));
        } catch (IllegalAccessException e) {
            LLog.e("Fresco", Log.getStackTraceString(e));
        } catch (InvocationTargetException e2) {
            LLog.e("Fresco", Log.getStackTraceString(e2));
        }
    }

    public static boolean pauseAnimation(AnimatedDrawable2 animatedDrawable2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!sSupportPause) {
            return false;
        }
        if (sPauseAnimationMethod == null) {
            try {
                sPauseAnimationMethod = AnimatedDrawable2.class.getDeclaredMethod("pause", new Class[0]);
            } catch (NoSuchMethodException e) {
                sSupportPause = false;
                LLog.e("Fresco", Log.getStackTraceString(e));
                return false;
            }
        }
        try {
            sPauseAnimationMethod.invoke(animatedDrawable2, new Object[0]);
            return true;
        } catch (IllegalAccessException e2) {
            sSupportPause = false;
            LLog.e("Fresco", Log.getStackTraceString(e2));
            return false;
        } catch (InvocationTargetException e3) {
            sSupportPause = false;
            LLog.e("Fresco", Log.getStackTraceString(e3));
            return false;
        }
    }

    public static void setCustomParam(ImageRequestBuilder imageRequestBuilder, Map<String, String> map) {
        if (!sSupportSetCustomParam) {
            return;
        }
        if (sSetCustomParam == null) {
            try {
                sSetCustomParam = ImageRequestBuilder.class.getDeclaredMethod("setCustomParam", Map.class);
            } catch (Throwable th) {
                LLog.e("Fresco", Log.getStackTraceString(th));
                sSupportSetCustomParam = false;
                return;
            }
        }
        try {
            sSetCustomParam.invoke(imageRequestBuilder, map);
        } catch (Throwable th2) {
            LLog.e("Fresco", Log.getStackTraceString(th2));
        }
    }

    public static ImageRequestBuilder fixAnimationBug(ImageRequestBuilder imageRequestBuilder, Bitmap.Config config, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ILynxImageService iLynxImageService;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(config);
        Method method = sSetPreDecodeFrameCountMethod;
        if (method != null) {
            try {
                method.invoke(imageDecodeOptionsBuilder, 0);
            } catch (IllegalAccessException e) {
                LLog.e("Fresco", Log.getStackTraceString(e));
            } catch (InvocationTargetException e2) {
                LLog.e("Fresco", Log.getStackTraceString(e2));
            }
        }
        if (z && (iLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class)) != null) {
            iLynxImageService.setCustomImageDecoder(imageDecodeOptionsBuilder);
        }
        imageRequestBuilder.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        return imageRequestBuilder;
    }
}
