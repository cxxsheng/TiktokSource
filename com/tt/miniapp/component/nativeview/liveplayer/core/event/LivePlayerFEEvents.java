package com.tt.miniapp.component.nativeview.liveplayer.core.event;

import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.Event;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface LivePlayerFEEvents {

    public static final class OnLivePayerStateChanged extends Event {
        public final int code;

        public final int getCode() {
            return this.code;
        }

        public OnLivePayerStateChanged(int i) {
            super("onLivePlayerStateChange");
            this.code = i;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("code", this.code);
            return jsonObject;
        }
    }

    public static final class OnLivePlayerError extends Event {
        public final Integer errCode;
        public final String errMsg;
        public final int errorCode;
        public final String errorType;

        public final Integer getErrCode() {
            return this.errCode;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorType() {
            return this.errorType;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("errCode", this.errCode);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            jsonObject.put("errorCode", this.errorCode);
            jsonObject.put("errorType", this.errorType);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLivePlayerError(Integer num, int i, String errorType, String str) {
            super("onLivePlayerError");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.errCode = num;
            this.errorCode = i;
            this.errorType = errorType;
            this.errMsg = str;
        }
    }

    public static final class OnLivePlayerFullScreenDivChange extends Event {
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

    public static final class OnLivePlayerFullscreenChange extends Event {
        public final boolean isFullscreen;
        public final int orientation;

        public final int getOrientation() {
            return this.orientation;
        }

        public final boolean isFullscreen() {
            return this.isFullscreen;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            String str;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("fullScreen", this.isFullscreen);
            int i = this.orientation;
            if (i != 0 && i != 8) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            jsonObject.put("direction", str);
            return jsonObject;
        }

        public OnLivePlayerFullscreenChange(boolean z, int i) {
            super("onLivePlayerFullscreenChange");
            this.isFullscreen = z;
            this.orientation = i;
        }
    }

    public static final class OnLivePlayerCompleted extends Event {
        public OnLivePlayerCompleted() {
            super("onLivePlayerCompleted");
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            JSONObject jSONObjectPut = jsonObject.put("timestamp", System.currentTimeMillis());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "super.toJson(jsonObject)…stem.currentTimeMillis())");
            return jSONObjectPut;
        }
    }

    public static final class OnLivePlayerDestroy extends Event {
        public OnLivePlayerDestroy() {
            super("onLivePlayerDestroy");
        }
    }

    public static final class OnLivePlayerExitFullscreen extends Event {
        public OnLivePlayerExitFullscreen() {
            super("onLivePlayerExitFullScreen");
        }
    }

    public static final class OnLivePlayerFirstFrame extends Event {
        public OnLivePlayerFirstFrame() {
            super("onLivePlayerFirstFrame");
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            JSONObject jSONObjectPut = jsonObject.put("timestamp", System.currentTimeMillis());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "super.toJson(jsonObject)…stem.currentTimeMillis())");
            return jSONObjectPut;
        }
    }

    public static final class OnLivePlayerPause extends Event {
        public OnLivePlayerPause() {
            super("onLivePlayerPause");
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            JSONObject jSONObjectPut = jsonObject.put("timestamp", System.currentTimeMillis());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "super.toJson(jsonObject)…stem.currentTimeMillis())");
            return jSONObjectPut;
        }
    }
}
