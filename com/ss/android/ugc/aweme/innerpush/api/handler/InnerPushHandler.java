package com.ss.android.ugc.aweme.innerpush.api.handler;

import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes44.dex */
public interface InnerPushHandler extends IInnerPushHandler {
    String businessType();

    void receiveInnerPush(InnerPushMessage innerPushMessage, boolean z);

    @Deprecated(message = "平台化后将下线该接口")
    CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> list);

    CheckResult shouldShowInnerPush(InnerPushMessage innerPushMessage);

    void showAssembleInnerPush(List<InnerPushMessage> list);

    void showInnerPush(InnerPushMessage innerPushMessage);
}
