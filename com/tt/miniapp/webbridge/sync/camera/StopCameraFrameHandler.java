package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import android.view.View;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.camera.Camera;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class StopCameraFrameHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        View componentView;
        String errMsg;
        try {
            String strOptString = new JSONObject(this.mArgs).optString("cameraId");
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CAMERA)) {
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(strOptString);
                if (componentViewV1.isSuccess()) {
                    componentView = componentViewV1.getData();
                } else {
                    if (componentViewV1.getErrMsg() == null) {
                        errMsg = "";
                    } else {
                        errMsg = componentViewV1.getErrMsg();
                    }
                    return makeFailMsg(errMsg);
                }
            } else {
                Integer numMapToViewId = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).mapToViewId(strOptString);
                if (numMapToViewId == null) {
                    return makeFailMsg("invalid camera id", 2, "F");
                }
                componentView = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getComponentView(numMapToViewId.intValue());
            }
            if (componentView instanceof Camera) {
                ((Camera) componentView).stopCameraFrame(this);
                return CharacterUtils.empty();
            }
            return makeFailMsg("invalid camera id", 2, "F");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.sto26", "act1", "java/lang/Exception", ProfileManager.VERSION);
            return buildNativeException(e);
        }
    }
}
