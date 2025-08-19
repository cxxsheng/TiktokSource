package com.bytedance.caijing.sdk.infra.base.api.container.view;

import android.content.Intent;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper.IJSBContext;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IDependency;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface CJJSBModuleView extends IDependency {
    void closeWebView(int i);

    void closeWebviews(List<String> list);

    void disableHistory();

    void executeBackBlock(String str, String str2, int i, String str3, String str4, String str5);

    String getAppId();

    IH5initTime getH5InitStatistics();

    long getH5InitTime();

    long getH5InitTimestamp();

    Object getHostInfo();

    HashMap<String, JSONObject> getMegaJSONObjectMap();

    String getMerchantId();

    String getSchema();

    String getUrl();

    Intent getViewOpenIntent(Object obj, Object obj2);

    void hideLoadingView();

    boolean isHybridkitKernel();

    boolean isSaasPage();

    boolean isSupportScheme(String str);

    void loginFailure(IJSBContext iJSBContext);

    void notifyEvent(CJEvent cJEvent);

    void onExecuteCloseCallback(String str);

    void openPageByscheme(Object obj);

    void sendPageStatus(int i, String str, String str2);

    void setBlockNativeBack();

    void showLoadingView();

    void upateSwitchDragback(int i);

    void updateWebViewVisibility();

    void updateWebviewInfo(String str);

    Map<String, String> updateWebviewTitle(String str, String str2);
}
