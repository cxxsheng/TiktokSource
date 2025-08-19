package com.lynx.tasm.service;

import X.InterfaceC2293061EiT;
import android.content.Context;
import com.lynx.devtoolwrapper.LynxBaseInspectorOwnerNG;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.devtoolwrapper.LynxDevtoolCardListener;
import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxView;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public interface ILynxDevToolService extends IServiceProvider {
    LynxBaseInspectorOwnerNG createInspectorOwner(LynxView lynxView);

    InterfaceC2293061EiT createLogBox(LynxDevtool lynxDevtool);

    void devtoolEnvInit(Context context);

    void devtoolEnvSetDevToolLibraryLoader(INativeLibraryLoader iNativeLibraryLoader);

    Class<? extends LynxModule> getDevToolSetModuleClass();

    Class<? extends LynxModule> getDevToolWebSocketModuleClass();

    boolean getDevtoolBooleanEnv(String str, Boolean bool);

    Set<String> getDevtoolGroupEnv(String str);

    Integer getDevtoolIntEnv(String str, Integer num);

    Class<? extends LynxModule> getLynxTrailModule();

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void globalDebugBridgeOnPerfMetricsEvent(String str, JSONObject jSONObject, int i);

    Boolean globalDebugBridgePrepareRemoteDebug(String str);

    void globalDebugBridgeRegisterCardListener(LynxDevtoolCardListener lynxDevtoolCardListener);

    void globalDebugBridgeSetAppInfo(Context context, Map<String, String> map);

    void globalDebugBridgeSetContext(Context context);

    Boolean globalDebugBridgeShouldPrepareRemoteDebug(String str);

    void globalDebugBridgeStartRecord();

    boolean isDevtoolAttached();

    void setDevtoolEnv(String str, Object obj);

    void setDevtoolGroupEnv(String str, Set<String> set);

    /* renamed from: com.lynx.tasm.service.ILynxDevToolService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxDevToolService iLynxDevToolService) {
            return ILynxDevToolService.class;
        }
    }
}
