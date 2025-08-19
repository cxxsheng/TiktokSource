package com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc;

import android.app.Application;
import android.os.Process;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.process.manager.base.ProcessManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class StarkIPCProvider implements IStarkIPCProvider {
    public static IStarkIPCProvider _starkIPCProvider;

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc.IStarkIPCProvider
    public Integer getPid() {
        return Integer.valueOf(Process.myPid());
    }

    public static IStarkIPCProvider getServerProxy() {
        if (_starkIPCProvider == null) {
            _starkIPCProvider = (IStarkIPCProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IStarkIPCProvider.class);
        }
        return _starkIPCProvider;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc.IStarkIPCProvider
    public Boolean killApp(String appId) {
        Application context = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        ProcessManager.finishAllAppAndKillProcess();
        return Boolean.TRUE;
    }

    @Override // com.minigame.merge.miniapphost.ubasicbase.stark.common.ipc.IStarkIPCProvider
    public Boolean checkAppProcessExist(String appId) {
        boolean z;
        Application context = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (ProcessManager.getBindLaunchInfo(appId) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
