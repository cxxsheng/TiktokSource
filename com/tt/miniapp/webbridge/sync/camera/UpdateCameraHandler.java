package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateCameraHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_UpdateCameraHandler", this.mArgs);
        try {
            final JSONObject jSONObject = new JSONObject(this.mArgs);
            final String strOptString = jSONObject.optString("cameraId");
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.camera.UpdateCameraHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NativeComponentService nativeComponentService = (NativeComponentService) UpdateCameraHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CAMERA)) {
                        nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), UpdateCameraHandler.this);
                        return;
                    }
                    Integer numMapToViewId = nativeComponentService.mapToViewId(strOptString);
                    if (numMapToViewId == null) {
                        UpdateCameraHandler.this.callbackFail("invalid camera id", 2, "F");
                    } else {
                        if (nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.from(jSONObject), UpdateCameraHandler.this).isSuccess()) {
                            return;
                        }
                        UpdateCameraHandler updateCameraHandler = UpdateCameraHandler.this;
                        updateCameraHandler.invokeHandler(updateCameraHandler.makeFailMsg("invalid camera id", 2, "F"));
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.upd7", "act1", "java/lang/Exception", ProfileManager.VERSION);
            return buildNativeException(e);
        }
    }
}
