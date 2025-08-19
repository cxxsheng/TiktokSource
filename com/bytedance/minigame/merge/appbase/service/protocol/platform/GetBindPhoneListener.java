package com.bytedance.minigame.merge.appbase.service.protocol.platform;

/* loaded from: classes4.dex */
public interface GetBindPhoneListener {
    void onFail(int i);

    void onSuccess(String str, String str2, String str3);

    void onUnbindPhoneNumber();
}
