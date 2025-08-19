package com.bytedance.im.core.mi;

import android.content.Context;
import android.util.Log;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.mi.IBeanCreateService;
import com.bytedance.im.core.client.mi.IIMManagerService;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService;
import com.bytedance.im.core.client.mi.IIMSdkEnvService;
import com.bytedance.im.core.client.mi.IIMSdkModelService;
import com.bytedance.im.core.client.mi.IIMUtilService;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.model.TraceStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMSdkClient implements IIMSdkClient {
    public final Lazy imSdkContext$delegate;

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public long getInitTime() {
        return getImSdkContext().LJIIL;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void onAppEnterBackground() {
        getImSdkContext().onAppEnterBackground();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void onAppEnterForeground() {
        getImSdkContext().onAppEnterForeground();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void onSessionListTabShow() {
        getImSdkContext().onSessionListTabShow();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void refreshToken() {
        getImSdkContext().refreshToken();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void release() {
        getImSdkContext().release();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void tryTriggerMobEnterList() {
        getImSdkContext().tryTriggerMobEnterList();
    }

    private final IMSdkContext getImSdkContext() {
        return (IMSdkContext) this.imSdkContext$delegate.getValue();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IBeanCreateService getBeanCreateService() {
        return getImSdkContext().getBeanCreateService();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMManagerService getIIMManagerService() {
        return getImSdkContext().getIIMManagerService();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMSdkDependencyInjectService getIIMSdkDependencyInjectService() {
        IMSdkContext imSdkContext = getImSdkContext();
        imSdkContext.getClass();
        return (IMSdkDependencyInjectServiceImpl) imSdkContext.LJIILJJIL(IMSdkDependencyInjectServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMSdkEnvService getIIMSdkEnvService() {
        IMSdkContext imSdkContext = getImSdkContext();
        imSdkContext.getClass();
        return (IMSdkEnvServiceImpl) imSdkContext.LJIILJJIL(IMSdkEnvServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMSdkModelService getIIMSdkModelService() {
        return getImSdkContext().getIIMSdkModelService();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMUtilService getIIMUtilService() {
        return getImSdkContext().getIIMUtilService();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IIMSdkDBHelper getIMDBHelper() {
        return getImSdkContext().getIMDBHelper();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IMHandlerCenter getIMHandlerCenter() {
        IMSdkContext imSdkContext = getImSdkContext();
        imSdkContext.getClass();
        return (IMHandlerCenter) imSdkContext.LJIILJJIL(IMHandlerCenter.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public IMOptions getOptions() {
        return getImSdkContext().getOptions();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public String getSecUid() {
        return getImSdkContext().getSecUid();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public long getUid() {
        return getImSdkContext().getUid();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void setBridge(IClientBridge iClientBridge) {
        getImSdkContext().setBridge(iClientBridge);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void logout(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        getImSdkContext().logout(from);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void syncMsgByUser(GetUserMsgParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getImSdkContext().syncMsgByUser(params);
    }

    public IMSdkClient(InitConfig initConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        if (!initConfig.isMainProcess()) {
            IImSDKMonitor iImSDKMonitorLIZJ = initConfig.LIZJ();
            if (iImSDKMonitorLIZJ != null) {
                iImSDKMonitorLIZJ.alogi("IMSdkClient", "should not init im sdk when not main process", new IllegalStateException("should not init im sdk when not main process"));
            }
            IImSDKMonitor iImSDKMonitorLIZJ2 = initConfig.LIZJ();
            if (iImSDKMonitorLIZJ2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stack", Log.getStackTraceString(new Exception()));
                iImSDKMonitorLIZJ2.monitorTeaEvent("init_sdk_in_not_main_process", jSONObject);
            }
        }
        this.imSdkContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(initConfig, 76));
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void clearData(String aid, String uid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        getImSdkContext().clearData(aid, uid);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void login(String from, IMEnum.LoginSdkSource source) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(source, "source");
        getImSdkContext().login(from, source);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void onGetWsMsg(String encodeType, byte[] payload, TraceStruct traceParam) {
        Intrinsics.checkNotNullParameter(encodeType, "encodeType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(traceParam, "traceParam");
        getImSdkContext().onGetWsMsg(encodeType, payload, traceParam);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void preInit(Context context, IClientBridge bridge, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(from, "from");
        getImSdkContext().preInit(context, bridge, from);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public void init(Context context, IMOptions options, IClientBridge iClientBridge, String from, IImSDKMonitor iImSDKMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(from, "from");
        getImSdkContext().init(context, options, iClientBridge, from, iImSDKMonitor);
    }
}
