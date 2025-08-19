package com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback;

/* loaded from: classes30.dex */
public interface StopCallback {

    public enum CallbackType {
        NO_RECORD_PERMISSION,
        NOT_START_RECORD,
        INTERNAL_ERROR,
        SUCCESS,
        EXCEPTION
    }

    void onException(Throwable th);

    void onFailed(CallbackType callbackType, String str);

    void onSucceed(String str, int i);
}
