package com.tt.miniapp.webbridge.sync;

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
public class UpdateTextAreaHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("UpdateTextAreaHandler", this.mArgs);
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.UpdateTextAreaHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponentNew;
                    NativeComponentService nativeComponentService = (NativeComponentService) UpdateTextAreaHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.TEXTAREA)) {
                        extendOperateResultUpdateComponentNew = nativeComponentService.updateComponentV1(jSONObject.optString("textAreaId"), ParamsProvider.from(jSONObject));
                    } else {
                        extendOperateResultUpdateComponentNew = nativeComponentService.updateComponentNew(jSONObject.optString("textAreaId"), ParamsProvider.from(jSONObject), null);
                    }
                    if (extendOperateResultUpdateComponentNew.isSuccess()) {
                        UpdateTextAreaHandler.this.callbackOk();
                    } else {
                        UpdateTextAreaHandler.this.callbackFailInternalError(extendOperateResultUpdateComponentNew.getErrMsg());
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.upd35", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }
}
