package com.bytedance.sdk.bridge.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeResult {
    public static final Companion Companion = new Companion();
    public int code = CODE.ERROR.getValue();
    public JSONObject data;
    public boolean isRaw;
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

    public final int getCode() {
        return this.code;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean isRaw() {
        return this.isRaw;
    }

    public static final class Companion {
        public final BridgeResult createErrorResult() {
            return createErrorResult("", null);
        }

        public final BridgeResult createMethodNotFoundResult() {
            return createMethodNotFoundResult("", null);
        }

        public final BridgeResult createNoPrivilegeResult() {
            return createNoPrivilegeResult("", null);
        }

        public final BridgeResult createParamsErrorResult() {
            return createParamsErrorResult("", null);
        }

        public final BridgeResult createSuccessResult() {
            return createSuccessResult(null);
        }

        public final BridgeResult createSuccessResult(JSONObject jSONObject) {
            return createSuccessResult(jSONObject, "");
        }

        public final BridgeResult createErrorResult(String str) {
            return createErrorResult(str, null);
        }

        public final BridgeResult createMethodNotFoundResult(String str) {
            return createMethodNotFoundResult(str, null);
        }

        public final BridgeResult createNoPrivilegeResult(String str) {
            return createNoPrivilegeResult(str, null);
        }

        public final BridgeResult createParamsErrorResult(String str) {
            return createParamsErrorResult(str, null);
        }

        public final BridgeResult createSuccessResult(JSONObject jSONObject, String str) {
            return createSuccessResult(jSONObject, str, false);
        }

        public final BridgeResult createErrorResult(String str, JSONObject jSONObject) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createErrorResult ");
            sb.append(String.valueOf(jSONObject));
            sb.append(" ");
            sb.append(str);
            logger.d("BridgeResult", StringBuilderCache.release(sb));
            BridgeResult bridgeResult = new BridgeResult();
            bridgeResult.setCode(CODE.ERROR.getValue());
            if (!TextUtils.isEmpty(str)) {
                bridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                bridgeResult.setData(jSONObject);
            }
            return bridgeResult;
        }

        public final BridgeResult createMethodNotFoundResult(String str, JSONObject jSONObject) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createMethodNotFoundResult ");
            sb.append(String.valueOf(jSONObject));
            sb.append(" ");
            sb.append(str);
            logger.d("BridgeResult", StringBuilderCache.release(sb));
            BridgeResult bridgeResult = new BridgeResult();
            bridgeResult.setCode(CODE.NOT_FOUND.getValue());
            if (TextUtils.isEmpty(str)) {
                bridgeResult.setMessage("the bridge is not found, are u register?");
            } else {
                bridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                bridgeResult.setData(jSONObject);
            }
            return bridgeResult;
        }

        public final BridgeResult createNoPrivilegeResult(String str, JSONObject jSONObject) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNoPrivilegeResult ");
            sb.append(String.valueOf(jSONObject));
            sb.append(" ");
            sb.append(str);
            logger.d("BridgeResult", StringBuilderCache.release(sb));
            BridgeResult bridgeResult = new BridgeResult();
            bridgeResult.setCode(CODE.NO_PRIVILEGE.getValue());
            if (TextUtils.isEmpty(str)) {
                bridgeResult.setMessage("the bridge is no privilege, please check again.");
            } else {
                bridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                bridgeResult.setData(jSONObject);
            }
            return bridgeResult;
        }

        public final BridgeResult createParamsErrorResult(String str, JSONObject jSONObject) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createParamsErrorResult ");
            sb.append(String.valueOf(jSONObject));
            sb.append(" ");
            sb.append(str);
            logger.d("BridgeResult", StringBuilderCache.release(sb));
            BridgeResult bridgeResult = new BridgeResult();
            bridgeResult.setCode(CODE.PARAMS_ERROR.getValue());
            if (TextUtils.isEmpty(str)) {
                bridgeResult.setMessage("the bridge's params is error, please check again.");
            } else {
                bridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                bridgeResult.setData(jSONObject);
            }
            return bridgeResult;
        }

        public final BridgeResult createSuccessResult(JSONObject jSONObject, String str, boolean z) {
            Logger logger = Logger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createSuccessResult ");
            sb.append(String.valueOf(jSONObject));
            sb.append(" ");
            sb.append(str);
            logger.d("BridgeResult", StringBuilderCache.release(sb));
            BridgeResult bridgeResult = new BridgeResult();
            bridgeResult.setCode(CODE.SUCCESS.getValue());
            if (!TextUtils.isEmpty(str)) {
                bridgeResult.setMessage(str);
            }
            if (jSONObject != null) {
                bridgeResult.setData(jSONObject);
            }
            bridgeResult.setRaw(z);
            return bridgeResult;
        }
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

    public final void setRaw(boolean z) {
        this.isRaw = z;
    }
}
