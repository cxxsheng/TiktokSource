package com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback;

/* loaded from: classes30.dex */
public interface StartCallback {

    public enum CallbackType {
        ILLEGAL_RECORDABLE_PARAM,
        NO_RECORD_PERMISSION,
        HAS_START_RECORD,
        ILLEGAL_VIDEO_PATH,
        NOT_READY_RECORD,
        INTERNAL_ERROR,
        SUCCESS,
        EXCEPTION
    }

    void onException(Throwable th);

    void onFailed(CallbackType callbackType, String str);

    void onSucceed();
}
