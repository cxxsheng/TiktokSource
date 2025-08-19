package com.tt.miniapp.livecast.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapp.livecast.core.WindowCaptureCaster;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS24S0202000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WindowCaptureCaster extends AbsMiniAppLiveCaster {
    public static final Companion Companion = new Companion();
    public Activity mActivity;
    public Bitmap mCacheBitmap;
    public CaptureHandler mHandler;
    public final Lazy mHandlerThread$delegate;
    public ImageWriter mImageWriter;

    public static final class Companion {
    }

    public final HandlerThread getMHandlerThread() {
        return (HandlerThread) this.mHandlerThread$delegate.getValue();
    }

    public final synchronized void releaseCacheBitmap() {
        this.mCacheBitmap = null;
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> releaseLiveCast() {
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 586)).certain(new ALambdaS998S0100000_11(this, 78));
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> stopLiveCast() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(getMLock());
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 587));
        chainJoin.unlock(getMLock());
        return chainJoin;
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> prepareLiveCaster(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return Chain.Companion.create().map((AnonymousClass1) new Function2<Flow, Object, Throwable>() { // from class: com.tt.miniapp.livecast.core.WindowCaptureCaster.prepareLiveCaster.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return null;
            }
        });
    }

    public final ImageWriter createImageWriter(Surface surface) {
        if (Build.VERSION.SDK_INT >= 29) {
            ImageWriter imageWriterNewInstance = ImageWriter.newInstance(surface, 3, getPixelFormat());
            Intrinsics.checkNotNullExpressionValue(imageWriterNewInstance, "{\n            ImageWrite…3, pixelFormat)\n        }");
            return imageWriterNewInstance;
        }
        ImageWriter imageWriterNewInstance2 = ImageWriter.newInstance(surface, 3);
        Intrinsics.checkNotNullExpressionValue(imageWriterNewInstance2, "{\n            ImageWrite…nce(surface, 3)\n        }");
        return imageWriterNewInstance2;
    }

    public final class CaptureHandler extends BdpHandler {
        public final long defaultCaptureInterval;
        public final /* synthetic */ WindowCaptureCaster this$0;

        /* renamed from: com_tt_miniapp_livecast_core_WindowCaptureCaster$CaptureHandler_-1112952550_android_view_PixelCopy_request, reason: not valid java name */
        public static void m1061x1c5a64ef(Window window, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
                return;
            }
            Object[] objArr = {window, bitmap, onPixelCopyFinishedListener, handler};
            if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
            extraInfo.setHashTokenValue(-1112952550);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            PixelCopy.request(window, bitmap, onPixelCopyFinishedListener, handler);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_tt_miniapp_livecast_core_WindowCaptureCaster$CaptureHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_tt_miniapp_livecast_core_WindowCaptureCaster$CaptureHandler_fork_by_async_handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1100) {
                Object mLock = this.this$0.getMLock();
                WindowCaptureCaster windowCaptureCaster = this.this$0;
                synchronized (mLock) {
                    Activity activity = windowCaptureCaster.mActivity;
                    if (activity != null) {
                        Intrinsics.checkNotNull(activity);
                        if (!activity.isFinishing()) {
                            if (windowCaptureCaster.isLiveCasting()) {
                                Activity activity2 = this.this$0.mActivity;
                                Intrinsics.checkNotNull(activity2);
                                Window window = activity2.getWindow();
                                Object obj = msg.obj;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tt.miniapp.livecast.core.WindowCaptureCaster.Param");
                                final Param param = (Param) obj;
                                final Bitmap bitmapCreateBitmap = this.this$0.createBitmap(param.screenWidth, param.screenHeight, Bitmap.Config.RGB_565);
                                try {
                                    final WindowCaptureCaster windowCaptureCaster2 = this.this$0;
                                    m1061x1c5a64ef(window, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tt.miniapp.livecast.core.WindowCaptureCaster$CaptureHandler$handleMessage$2
                                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                        public final void onPixelCopyFinished(int i) {
                                            if (i == 0) {
                                                Object mLock2 = windowCaptureCaster2.getMLock();
                                                WindowCaptureCaster windowCaptureCaster3 = windowCaptureCaster2;
                                                Bitmap bitmap = bitmapCreateBitmap;
                                                synchronized (mLock2) {
                                                    ImageWriter imageWriter = windowCaptureCaster3.mImageWriter;
                                                    if (imageWriter != null) {
                                                        try {
                                                            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
                                                            for (Image.Plane plane : imageDequeueInputImage.getPlanes()) {
                                                                bitmap.copyPixelsToBuffer(plane.getBuffer());
                                                            }
                                                            imageWriter.queueInputImage(imageDequeueInputImage);
                                                        } catch (Throwable th) {
                                                            CatcherTrace.reportThrowable(th, "c.tt.m.liv7.co.WindowCaptureCaster$CaptureHandler$handleMessage$2", "onPixelCopyFinished", "java/lang/Throwable", ProfileManager.VERSION);
                                                            BdpLogger.e("WindowCaptureCaster", "dequeueInputImage with exception", th);
                                                        }
                                                    }
                                                }
                                            } else {
                                                BdpLogger.e("WindowCaptureCaster", "copy screen pixel fail", Integer.valueOf(i));
                                            }
                                            Object mLock3 = windowCaptureCaster2.getMLock();
                                            WindowCaptureCaster windowCaptureCaster4 = windowCaptureCaster2;
                                            WindowCaptureCaster.CaptureHandler captureHandler = this;
                                            WindowCaptureCaster.Param param2 = param;
                                            synchronized (mLock3) {
                                                if (windowCaptureCaster4.isLiveCasting()) {
                                                    captureHandler.sendCaptureMessage(param2, captureHandler.defaultCaptureInterval);
                                                }
                                            }
                                        }
                                    }, this);
                                    return;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.tt.m.liv7.co.win10", "com_tt_miniapp_livecast_core_WindowCaptureCaster$CaptureHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    BdpLogger.e("WindowCaptureCaster", "copy screen with exception", th);
                                    return;
                                }
                            }
                        }
                    }
                    return;
                }
            }
            super.handleMessage(msg);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CaptureHandler(WindowCaptureCaster windowCaptureCaster, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.this$0 = windowCaptureCaster;
            this.defaultCaptureInterval = 20L;
        }

        public final void sendCaptureMessage(Param param, long j) {
            Intrinsics.checkNotNullParameter(param, "param");
            Message messageObtain = Message.obtain(this);
            messageObtain.what = 1100;
            messageObtain.obj = param;
            sendMessageDelayed(messageObtain, j);
        }

        public final void sendCaptureMessage(Rect cropRect, int i, int i2, long j) {
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            Message messageObtain = Message.obtain(this);
            WindowCaptureCaster windowCaptureCaster = this.this$0;
            messageObtain.what = 1100;
            messageObtain.obj = new Param(windowCaptureCaster, i, i2, cropRect);
            sendMessage(messageObtain);
        }
    }

    public final synchronized Bitmap createBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null && bitmap.getWidth() == i && bitmap.getHeight() == i2 && bitmap.getConfig() == config) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        this.mCacheBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final class Param {
        public final Rect rect;
        public final int screenHeight;
        public final int screenWidth;
        public final /* synthetic */ WindowCaptureCaster this$0;

        public Param(WindowCaptureCaster windowCaptureCaster, int i, int i2, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            this.this$0 = windowCaptureCaster;
            this.screenWidth = i;
            this.screenHeight = i2;
            this.rect = rect;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCaptureCaster(Context context, String appId, int i, IFrameReader frameReader) {
        super(context, appId, i, frameReader);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
        this.mHandlerThread$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(556));
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> startLiveCast(Activity activity, Rect cropRect, int i, int i2) {
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        synchronized (getMLock()) {
            Boolean boolValueOf = null;
            if (activity != null) {
                if (!activity.isFinishing()) {
                    this.mActivity = activity;
                    if (isLiveCasting()) {
                        return Chain.Companion.simple(null);
                    }
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.lock(getMLock());
                    Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS24S0202000_11(this, i, i2, cropRect, 4)).map(new ALambdaS24S0202000_11(this, cropRect, i, i2, 5)).certain(new ALambdaS998S0100000_11(this, 79));
                    chainCertain.unlock(getMLock());
                    return chainCertain;
                }
            }
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal state activity :");
            sb.append(this.mActivity);
            sb.append(' ');
            Activity activity2 = this.mActivity;
            if (activity2 != null) {
                boolValueOf = Boolean.valueOf(activity2.isFinishing());
            }
            sb.append(boolValueOf);
            return companion.simple(new IllegalStateException(StringBuilderCache.release(sb)));
        }
    }
}
