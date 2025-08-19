package com.tt.miniapp.component.webcomponent.webVideo;

import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.Event;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class WebVideoEvents extends Event {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public static abstract class OnCastingStateChange extends WebVideoEvents {
        public final String castingDeviceName;
        public final long currentTime;
        public final String state;

        public final String getCastingDeviceName() {
            return this.castingDeviceName;
        }

        public final long getCurrentTime() {
            return this.currentTime;
        }

        public final String getState() {
            return this.state;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("state", this.state);
            jsonObject.put("currentTime", this.currentTime);
            jsonObject.put("castingDeviceName", this.castingDeviceName);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCastingStateChange(String eventName, String state, long j, String castingDeviceName) {
            super(eventName);
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(castingDeviceName, "castingDeviceName");
            this.state = state;
            this.currentTime = j;
            this.castingDeviceName = castingDeviceName;
        }
    }

    public static final class OnInvokeWebLivePlayerEvent extends WebVideoEvents {
        public final JSONObject data;

        public final JSONObject getData() {
            return this.data;
        }

        public OnInvokeWebLivePlayerEvent(JSONObject jSONObject) {
            super("invokeWebLivePlayerEvent");
            this.data = jSONObject;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("type", "statechange");
            JSONObject jSONObject = this.data;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jsonObject.put("data", jSONObject);
            return jsonObject;
        }
    }

    public static final class OnInvokeWebVideoEvent extends WebVideoEvents {
        public final JSONObject data;
        public final String type;

        public final JSONObject getData() {
            return this.data;
        }

        public final String getType() {
            return this.type;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("type", this.type);
            JSONObject jSONObject = this.data;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jsonObject.put("data", jSONObject);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnInvokeWebVideoEvent(String type, JSONObject jSONObject) {
            super("invokeWebVideoEvent");
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.data = jSONObject;
        }
    }

    public static final class OnLivePlayerError extends Event {
        public final String errMsg;

        public final String getErrMsg() {
            return this.errMsg;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLivePlayerError(String errMsg) {
            super("onLivePlayerError");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            return jsonObject;
        }
    }

    public static final class OnLivePlayerFullScreenDivChange extends WebVideoEvents {
        public final Integer direction;
        public final boolean fullScreen;

        public final Integer getDirection() {
            return this.direction;
        }

        public final boolean getFullScreen() {
            return this.fullScreen;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("fullScreen", this.fullScreen);
            Integer num = this.direction;
            if (num != null) {
                jsonObject.put("direction", num.intValue());
            }
            return jsonObject;
        }

        public OnLivePlayerFullScreenDivChange(boolean z, Integer num) {
            super("operateLivePlayerFullscreenDivChange");
            this.fullScreen = z;
            this.direction = num;
        }
    }

    public static final class OnVideoError extends Event {
        public final String errMsg;

        public final String getErrMsg() {
            return this.errMsg;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoError(String errMsg) {
            super("onVideoError");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            return jsonObject;
        }
    }

    public static final class OnVideoFullScreenDivChange extends WebVideoEvents {
        public final boolean fullScreen;

        public final boolean getFullScreen() {
            return this.fullScreen;
        }

        public OnVideoFullScreenDivChange(boolean z) {
            super("operateVideoFullscreenDivChange");
            this.fullScreen = z;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.putOpt("fullScreen", Boolean.valueOf(this.fullScreen));
            return jsonObject;
        }
    }

    public static final class OnCloseLivePlayerCastingDeviceList extends OnCloseCastingDeviceList {
        public OnCloseLivePlayerCastingDeviceList() {
            super("onCloseLivePlayerCastingDeviceList");
        }
    }

    public static final class OnCloseVideoCastingDeviceList extends OnCloseCastingDeviceList {
        public OnCloseVideoCastingDeviceList() {
            super("onCloseVideoCastingDeviceList");
        }
    }

    public static abstract class OnCloseCastingDeviceList extends WebVideoEvents {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCloseCastingDeviceList(String eventName) {
            super(eventName);
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebVideoEvents(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public static final class OnLivePlayerCastingStateChange extends OnCastingStateChange {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLivePlayerCastingStateChange(String state, long j, String castingDeviceName) {
            super("onLivePlayerCastingStateChange", state, j, castingDeviceName);
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(castingDeviceName, "castingDeviceName");
        }
    }

    public static final class OnVideoCastingStateChange extends OnCastingStateChange {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnVideoCastingStateChange(String state, long j, String castingDeviceName) {
            super("onVideoCastingStateChange", state, j, castingDeviceName);
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(castingDeviceName, "castingDeviceName");
        }
    }
}
