package com.bytedance.ott.sourceui.api.bean;

import android.text.TextUtils;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CastBridgeResult {
    public static final Companion Companion = new Companion();
    public static int debugType = -1;
    public int code = CODE.ERROR.getValue();
    public JSONObject data;
    public String message;

    public enum CODE {
        SUCCESS(1),
        ERROR(0),
        NOT_FOUND(-2),
        NO_PRIVILEGE(-1),
        PARAMS_ERROR(-3);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        CODE(int i) {
            this.value = i;
        }
    }

    public static final class Companion {
        public final int getDebugType() {
            return CastBridgeResult.debugType;
        }

        public final CastBridgeResult createErrorResult() {
            return createErrorResult("", null);
        }

        public final CastBridgeResult createMethodNotFoundResult() {
            return createMethodNotFoundResult("", null);
        }

        public final CastBridgeResult createNoPrivilegeResult() {
            return createNoPrivilegeResult("", null);
        }

        public final CastBridgeResult createParamsErrorResult() {
            return createParamsErrorResult("", null);
        }

        public final CastBridgeResult createSuccessResult() {
            return createSuccessResult(null, "");
        }

        public final void setDebugType(int i) {
            CastBridgeResult.debugType = i;
        }

        public final CastBridgeResult createErrorResult(String str) {
            return createErrorResult(str, null);
        }

        public final CastBridgeResult createMethodNotFoundResult(String str) {
            return createMethodNotFoundResult(str, null);
        }

        public final CastBridgeResult createNoPrivilegeResult(String str) {
            return createNoPrivilegeResult(str, null);
        }

        public final CastBridgeResult createParamsErrorResult(String str) {
            return createParamsErrorResult(str, null);
        }

        public final CastBridgeResult createSuccessResult(JSONObject jSONObject) {
            return createSuccessResult(jSONObject, "");
        }

        public final CastBridgeResult createErrorResult(String str, JSONObject jSONObject) {
            CastBridgeResult castBridgeResult = new CastBridgeResult();
            castBridgeResult.setCode(CODE.ERROR.getValue());
            if (!TextUtils.isEmpty(str)) {
                castBridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                castBridgeResult.setData(jSONObject);
            }
            return castBridgeResult;
        }

        public final CastBridgeResult createMethodNotFoundResult(String str, JSONObject jSONObject) {
            CastBridgeResult castBridgeResult = new CastBridgeResult();
            castBridgeResult.setCode(CODE.NOT_FOUND.getValue());
            if (TextUtils.isEmpty(str)) {
                castBridgeResult.setMessage("the bridge is not found, are u register?");
            } else {
                castBridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                castBridgeResult.setData(jSONObject);
            }
            return castBridgeResult;
        }

        public final CastBridgeResult createNoPrivilegeResult(String str, JSONObject jSONObject) {
            CastBridgeResult castBridgeResult = new CastBridgeResult();
            castBridgeResult.setCode(CODE.NO_PRIVILEGE.getValue());
            if (TextUtils.isEmpty(str)) {
                castBridgeResult.setMessage("the bridge is no privilege, please check again.");
            } else {
                castBridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                castBridgeResult.setData(jSONObject);
            }
            return castBridgeResult;
        }

        public final CastBridgeResult createParamsErrorResult(String str, JSONObject jSONObject) {
            CastBridgeResult castBridgeResult = new CastBridgeResult();
            castBridgeResult.setCode(CODE.PARAMS_ERROR.getValue());
            if (TextUtils.isEmpty(str)) {
                castBridgeResult.setMessage("the bridge's params is error, please check again.");
            } else {
                castBridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                castBridgeResult.setData(jSONObject);
            }
            return castBridgeResult;
        }

        public final CastBridgeResult createSuccessResult(JSONObject jSONObject, String str) throws JSONException {
            CastBridgeResult castBridgeResult = new CastBridgeResult();
            castBridgeResult.setCode(CODE.SUCCESS.getValue());
            if (!TextUtils.isEmpty(str)) {
                castBridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
                if (config != null && config.getDebugMode() && getDebugType() >= 0) {
                    jSONObject.put("type", getDebugType());
                }
                castBridgeResult.setData(jSONObject);
            }
            return castBridgeResult;
        }
    }

    public final int getCode() {
        return this.code;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", this.code);
        String str = this.message;
        if (str != null) {
            jSONObject.put("status", str);
        }
        JSONObject jSONObject2 = this.data;
        if (jSONObject2 != null) {
            jSONObject.put("data", jSONObject2);
        }
        return jSONObject;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public final void setMessage(String str) {
        this.message = str;
    }
}
