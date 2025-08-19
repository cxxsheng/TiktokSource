package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RequestCompleteSpringFestivalTaskObj {
    public final String activitytasktoken;
    public final String appid;
    public final String launchFrom;
    public final String location;
    public final String publishId;
    public final String scene;

    public final String paramErrMsg() {
        if (this.publishId.length() == 0) {
            return "publishId is empty!";
        }
        return null;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity_task_token", this.activitytasktoken);
        jSONObject.put("publish_id", this.publishId);
        jSONObject.put("location", this.location);
        jSONObject.put("launch_from", this.launchFrom);
        jSONObject.put(Scene.SCENE_SERVICE, this.scene);
        jSONObject.put(Constants.APP_ID, this.appid);
        return jSONObject;
    }

    public RequestCompleteSpringFestivalTaskObj(String activitytasktoken, String publishId, String location, String launchFrom, String scene, String appid) {
        Intrinsics.checkNotNullParameter(activitytasktoken, "activitytasktoken");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appid, "appid");
        this.activitytasktoken = activitytasktoken;
        this.publishId = publishId;
        this.location = location;
        this.launchFrom = launchFrom;
        this.scene = scene;
        this.appid = appid;
    }
}
