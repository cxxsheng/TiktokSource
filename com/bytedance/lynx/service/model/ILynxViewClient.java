package com.bytedance.lynx.service.model;

import java.util.Map;

/* loaded from: classes47.dex */
public interface ILynxViewClient {

    /* loaded from: classes35.dex */
    public static final class DefaultImpls {
        public static void onTimingSetup(ILynxViewClient iLynxViewClient, Map<String, ? extends Object> map) {
        }

        public static void onTimingUpdate(ILynxViewClient iLynxViewClient, Map<String, ? extends Object> map, Map<String, Long> map2, String str) {
        }
    }

    void onDestroy();

    void onFirstLoadPerfReady();

    void onFirstScreen();

    void onLoadFailed(String str);

    void onLoadSuccess();

    void onPageStart(String str);

    void onPageUpdate();

    void onReceivedError(LynxServiceError lynxServiceError);

    void onReceivedError(String str);

    void onRuntimeReady();

    void onTimingSetup(Map<String, ? extends Object> map);

    void onTimingUpdate(Map<String, ? extends Object> map, Map<String, Long> map2, String str);
}
