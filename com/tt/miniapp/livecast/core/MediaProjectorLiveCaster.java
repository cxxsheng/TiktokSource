package com.tt.miniapp.livecast.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import kotlin.jvm.internal.ALambdaS24S0202000_11;
import kotlin.jvm.internal.ALambdaS350S0300000_35;
import kotlin.jvm.internal.ALambdaS38S0102000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MediaProjectorLiveCaster extends AbsMiniAppLiveCaster {
    public MediaProjection mMediaProjection;
    public final MediaProjectorLiveCaster$mMediaProjectionCallback$1 mMediaProjectionCallback;
    public VirtualDisplay mVirtualDisplay;

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> releaseLiveCast() {
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 580)).certain(new ALambdaS998S0100000_11(this, 73));
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> stopLiveCast() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(getMLock());
        Chain chainJoin = chainCreate.join(new ALambdaS948S0100000_11(this, 582));
        chainJoin.unlock(getMLock());
        return chainJoin;
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> prepareLiveCaster(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        LiveCastForegroundServiceHelper liveCastForegroundServiceHelper = LiveCastForegroundServiceHelper.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        return liveCastForegroundServiceHelper.startForegroundService(application, getAppId()).map(new ALambdaS350S0300000_35(application, activity, this, 9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.livecast.core.MediaProjectorLiveCaster$mMediaProjectionCallback$1] */
    public MediaProjectorLiveCaster(Context context, String appId, int i, IFrameReader frameReader) {
        super(context, appId, i, frameReader);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
        this.mMediaProjectionCallback = new MediaProjection.Callback() { // from class: com.tt.miniapp.livecast.core.MediaProjectorLiveCaster$mMediaProjectionCallback$1
            @Override // android.media.projection.MediaProjection.Callback
            public void onStop() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on mediaProjection callback stop isLiveCasting:");
                sb.append(this.this$0.isLiveCasting());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                Object mLock = this.this$0.getMLock();
                MediaProjectorLiveCaster mediaProjectorLiveCaster = this.this$0;
                synchronized (mLock) {
                    if (mediaProjectorLiveCaster.isLiveCasting()) {
                        mediaProjectorLiveCaster.onLiveCastError(new IllegalStateException("mediaProjection stop when liveCasting"));
                    }
                }
            }
        };
    }

    @Override // com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster
    public Chain<Throwable> startLiveCast(Activity activity, Rect cropRect, int i, int i2) {
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        synchronized (getMLock()) {
            if (this.mMediaProjection == null) {
                return Chain.Companion.simple(new IllegalStateException("mediaProjection is null plz call prepareLiveCaster first"));
            }
            if (isLiveCasting()) {
                return Chain.Companion.simple(null);
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(getMLock());
            Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS24S0202000_11(this, i, i2, cropRect, 3)).map(new ALambdaS38S0102000_11(this, i, i2, 4)).certain(new ALambdaS998S0100000_11(this, 74));
            chainCertain.unlock(getMLock());
            return chainCertain;
        }
    }
}
