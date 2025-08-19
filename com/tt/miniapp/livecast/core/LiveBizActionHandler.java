package com.tt.miniapp.livecast.core;

import android.view.Surface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class LiveBizActionHandler {
    public final String appId;
    public OnLiveBizEventListener listener;
    public LiveCastResultCallback<Surface> waitStartCallback;
    public LiveCastResultCallback<Object> waitStopCallback;

    public interface LiveCastResultCallback<T> {
        void onError(Throwable th);

        void onSucceed(T t2);
    }

    public interface OnLiveBizEventListener {
        void onCastStopReceived(boolean z, JSONObject jSONObject);
    }

    public abstract boolean isLiveCasting();

    public abstract void notifyErrorToLiveBiz(String str);

    public abstract void notifyLiveBizStartCast(String str, int i, int i2, JSONObject jSONObject);

    public abstract void notifyLiveBizStopCast(String str, JSONObject jSONObject);

    public final OnLiveBizEventListener getListener() {
        OnLiveBizEventListener onLiveBizEventListener = this.listener;
        if (onLiveBizEventListener != null) {
            return onLiveBizEventListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    public final void setListener(OnLiveBizEventListener onLiveBizEventListener) {
        Intrinsics.checkNotNullParameter(onLiveBizEventListener, "<set-?>");
        this.listener = onLiveBizEventListener;
    }

    public LiveBizActionHandler(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
    }

    public final void onReceivedLiveBizCastStop(boolean z, JSONObject jSONObject) {
        String strOptString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate onReceivedLiveBizCastStop success:");
        sb.append(z);
        sb.append("  extraParam");
        sb.append(jSONObject);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this) {
            LiveCastResultCallback<Object> liveCastResultCallback = this.waitStopCallback;
            if (liveCastResultCallback != null) {
                if (!z) {
                    if (jSONObject == null || (strOptString = jSONObject.optString("ERROR_MSG")) == null) {
                        strOptString = "empty msg";
                    }
                    LiveCastResultCallback<Object> liveCastResultCallback2 = this.waitStopCallback;
                    if (liveCastResultCallback2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request stop live cast error:");
                        sb2.append(strOptString);
                        liveCastResultCallback2.onError(new Throwable(StringBuilderCache.release(sb2)));
                    }
                } else {
                    liveCastResultCallback.onSucceed(jSONObject);
                }
                this.waitStopCallback = null;
                return;
            }
            getListener().onCastStopReceived(z, jSONObject);
        }
    }

    public final void requestLiveBizStopCast(String appId, LiveCastResultCallback<Object> callback, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            this.waitStopCallback = callback;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate requestLiveBizStopCast appId");
        sb.append(appId);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        notifyLiveBizStopCast(appId, jSONObject);
    }

    public final void onReceivedLiveBizCastStart(boolean z, Surface surface, JSONObject jSONObject) {
        String strOptString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate onReceivedLiveBizCastStart success:");
        sb.append(z);
        sb.append("  surface:");
        sb.append(surface);
        sb.append(" extraParam");
        sb.append(jSONObject);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this) {
            LiveCastResultCallback<Surface> liveCastResultCallback = this.waitStartCallback;
            if (liveCastResultCallback != null) {
                if (!z) {
                    if (jSONObject == null || (strOptString = jSONObject.optString("ERROR_MSG")) == null) {
                        strOptString = "empty msg";
                    }
                    LiveCastResultCallback<Surface> liveCastResultCallback2 = this.waitStartCallback;
                    if (liveCastResultCallback2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request start live cast error:");
                        sb2.append(strOptString);
                        liveCastResultCallback2.onError(new Throwable(StringBuilderCache.release(sb2)));
                    }
                } else {
                    liveCastResultCallback.onSucceed(surface);
                }
                this.waitStartCallback = null;
            }
        }
    }

    public final void requestLiveBizStartCast(String appId, int i, int i2, JSONObject jSONObject, LiveCastResultCallback<Surface> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            this.waitStartCallback = callback;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate requestLiveBizStartCast castWidth");
        sb.append(i);
        sb.append(" caseHeight");
        sb.append(i2);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        notifyLiveBizStartCast(appId, i, i2, jSONObject);
    }
}
