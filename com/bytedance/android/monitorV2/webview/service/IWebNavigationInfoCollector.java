package com.bytedance.android.monitorV2.webview.service;

import com.bytedance.android.monitorV2.event.HybridEvent;

/* loaded from: classes48.dex */
public interface IWebNavigationInfoCollector {
    void onEventEnqueue(HybridEvent hybridEvent);

    void onPageFinished(String str);

    void onPageStart(String str);
}
