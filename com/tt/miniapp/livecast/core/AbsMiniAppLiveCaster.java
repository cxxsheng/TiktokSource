package com.tt.miniapp.livecast.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsMiniAppLiveCaster {
    public static final Companion Companion = new Companion();
    public final String appId;
    public final Context context;
    public final IFrameReader frameReader;
    public boolean isLiveCasting;
    public OnLiveCastErrorListener mErrorListener;
    public final Object mLock;
    public final int pixelFormat;

    public interface OnLiveCastErrorListener {
        void onLiveCastError(Throwable th);
    }

    @JvmStatic
    public static final AbsMiniAppLiveCaster createLiveCasterByType(int i, Context context, String str, int i2, IFrameReader iFrameReader) {
        return Companion.createLiveCasterByType(i, context, str, i2, iFrameReader);
    }

    public abstract Chain<Throwable> prepareLiveCaster(Activity activity);

    public abstract Chain<Throwable> releaseLiveCast();

    public abstract Chain<Throwable> startLiveCast(Activity activity, Rect rect, int i, int i2);

    public abstract Chain<Throwable> stopLiveCast();

    public final String getAppId() {
        return this.appId;
    }

    public final Context getContext() {
        return this.context;
    }

    public final IFrameReader getFrameReader() {
        return this.frameReader;
    }

    public final Object getMLock() {
        return this.mLock;
    }

    public final int getPixelFormat() {
        return this.pixelFormat;
    }

    public final boolean isLiveCasting() {
        return this.isLiveCasting;
    }

    public final void removeOnLiveCastErrorListener() {
        synchronized (this.mLock) {
            this.mErrorListener = null;
        }
    }

    public final void setLiveCasting(boolean z) {
        this.isLiveCasting = z;
    }

    public final void setPreferredFps(int i) {
        this.frameReader.setFramePerSecond(i);
    }

    public final void setOnLiveCastErrorListener(OnLiveCastErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.mLock) {
            this.mErrorListener = listener;
        }
    }

    public final void onLiveCastError(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        synchronized (this.mLock) {
            OnLiveCastErrorListener onLiveCastErrorListener = this.mErrorListener;
            if (onLiveCastErrorListener != null) {
                onLiveCastErrorListener.onLiveCastError(tr);
            }
        }
    }

    public AbsMiniAppLiveCaster(Context context, String appId, int i, IFrameReader frameReader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(frameReader, "frameReader");
        this.context = context;
        this.appId = appId;
        this.pixelFormat = i;
        this.frameReader = frameReader;
        this.mLock = new Object();
    }

    public static final class Companion {
        @JvmStatic
        public final AbsMiniAppLiveCaster createLiveCasterByType(int i, Context context, String appId, int i2, IFrameReader frameReader) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(frameReader, "frameReader");
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("supprot liveCaster type:");
                    sb.append(i);
                    BdpLogger.i("MiniAppScreenProjector", StringBuilderCache.release(sb));
                } else if (Build.VERSION.SDK_INT >= 26) {
                    return new WindowCaptureCaster(context, appId, i2, frameReader);
                }
                return null;
            }
            return new MediaProjectorLiveCaster(context, appId, i2, frameReader);
        }
    }
}
