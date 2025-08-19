package com.bytedance.minigame.merge.appbase.service.protocol.ad.callback;

/* loaded from: classes30.dex */
public abstract class AdCallback<T> {
    public abstract void onContextException();

    public abstract void onFailure(int i, int i2, String str, String str2, Throwable th);

    public abstract void onNotSupported();

    public abstract void onSuccess(T t2);

    public static class AdCallbackProxy<T> extends AdCallback<T> {
        public final AdCallback<T> mRealCallback;

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
        public void onContextException() {
            this.mRealCallback.onContextException();
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
        public void onNotSupported() {
            this.mRealCallback.onNotSupported();
        }

        public AdCallbackProxy(AdCallback<T> adCallback) {
            this.mRealCallback = adCallback;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
        public void onSuccess(T t2) {
            this.mRealCallback.onSuccess(t2);
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
        public void onFailure(int i, int i2, String str, String str2, Throwable th) {
            this.mRealCallback.onFailure(i, i2, str, str2);
        }
    }

    public final void onSuccess() {
        onSuccess(null);
    }

    public final void onFailure(int i, int i2, String str, String str2) {
        onFailure(i, i2, str, str2, null);
    }
}
