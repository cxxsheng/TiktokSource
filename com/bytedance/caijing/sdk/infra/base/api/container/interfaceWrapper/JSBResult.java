package com.bytedance.caijing.sdk.infra.base.api.container.interfaceWrapper;

import android.text.TextUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JSBResult {
    public static final Companion Companion = new Companion();
    public int code = CODE.ERROR.getValue();
    public JSONObject data;
    public boolean isRaw;
    public String message;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CODE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CODE[] $VALUES;
        public final int value;
        public static final CODE SUCCESS = new CODE("SUCCESS", 0, 1);
        public static final CODE ERROR = new CODE("ERROR", 1, 0);
        public static final CODE NOT_FOUND = new CODE("NOT_FOUND", 2, -2);
        public static final CODE NO_PRIVILEGE = new CODE("NO_PRIVILEGE", 3, -1);
        public static final CODE PARAMS_ERROR = new CODE("PARAMS_ERROR", 4, -3);

        public static final /* synthetic */ CODE[] $values() {
            return new CODE[]{SUCCESS, ERROR, NOT_FOUND, NO_PRIVILEGE, PARAMS_ERROR};
        }

        public static EnumEntries<CODE> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CODE[] values() {
            return (CODE[]) $VALUES.clone();
        }

        static {
            CODE[] codeArr$values = $values();
            $VALUES = codeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr$values);
        }

        public static CODE valueOf(String str) {
            return (CODE) Enum.valueOf(CODE.class, str);
        }

        public CODE(String str, int i, int i2) {
            this.value = i2;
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
        public final JSBResult createErrorResult() {
            return createErrorResult("", null);
        }

        public final JSBResult createMethodNotFoundResult() {
            return createMethodNotFoundResult("", null);
        }

        public final JSBResult createNoPrivilegeResult() {
            return createNoPrivilegeResult("", null);
        }

        public final JSBResult createParamsErrorResult() {
            return createParamsErrorResult("", null);
        }

        public final JSBResult createSuccessResult() {
            return createSuccessResult(null);
        }

        public final JSBResult createSuccessResult(JSONObject jSONObject) {
            return createSuccessResult(jSONObject, "");
        }

        public final JSBResult createErrorResult(String str) {
            return createErrorResult(str, null);
        }

        public final JSBResult createMethodNotFoundResult(String str) {
            return createMethodNotFoundResult(str, null);
        }

        public final JSBResult createNoPrivilegeResult(String str) {
            return createNoPrivilegeResult(str, null);
        }

        public final JSBResult createParamsErrorResult(String str) {
            return createParamsErrorResult(str, null);
        }

        public final JSBResult createSuccessResult(JSONObject jSONObject, String str) {
            return createSuccessResult(jSONObject, str, false);
        }

        public final JSBResult createErrorResult(String str, JSONObject jSONObject) {
            JSBResult jSBResult = new JSBResult();
            jSBResult.setCode(CODE.ERROR.getValue());
            if (!TextUtils.isEmpty(str)) {
                jSBResult.setMessage(str);
            }
            if (jSONObject != null) {
                jSBResult.setData(jSONObject);
            }
            return jSBResult;
        }

        public final JSBResult createMethodNotFoundResult(String str, JSONObject jSONObject) {
            JSBResult jSBResult = new JSBResult();
            jSBResult.setCode(CODE.NOT_FOUND.getValue());
            if (TextUtils.isEmpty(str)) {
                jSBResult.setMessage("the bridge is not found, are u register?");
            } else {
                jSBResult.setMessage(str);
            }
            if (jSONObject != null) {
                jSBResult.setData(jSONObject);
            }
            return jSBResult;
        }

        public final JSBResult createNoPrivilegeResult(String str, JSONObject jSONObject) {
            JSBResult jSBResult = new JSBResult();
            jSBResult.setCode(CODE.NO_PRIVILEGE.getValue());
            if (TextUtils.isEmpty(str)) {
                jSBResult.setMessage("the bridge is no privilege, please check again.");
            } else {
                jSBResult.setMessage(str);
            }
            if (jSONObject != null) {
                jSBResult.setData(jSONObject);
            }
            return jSBResult;
        }

        public final JSBResult createParamsErrorResult(String str, JSONObject jSONObject) {
            JSBResult jSBResult = new JSBResult();
            jSBResult.setCode(CODE.PARAMS_ERROR.getValue());
            if (TextUtils.isEmpty(str)) {
                jSBResult.setMessage("the bridge's params is error, please check again.");
            } else {
                jSBResult.setMessage(str);
            }
            if (jSONObject != null) {
                jSBResult.setData(jSONObject);
            }
            return jSBResult;
        }

        public final JSBResult createSuccessResult(JSONObject jSONObject, String str, boolean z) {
            JSBResult jSBResult = new JSBResult();
            jSBResult.setCode(CODE.SUCCESS.getValue());
            if (!TextUtils.isEmpty(str)) {
                jSBResult.setMessage(str);
            }
            if (jSONObject != null) {
                jSBResult.setData(jSONObject);
            }
            jSBResult.setRaw(z);
            return jSBResult;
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
