package com.tt.miniapp.webbridge.sync.canvas;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveCanvasHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_removeCanvasHandler", this.mArgs);
        try {
            final String strOptString = new JSONObject(this.mArgs).optString("canvasViewId");
            final NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.canvas.RemoveCanvasHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CANVAS)) {
                            nativeComponentService.destroyComponentASync(strOptString, RemoveCanvasHandler.this);
                            return;
                        }
                        Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(strOptString);
                        if (numRemoveEmbedIdToViewIdMap == null) {
                            RemoveCanvasHandler.this.callbackFail("Canvas ID invalid", 3, "F");
                            return;
                        }
                        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponent = nativeComponentService.destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), RemoveCanvasHandler.this);
                        if (!extendOperateResultDestroyComponent.isSuccess()) {
                            RemoveCanvasHandler removeCanvasHandler = RemoveCanvasHandler.this;
                            removeCanvasHandler.invokeHandler(CallbackDataHelper.buildCommonErrorResult(removeCanvasHandler.getApiName(), extendOperateResultDestroyComponent).toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.can1.RemoveCanvasHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        RemoveCanvasHandler removeCanvasHandler2 = RemoveCanvasHandler.this;
                        removeCanvasHandler2.invokeHandler(removeCanvasHandler2.buildNativeException(e));
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.can1.rem20", "act1", "org/json/JSONException", ProfileManager.VERSION);
            return buildNativeException(e);
        }
    }
}
