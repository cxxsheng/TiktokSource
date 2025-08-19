package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.utils.uhdLogin.UhdLoginService")
/* loaded from: classes16.dex */
public interface IUhdLoginService extends IService {
    void releaseTimer(int i);

    void startTimer(int i);
}
