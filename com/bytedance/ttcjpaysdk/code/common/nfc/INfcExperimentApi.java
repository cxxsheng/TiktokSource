package com.bytedance.ttcjpaysdk.code.common.nfc;

/* loaded from: classes35.dex */
public interface INfcExperimentApi {
    void allowBizByNoNfcWay(boolean z);

    void allowRouteByPassWhiteList(boolean z);

    boolean isAllowBizByNoNfcWay();

    boolean isAllowRouteByPassWhiteList();

    void uninstallMiniAppPlugin();
}
