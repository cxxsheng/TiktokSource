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
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateCanvasHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_updateCanvasHandler", this.mArgs);
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.canvas.UpdateCanvasHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        NativeComponentService nativeComponentService = (NativeComponentService) UpdateCanvasHandler.this.getAppContext().getService(NativeComponentService.class);
                        String strOptString = jSONObject.optString("canvasViewId");
                        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CANVAS)) {
                            nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), UpdateCanvasHandler.this);
                            return;
                        }
                        Integer numMapToViewId = ((NativeComponentService) UpdateCanvasHandler.this.getAppContext().getService(NativeComponentService.class)).mapToViewId(strOptString);
                        if (numMapToViewId == null) {
                            UpdateCanvasHandler.this.callbackFail("Canvas ID invalid", 3, "F");
                            return;
                        }
                        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponent = nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.from(new JSONObject(UpdateCanvasHandler.this.mArgs)), UpdateCanvasHandler.this);
                        if (!extendOperateResultUpdateComponent.isSuccess()) {
                            UpdateCanvasHandler updateCanvasHandler = UpdateCanvasHandler.this;
                            updateCanvasHandler.invokeHandler(CallbackDataHelper.buildCommonErrorResult(updateCanvasHandler.getApiName(), extendOperateResultUpdateComponent).toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.can1.UpdateCanvasHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        UpdateCanvasHandler updateCanvasHandler2 = UpdateCanvasHandler.this;
                        updateCanvasHandler2.invokeHandler(updateCanvasHandler2.buildNativeException(e));
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.can1.upd17", "act1", "org/json/JSONException", ProfileManager.VERSION);
            return buildNativeException(e);
        }
    }
}
