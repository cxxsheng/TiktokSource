package com.minigame.merge.miniapp.livecast.core.caster;

import X.C0JA6;
import X.C0JA8;
import X.C0JA9;
import X.C0JAB;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.ImageWriter;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS24S0202000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class WindowCaptureCaster extends C0JA6 {
    public Activity LJI;
    public final Lazy LJII;
    public SurfaceView LJIIIIZZ;
    public C0JA9 LJIIIZ;
    public ImageWriter LJIIJ;
    public Bitmap LJIIJJI;

    public final synchronized void LJ() {
        this.LJIIJJI = null;
    }

    @Override // X.C0JA6
    public final Chain<Throwable> LIZ() {
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 452)).certain(new ALambdaS998S0100000_11(this, 44));
    }

    @Override // X.C0JA6
    public final Chain<Throwable> LIZJ() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(this.LIZLLL);
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 453));
        chainJoin.unlock(this.LIZLLL);
        return chainJoin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCaptureCaster(BdpAppContext context, String appId, C0JA8 frameReader) {
        super(context, appId, frameReader);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(346));
    }

    public final synchronized Bitmap LIZLLL(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = this.LJIIJJI;
        if (bitmap != null && bitmap.getWidth() == i && bitmap.getHeight() == i2 && bitmap.getConfig() == config) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        this.LJIIJJI = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // X.C0JA6
    public final Chain<Throwable> LIZIZ(Activity activity, final Rect cropRect, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        synchronized (this.LIZLLL) {
            Boolean boolValueOf = null;
            if (activity != null) {
                if (!activity.isFinishing()) {
                    this.LJI = activity;
                    if (this.LJ) {
                        return Chain.Companion.simple(null);
                    }
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.lock(this.LIZLLL);
                    Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS24S0202000_11(this, i, i2, cropRect, 2)).map((Function2<? super Flow, ? super N, ? extends N>) new Function2() { // from class: com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster$startLiveCast$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            ImageWriter imageWriterNewInstance;
                            Flow map = (Flow) obj;
                            Surface surface = (Surface) obj2;
                            Intrinsics.checkNotNullParameter(map, "$this$map");
                            if (surface != null) {
                                WindowCaptureCaster windowCaptureCaster = this.this$0;
                                synchronized (windowCaptureCaster.LIZLLL) {
                                    if (windowCaptureCaster.LJIIIZ == null) {
                                        Looper looper = ((HandlerThread) windowCaptureCaster.LJII.getValue()).getLooper();
                                        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.looper");
                                        C0JA9 c0ja9 = new C0JA9(windowCaptureCaster, looper);
                                        QmiHandler.setName2(c0ja9, "WindowCaptureCaster$startLiveCast$3_invoke_captureHandler");
                                        windowCaptureCaster.LJIIIZ = c0ja9;
                                    }
                                    if (windowCaptureCaster.LJIIJ == null) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            imageWriterNewInstance = ImageWriter.newInstance(surface, 3, windowCaptureCaster.LIZIZ);
                                            Intrinsics.checkNotNullExpressionValue(imageWriterNewInstance, "{\n            ImageWrite…3, pixelFormat)\n        }");
                                        } else {
                                            imageWriterNewInstance = ImageWriter.newInstance(surface, 3);
                                            Intrinsics.checkNotNullExpressionValue(imageWriterNewInstance, "{\n            ImageWrite…nce(surface, 3)\n        }");
                                        }
                                        windowCaptureCaster.LJIIJ = imageWriterNewInstance;
                                    }
                                    windowCaptureCaster.LJ = true;
                                }
                                C0JA9 c0ja92 = this.this$0.LJIIIZ;
                                if (c0ja92 != null) {
                                    Rect cropRect2 = cropRect;
                                    int i3 = i;
                                    int i4 = i2;
                                    Intrinsics.checkNotNullParameter(cropRect2, "cropRect");
                                    Message messageObtain = Message.obtain(c0ja92);
                                    messageObtain.what = 1100;
                                    messageObtain.obj = new C0JAB(i3, i4, cropRect2);
                                    c0ja92.sendMessage(messageObtain);
                                    return null;
                                }
                                return null;
                            }
                            throw new IllegalStateException("bind FrameReader surface error");
                        }
                    }).certain(new ALambdaS998S0100000_11(this, 45));
                    chainCertain.unlock(this.LIZLLL);
                    return chainCertain;
                }
            }
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal state activity :");
            sb.append(this.LJI);
            sb.append(' ');
            Activity activity2 = this.LJI;
            if (activity2 != null) {
                boolValueOf = Boolean.valueOf(activity2.isFinishing());
            }
            sb.append(boolValueOf);
            return companion.simple(new IllegalStateException(StringBuilderCache.release(sb)));
        }
    }
}
