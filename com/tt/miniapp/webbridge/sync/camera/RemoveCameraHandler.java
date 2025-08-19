package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveCameraHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_RemoveCameraHandler", this.mArgs);
        try {
            if (this.mRender == null) {
                return buildNativeException("render is null");
            }
            final String strOptString = new JSONObject(this.mArgs).optString("cameraId");
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.camera.RemoveCameraHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NativeComponentService nativeComponentService = (NativeComponentService) RemoveCameraHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CAMERA)) {
                        nativeComponentService.destroyComponentASync(strOptString, RemoveCameraHandler.this);
                        return;
                    }
                    Integer numRemoveEmbedIdToViewIdMap = nativeComponentService.removeEmbedIdToViewIdMap(strOptString);
                    if (numRemoveEmbedIdToViewIdMap == null) {
                        RemoveCameraHandler.this.callbackFail("invalid camera id", 2, "F");
                    } else {
                        nativeComponentService.destroyComponent(numRemoveEmbedIdToViewIdMap.intValue(), RemoveCameraHandler.this);
                    }
                }
            });
            return CharacterUtils.empty();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.rem9", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_RemoveCameraHandler", e);
            return buildNativeException(e);
        }
    }
}
