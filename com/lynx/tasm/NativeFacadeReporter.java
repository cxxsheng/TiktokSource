package com.lynx.tasm;

import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.performance.performanceobserver.PerformanceEntryConverter;

/* loaded from: classes46.dex */
public class NativeFacadeReporter {
    public LynxViewClientV2 mClient;

    public void setTemplateLoadClientV2(LynxViewClientV2 lynxViewClientV2) {
        this.mClient = lynxViewClientV2;
    }

    private void onPerformanceEvent(ReadableMap readableMap) {
        LynxViewClientV2 lynxViewClientV2 = this.mClient;
        if (lynxViewClientV2 == null) {
            return;
        }
        lynxViewClientV2.onPerformanceEvent(PerformanceEntryConverter.makePerformanceEntry(readableMap));
    }
}
