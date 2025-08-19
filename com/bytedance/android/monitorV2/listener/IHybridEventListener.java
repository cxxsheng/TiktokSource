package com.bytedance.android.monitorV2.listener;

import com.bytedance.android.monitorV2.event.HybridEvent;

/* loaded from: classes48.dex */
public interface IHybridEventListener {
    void onEventCreated(HybridEvent hybridEvent);

    void onEventSampled(HybridEvent hybridEvent);

    void onEventTerminated(HybridEvent hybridEvent);

    void onEventUpdated(HybridEvent hybridEvent);

    void onEventUploaded(HybridEvent hybridEvent);
}
