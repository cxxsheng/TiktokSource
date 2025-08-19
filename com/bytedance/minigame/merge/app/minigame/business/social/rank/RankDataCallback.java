package com.bytedance.minigame.merge.app.minigame.business.social.rank;

/* loaded from: classes4.dex */
public interface RankDataCallback {
    void onException(Throwable th);

    void onInternalFailed(String str);

    void onRequestFail();

    void onSucceed(String str);
}
