package com.ss.android.ugc.aweme.innerpush.api;

import com.bytedance.push.PushBody;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.MockMarketingInnerPushContent;

/* loaded from: classes44.dex */
public interface IInnerPushPortingService {
    void delayTriggerByNative();

    boolean hasPulledWhenColdStart();

    void onGetInnerPushMessage(InnerPushMessage innerPushMessage);

    void onReceiveInnerPush(PushBody pushBody);

    void pullInnerPush(String str);

    void tryShowMarketingMockPush(MockMarketingInnerPushContent mockMarketingInnerPushContent);
}
