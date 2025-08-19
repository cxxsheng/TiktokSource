package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.webbridge.sync.map.MapConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateMapContextHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_UpdateMapHandler", this.mArgs);
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.map.UpdateMapContextHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject(UpdateMapContextHandler.this.mArgs);
                    String strOptString = jSONObject.optString("mapId");
                    NativeComponentService nativeComponentService = (NativeComponentService) UpdateMapContextHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (TextUtils.isEmpty(strOptString)) {
                        UpdateMapContextHandler updateMapContextHandler = UpdateMapContextHandler.this;
                        updateMapContextHandler.invokeHandler(MapMsgBuilder.buildInvalidError(updateMapContextHandler.getApiName(), MapConstants.MapParam.MAPID));
                        return;
                    }
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
                        nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), UpdateMapContextHandler.this);
                        return;
                    }
                    Integer numMapToViewId = nativeComponentService.mapToViewId(strOptString);
                    if (numMapToViewId != null && numMapToViewId.intValue() != -1) {
                        UpdateMapContextHandler updateMapContextHandler2 = UpdateMapContextHandler.this;
                        if (updateMapContextHandler2.mRender == null) {
                            updateMapContextHandler2.invokeHandler(updateMapContextHandler2.buildInternalError("render is null"));
                            return;
                        } else if (!nativeComponentService.hasComponent(numMapToViewId.intValue())) {
                            UpdateMapContextHandler updateMapContextHandler3 = UpdateMapContextHandler.this;
                            updateMapContextHandler3.invokeHandler(MapMsgBuilder.buildInvalidError(updateMapContextHandler3.getApiName(), MapConstants.MapParam.MAPID));
                            return;
                        } else {
                            nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.from(jSONObject), UpdateMapContextHandler.this);
                            return;
                        }
                    }
                    UpdateMapContextHandler updateMapContextHandler4 = UpdateMapContextHandler.this;
                    updateMapContextHandler4.invokeHandler(MapMsgBuilder.buildInvalidError(updateMapContextHandler4.getApiName(), MapConstants.MapParam.MAPID));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.UpdateMapContextHandler$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    UpdateMapContextHandler updateMapContextHandler5 = UpdateMapContextHandler.this;
                    updateMapContextHandler5.invokeHandler(updateMapContextHandler5.buildNativeException(e));
                }
            }
        });
        return CharacterUtils.empty();
    }
}
