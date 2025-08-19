package com.bytedance.android.monitorV2.listener;

import com.bytedance.android.monitorV2.event.EventInfo;

/* loaded from: classes48.dex */
public interface IBusinessEventListener {
    void onEventCreated(EventInfo eventInfo);

    void onEventSampled(EventInfo eventInfo);

    void onEventTerminated(EventInfo eventInfo);

    void onEventUpdated(EventInfo eventInfo);

    void onEventUploaded(EventInfo eventInfo);
}
