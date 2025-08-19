package com.ss.android.ugc.aweme.innerpush.api.impl;

import com.bytedance.push.PushBody;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.MockMarketingInnerPushContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DefaultPortingService implements IInnerPushPortingService {
    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void delayTriggerByNative() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public boolean hasPulledWhenColdStart() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void onGetInnerPushMessage(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void onReceiveInnerPush(PushBody pushBody) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void pullInnerPush(String str) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService
    public void tryShowMarketingMockPush(MockMarketingInnerPushContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }
}
