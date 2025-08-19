package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.AbsOpenPlatformReportMiniAppBatchLogMethodIDL;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AbsOpenPlatformReportMiniAppBatchLogMethod extends AbsOpenPlatformReportMiniAppBatchLogMethodIDL {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        ProcessMonitor processMonitor;
        BdpIPC bdpIpc;
        MiniAppInnerIpcProvider miniAppInnerIpcProvider;
        AbsOpenPlatformReportMiniAppBatchLogMethodIDL.OpenPlatformReportMiniAppBatchLogParamModel params = (AbsOpenPlatformReportMiniAppBatchLogMethodIDL.OpenPlatformReportMiniAppBatchLogParamModel) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(params.getAppID());
        if (bindLaunchInfo != null && (processMonitor = bindLaunchInfo.getProcessMonitor()) != null && (bdpIpc = processMonitor.getBdpIpc()) != null && (miniAppInnerIpcProvider = (MiniAppInnerIpcProvider) bdpIpc.create(MiniAppInnerIpcProvider.class)) != null) {
            miniAppInnerIpcProvider.reportMiniAppBatchLog(params.getAppID(), params.getName(), params.getEventName(), params.getEventInfo(), new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.AbsOpenPlatformReportMiniAppBatchLogMethod.handle.1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, String str2) {
                    String str3 = str;
                    if (i < 0) {
                        CompletionBlock<AbsOpenPlatformReportMiniAppBatchLogMethodIDL.OpenPlatformReportMiniAppBatchLogResultModel> completionBlock = callback;
                        if (str3 == null) {
                            str3 = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, str3, null, 4, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(AbsOpenPlatformReportMiniAppBatchLogMethodIDL.OpenPlatformReportMiniAppBatchLogResultModel.class), null, 2, null);
                }
            });
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -5, "process monitor is null", null, 4, null);
        }
    }
}
