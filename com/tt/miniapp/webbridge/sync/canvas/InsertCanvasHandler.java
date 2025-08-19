package com.tt.miniapp.webbridge.sync.canvas;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertCanvasHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_insertCanvasHandler", this.mArgs);
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.canvas.InsertCanvasHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject(InsertCanvasHandler.this.mArgs);
                    NativeComponentService nativeComponentService = (NativeComponentService) InsertCanvasHandler.this.getAppContext().getService(NativeComponentService.class);
                    NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.CANVAS;
                    nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
                    if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                        nativeComponentService.createComponentAsync(jSONObject.optString("canvasViewId"), InsertCanvasHandler.this.mRender.getWebViewId(), nativeComponent, ParamsProvider.from(jSONObject), InsertCanvasHandler.this);
                        return;
                    }
                    ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(InsertCanvasHandler.this.mRender.getWebViewId(), "canvas", ParamsProvider.from(jSONObject), InsertCanvasHandler.this);
                    BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
                    if (extendDataFetchResultCreateComponent.isSuccess() && data != null) {
                        nativeComponentService.addEmbedIdToViewIdMap(jSONObject.optString("canvasViewId", String.valueOf(data.getComponentId())), data.getComponentId());
                    } else {
                        InsertCanvasHandler insertCanvasHandler = InsertCanvasHandler.this;
                        insertCanvasHandler.invokeHandler(CallbackDataHelper.buildCommonErrorResult(insertCanvasHandler.getApiName(), extendDataFetchResultCreateComponent).toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.can1.InsertCanvasHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InsertCanvasHandler insertCanvasHandler2 = InsertCanvasHandler.this;
                    insertCanvasHandler2.invokeHandler(insertCanvasHandler2.buildNativeException(e));
                }
            }
        });
        return CharacterUtils.empty();
    }
}
