package com.bytedance.caijing.sdk.infra.base.api.container.old_container;

import com.android.ttcjpaysdk.base.service.ICJExternalEventCenterCallback;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface CJExternalEventService extends ICJService {
    void enqueueEvent(String str, long j, JSONObject jSONObject);

    Object registerJsEventSubscriber(String str, ICJExternalEventCenterCallback iCJExternalEventCenterCallback);

    Object registerSubscriber(String str, long j, String str2, ICJExternalEventCenterCallback iCJExternalEventCenterCallback);

    void unregisterJsEventSubscriber(String str, Object obj);

    void unregisterSubscriber(Object obj, String str);
}
