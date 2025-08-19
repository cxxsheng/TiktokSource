package com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback;

/* loaded from: classes30.dex */
public interface TrimCallback {

    public enum CallbackType {
        ILLEGAL_TRIM_PARAM,
        ILLEGAL_VIDEO_PATH_PARAM,
        ILLEGAL_RANGE_PARAM,
        INTERNAL_ERROR,
        SUCCESS,
        EXCEPTION
    }

    void onException(Throwable th);

    void onFailed(CallbackType callbackType, String str);

    void onSucceed(String str, Integer num);
}
