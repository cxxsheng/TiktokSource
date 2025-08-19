package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.webbridge.sync.map.MapConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class IncludePointsHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        View componentView;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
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
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("points");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("padding");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() < 4) {
                return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.PADDING);
            }
            if (jSONArrayOptJSONArray2 == null) {
                iOptInt = 0;
                iOptInt2 = 0;
                iOptInt3 = 0;
                iOptInt4 = 0;
            } else {
                iOptInt2 = jSONArrayOptJSONArray2.optInt(0, 0);
                iOptInt3 = jSONArrayOptJSONArray2.optInt(1, 0);
                iOptInt4 = jSONArrayOptJSONArray2.optInt(2, 0);
                iOptInt = jSONArrayOptJSONArray2.optInt(3, 0);
            }
            ((Map) componentView).includePoints(jSONArrayOptJSONArray, iOptInt, iOptInt3, iOptInt2, iOptInt4);
            return makeOkMsg();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.map.inc16", "act1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("tma_IncludePointsHandler", th);
            return buildNativeException(th);
        }
    }
}
