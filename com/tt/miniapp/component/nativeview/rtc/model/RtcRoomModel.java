package com.tt.miniapp.component.nativeview.rtc.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class RtcRoomModel implements Serializable {
    public String devicePosition;
    public String mode;
    public String rtcId;
    public ComponentPositionEntity style;
    public String userId;

    public static RtcRoomModel from(ParamsProvider paramsProvider) {
        RtcRoomModel rtcRoomModel = new RtcRoomModel();
        rtcRoomModel.rtcId = paramsProvider.optString("rtcId", "");
        rtcRoomModel.userId = paramsProvider.optString("userId", "");
        rtcRoomModel.mode = paramsProvider.optString("mode", "camera");
        rtcRoomModel.devicePosition = paramsProvider.optString("devicePosition", "front");
        try {
            JSONObject jSONObject = (JSONObject) paramsProvider.opt("style");
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("top");
                int iOptInt2 = jSONObject.optInt("left");
                ComponentPositionEntity componentPositionEntity = new ComponentPositionEntity();
                componentPositionEntity.top = iOptInt;
                componentPositionEntity.left = iOptInt2;
                rtcRoomModel.style = componentPositionEntity;
                return rtcRoomModel;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.mo.rtc17", "f", "java/lang/Exception", ProfileManager.VERSION);
        }
        return rtcRoomModel;
    }
}
