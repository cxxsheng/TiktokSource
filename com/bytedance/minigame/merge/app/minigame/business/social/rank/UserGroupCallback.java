package com.bytedance.minigame.merge.app.minigame.business.social.rank;

/* loaded from: classes4.dex */
public interface UserGroupCallback {
    void onException(Throwable th);

    void onInternalFailed(String str);

    void onNullResult();

    void onServerError(String str, int i);

    void onSucceed();

    void onUserGroupParamError(String str, String str2, String str3);
}
