package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveTextAreaHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("RemoveTextAreaHandler", this.mArgs);
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.RemoveTextAreaHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponentNew;
                    NativeComponentService nativeComponentService = (NativeComponentService) RemoveTextAreaHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.TEXTAREA)) {
                        extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentV1(jSONObject.optString("textAreaId"));
                    } else {
                        extendOperateResultDestroyComponentNew = nativeComponentService.destroyComponentNew(jSONObject.optString("textAreaId"), null);
                    }
                    if (extendOperateResultDestroyComponentNew.isSuccess()) {
                        RemoveTextAreaHandler.this.callbackOk();
                    } else {
                        RemoveTextAreaHandler removeTextAreaHandler = RemoveTextAreaHandler.this;
                        removeTextAreaHandler.invokeHandler(removeTextAreaHandler.buildInternalError(extendOperateResultDestroyComponentNew.getErrMsg()));
                    }
                    InputMethodUtil.hideSoftKeyboard(RemoveTextAreaHandler.this.getAppContext().getCurrentActivity());
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.rem23", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return buildNativeException(e);
        }
    }
}
