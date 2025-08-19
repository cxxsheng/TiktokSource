package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.webbridge.sync.map.MapConstants;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class GetCenterLocationHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        View componentView;
        if (this.mRender == null) {
            return buildInternalError("render is null");
        }
        try {
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            JSONObject jSONObject = new JSONObject(this.mArgs);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(jSONObject.optString("mapId"));
                if (componentViewV1.isSuccess()) {
                    componentView = componentViewV1.getData();
                } else {
                    return buildInternalError(componentViewV1.getErrMsg());
                }
            } else {
                Integer numMapToViewId = nativeComponentService.mapToViewId(jSONObject.optString("mapId"));
                if (numMapToViewId == null) {
                    return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.MAPID);
                }
                componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
            }
            if (!(componentView instanceof Map)) {
                return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.MAPID);
            }
            BdpLatLng centerLocation = ((Map) componentView).getMapContext().getCenterLocation();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("latitude", centerLocation.latitude);
            jSONObject2.put("longitude", centerLocation.longitude);
            return makeOkMsg(jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.map.get12", "act1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("tma_GetCenterLocationHandler", th);
            return buildNativeException(th);
        }
    }
}
