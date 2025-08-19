package com.tt.miniapp.webbridge.sync.input;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateInputHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_UpdateInputHandler", this.mArgs);
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            final NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.input.UpdateInputHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.INPUT)) {
                        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponentV1 = nativeComponentService.updateComponentV1(jSONObject.optString("inputId"), ParamsProvider.from(jSONObject));
                        if (extendOperateResultUpdateComponentV1.isSuccess()) {
                            UpdateInputHandler updateInputHandler = UpdateInputHandler.this;
                            updateInputHandler.invokeHandler(updateInputHandler.makeOkMsg());
                            return;
                        } else {
                            UpdateInputHandler updateInputHandler2 = UpdateInputHandler.this;
                            updateInputHandler2.invokeHandler(updateInputHandler2.buildInternalError(extendOperateResultUpdateComponentV1.getErrMsg()));
                            return;
                        }
                    }
                    ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponentNew = nativeComponentService.updateComponentNew(jSONObject.optString("inputId"), ParamsProvider.from(jSONObject), null);
                    if (extendOperateResultUpdateComponentNew.isSuccess()) {
                        UpdateInputHandler updateInputHandler3 = UpdateInputHandler.this;
                        updateInputHandler3.invokeHandler(updateInputHandler3.makeOkMsg());
                    } else {
                        UpdateInputHandler updateInputHandler4 = UpdateInputHandler.this;
                        updateInputHandler4.invokeHandler(updateInputHandler4.buildInternalError(extendOperateResultUpdateComponentNew.getErrMsg()));
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.inp.upd5", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }
}
