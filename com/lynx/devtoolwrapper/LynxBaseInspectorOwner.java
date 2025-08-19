package com.lynx.devtoolwrapper;

import X.InterfaceC2292461EhV;
import X.InterfaceC2293081EiV;
import android.view.InputEvent;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.PageReloadHelper;
import com.lynx.tasm.behavior.LynxUIOwner;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public interface LynxBaseInspectorOwner {
    void attach(LynxView lynxView);

    void attachLynxUIOwnerToAgent(LynxUIOwner lynxUIOwner);

    void attachToDebugBridge(String str);

    void continueCasting();

    void destroy();

    void endTestbench(String str);

    void getConsoleObject(String str, boolean z, Callback callback);

    String getDebugInfoUrl();

    String getGroupID();

    void invokeCDPFromSDK(String str, InterfaceC2292461EhV interfaceC2292461EhV);

    void navigate(String str);

    long onBackgroundRuntimeCreated(String str);

    void onGlobalPropsUpdated(TemplateData templateData);

    void onPageUpdate();

    void onPerfMetricsEvent(String str, JSONObject jSONObject);

    void onReceiveMessageEvent(ReadableMap readableMap);

    void onRootViewInputEvent(InputEvent inputEvent);

    void onTemplateAssemblerCreated(long j);

    void pauseCasting();

    void reload(boolean z);

    void reload(boolean z, String str, boolean z2, int i);

    void savePostURL(String str);

    void sendConsoleMessage(String str, int i, long j);

    void sendFileByAgent(String str, String str2);

    void sendResponse(String str);

    void setDevToolDelegate(InterfaceC2293081EiV interfaceC2293081EiV);

    void setLynxInspectorConsoleDelegate(Object obj);

    void setReloadHelper(PageReloadHelper pageReloadHelper);

    void showErrorMessageOnConsole(LynxError lynxError);

    void showMessageOnConsole(String str, int i);

    void stopCasting();

    void updateScreenMetrics(int i, int i2, float f);
}
