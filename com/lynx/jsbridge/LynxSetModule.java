package com.lynx.jsbridge;

import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.service.ILynxLogService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes46.dex */
public class LynxSetModule extends LynxContextModule {
    @LynxMethod
    public boolean getEnableLayoutOnly() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "getEnableLayoutOnly", "()Z"}, new Object[0])) {
            return false;
        }
        boolean zIsLayoutOnlyEnabled = LynxEnv.inst().isLayoutOnlyEnabled();
        lynxBridgeHook.hookReturn(Boolean.valueOf(zIsLayoutOnlyEnabled));
        return zIsLayoutOnlyEnabled;
    }

    @LynxMethod
    public boolean getEnableVsyncAlignedFlush() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "getEnableVsyncAlignedFlush", "()Z"}, new Object[0])) {
            return false;
        }
        boolean vsyncAlignedFlushGlobalSwitch = LynxEnv.inst().getVsyncAlignedFlushGlobalSwitch();
        lynxBridgeHook.hookReturn(Boolean.valueOf(vsyncAlignedFlushGlobalSwitch));
        return vsyncAlignedFlushGlobalSwitch;
    }

    @LynxMethod
    public boolean getIsCreateViewAsync() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "getIsCreateViewAsync", "()Z"}, new Object[0])) {
            return false;
        }
        boolean createViewAsync = LynxEnv.inst().getCreateViewAsync();
        lynxBridgeHook.hookReturn(Boolean.valueOf(createViewAsync));
        return createViewAsync;
    }

    @LynxMethod
    public boolean getLogToSystemStatus() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "getLogToSystemStatus", "()Z"}, new Object[0])) {
            return false;
        }
        ILynxLogService iLynxLogService = (ILynxLogService) LynxServiceCenter.inst().getService(ILynxLogService.class);
        if (iLynxLogService != null) {
            boolean logToSystemStatus = iLynxLogService.getLogToSystemStatus();
            lynxBridgeHook.hookReturn(Boolean.valueOf(logToSystemStatus));
            return logToSystemStatus;
        }
        lynxBridgeHook.hookReturn(Boolean.FALSE);
        return false;
    }

    public LynxSetModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxMethod
    public void switchEnableLayoutOnly(Boolean bool) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "switchEnableLayoutOnly", "(Ljava/lang/Boolean;)V"}, bool)) {
            return;
        }
        LynxEnv.inst().enableLayoutOnly(bool.booleanValue());
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void switchEnableVsyncAlignedFlush(Boolean bool) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "switchEnableVsyncAlignedFlush", "(Ljava/lang/Boolean;)V"}, bool)) {
            return;
        }
        LynxEnv.inst().setVsyncAlignedFlushGlobalSwitch(bool.booleanValue());
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void switchIsCreateViewAsync(Boolean bool) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "switchIsCreateViewAsync", "(Ljava/lang/Boolean;)V"}, bool)) {
            return;
        }
        LynxEnv.inst().setCreateViewAsync(bool.booleanValue());
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void switchKeyBoardDetect(boolean z) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "switchKeyBoardDetect", "(Z)V"}, Boolean.valueOf(z))) {
            return;
        }
        if (z) {
            this.mLynxContext.getLynxView().getKeyboardEvent().start();
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void switchLogToSystem(boolean z) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxSetModule", "switchLogToSystem", "(Z)V"}, Boolean.valueOf(z))) {
            return;
        }
        ILynxLogService iLynxLogService = (ILynxLogService) LynxServiceCenter.inst().getService(ILynxLogService.class);
        if (iLynxLogService != null) {
            iLynxLogService.switchLogToSystem(z);
        }
        lynxBridgeHook.hookReturn(null);
    }
}
