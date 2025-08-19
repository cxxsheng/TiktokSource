package com.tt.miniapp.livecast.core.decoder;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.livecast.core.LiveCastCache;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class LiveCastImageDecoder {
    public final Long decodeInterval;
    public final Handler handler;
    public final ImageReader imageReader;
    public volatile boolean isClosed;
    public long lastDecodeFrameTime;
    public final int maxImages;
    public final int pixelFormat;
    public final Bitmap.Config preferredBitmapConfig;
    public final long pushFrameDelay;
    public final int screenHeight;
    public final int screenWidth;

    public abstract Bitmap decodeImage(Image image);

    public final ImageReader getImageReader() {
        return this.imageReader;
    }

    public final long getLastDecodeFrameTime() {
        return this.lastDecodeFrameTime;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final void close() {
        this.handler.post(new Runnable() { // from class: com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder.close.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveCastImageDecoder.this.setClosed(true);
                QmiHandler.removeCallbacksAndMessages2(LiveCastImageDecoder.this.handler, null);
                LiveCastImageDecoder.this.getImageReader().close();
            }
        });
    }

    public final Surface getSurface() {
        Surface surface = this.imageReader.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "imageReader.surface");
        return surface;
    }

    public final void startReading() {
        this.imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder.startReading.1
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Image imageAcquireLatestImage;
                if (LiveCastImageDecoder.this.isClosed() || (imageAcquireLatestImage = LiveCastImageDecoder.this.getImageReader().acquireLatestImage()) == null) {
                    return;
                }
                if (!LiveCastImageDecoder.this.shouldDealFrame()) {
                    imageAcquireLatestImage.close();
                    return;
                }
                Bitmap bitmapDecodeImage = LiveCastImageDecoder.this.decodeImage(imageAcquireLatestImage);
                if (bitmapDecodeImage != null) {
                    LiveCastImageDecoder.this.sendOnFrameMessage(new CustomerProcessFrameReader.Frame(bitmapDecodeImage, System.currentTimeMillis()));
                }
            }
        }, this.handler);
    }

    public final boolean shouldDealFrame() {
        if (this.decodeInterval == null) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastDecodeFrameTime > this.decodeInterval.longValue()) {
            this.lastDecodeFrameTime = jElapsedRealtime;
            return true;
        }
        return false;
    }

    public final void setClosed(boolean z) {
        this.isClosed = z;
    }

    public final void setLastDecodeFrameTime(long j) {
        this.lastDecodeFrameTime = j;
    }

    public final void sendOnFrameMessage(CustomerProcessFrameReader.Frame frame) {
        Message messageObtain = Message.obtain(this.handler);
        messageObtain.what = 1001;
        messageObtain.obj = frame;
        this.handler.sendMessageDelayed(messageObtain, this.pushFrameDelay);
    }

    public static final class BitmapOption {
        public final Bitmap.Config originBitmapConfig;
        public final Bitmap.Config preferredBitmapConfig;

        public BitmapOption(Bitmap.Config originBitmapConfig, Bitmap.Config config) {
            Intrinsics.checkNotNullParameter(originBitmapConfig, "originBitmapConfig");
            this.originBitmapConfig = originBitmapConfig;
            this.preferredBitmapConfig = config;
        }
    }

    public final Bitmap createBitmap(int i, int i2, ByteBuffer byteBuffer, BitmapOption option) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        Intrinsics.checkNotNullParameter(option, "option");
        try {
            Bitmap.Config config = option.preferredBitmapConfig;
            if (config == null) {
                Bitmap bitmap = LiveCastCache.INSTANCE.get(i, i2, option.originBitmapConfig);
                bitmap.copyPixelsFromBuffer(byteBuffer);
                return bitmap;
            }
            return convertToPreferredFormat(i, i2, option.originBitmapConfig, config, byteBuffer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.dec.liv215", "cbit", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveCastImageDecoder", "createBitmap error:", e);
            return null;
        }
    }

    private final Bitmap convertToPreferredFormat(int i, int i2, Bitmap.Config config, Bitmap.Config config2, ByteBuffer byteBuffer) {
        try {
            LiveCastCache liveCastCache = LiveCastCache.INSTANCE;
            Bitmap bitmap = liveCastCache.get(i, i2, config);
            bitmap.copyPixelsFromBuffer(byteBuffer);
            Bitmap bitmap2 = liveCastCache.get(i, i2, config2);
            Canvas canvas = new Canvas();
            canvas.setBitmap(bitmap2);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
            liveCastCache.put(bitmap);
            return bitmap2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.dec.liv215", "con1tpre19for", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveCastImageDecoder", "convertToPreferredFormat fail:", e);
            return null;
        }
    }

    public LiveCastImageDecoder(int i, int i2, int i3, int i4, Handler handler, long j, Bitmap.Config config, Long l) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.screenWidth = i;
        this.screenHeight = i2;
        this.pixelFormat = i3;
        this.maxImages = i4;
        this.handler = handler;
        this.pushFrameDelay = j;
        this.preferredBitmapConfig = config;
        this.decodeInterval = l;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(screenWidth,…, pixelFormat, maxImages)");
        this.imageReader = imageReaderNewInstance;
    }
}
