package com.bytedance.caijing.sdk.biz.redpacket.api;

import android.view.View;
import com.android.ttcjpaysdk.base.service.ICJExternalEventCenterCallback;

/* loaded from: classes19.dex */
public interface ICJLynxComponent {
    View getCJLynxView();

    String getContainerId();

    void registerSubscriber(String str, long j, String str2, ICJExternalEventCenterCallback iCJExternalEventCenterCallback);

    void release();

    void sendEventToLynx(String str, Object obj);
}
