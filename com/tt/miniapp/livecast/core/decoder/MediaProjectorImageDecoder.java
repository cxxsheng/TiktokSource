package com.tt.miniapp.livecast.core.decoder;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.Handler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MediaProjectorImageDecoder extends LiveCastImageDecoder {
    @Override // com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder
    public Bitmap decodeImage(Image image) {
        boolean z;
        Image.Plane plane;
        ByteBuffer buffer;
        Intrinsics.checkNotNullParameter(image, "image");
        try {
            try {
                int width = image.getWidth();
                int height = image.getHeight();
                Image.Plane[] planes = image.getPlanes();
                Intrinsics.checkNotNullExpressionValue(planes, "planes");
                if (planes.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((!z) && (buffer = (plane = planes[0]).getBuffer()) != null) {
                    int pixelStride = plane.getPixelStride();
                    Bitmap bitmapCreateBitmap = createBitmap(width + ((plane.getRowStride() - (pixelStride * width)) / pixelStride), height, buffer, new LiveCastImageDecoder.BitmapOption(Bitmap.Config.ARGB_8888, this.preferredBitmapConfig));
                    try {
                        image.close();
                        return bitmapCreateBitmap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.liv7.co.dec.med11", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("MediaProjectorImageDecoder", "close Image error:", th);
                        return bitmapCreateBitmap;
                    }
                }
                try {
                    image.close();
                    return null;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.tt.m.liv7.co.dec.med11", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("MediaProjectorImageDecoder", "close Image error:", th2);
                    return null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.dec.med11", "decim", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MediaProjectorImageDecoder", "decodeImage error:", e);
                try {
                    image.close();
                    return null;
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.tt.m.liv7.co.dec.med11", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("MediaProjectorImageDecoder", "close Image error:", th3);
                    return null;
                }
            }
        } catch (Throwable th4) {
            try {
                image.close();
                throw th4;
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.tt.m.liv7.co.dec.med11", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("MediaProjectorImageDecoder", "close Image error:", th5);
                throw th4;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaProjectorImageDecoder(int i, int i2, int i3, int i4, Handler handler, long j, Bitmap.Config config, Long l) {
        super(i, i2, i3, i4, handler, j, config, l);
        Intrinsics.checkNotNullParameter(handler, "handler");
    }
}
