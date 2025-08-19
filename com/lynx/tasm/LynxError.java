package com.lynx.tasm;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxSubErrorCode;
import com.lynx.tasm.base.LLog;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LynxError extends LynxErrorCodeLegacy {
    public JSONObject errorObj;
    public String mCallStack;
    public String mCardVersion;
    public List<LynxSubErrorCode.Consumer> mConsumers;
    public Map<String, Object> mCustomInfo;
    public int mErrorType;
    public String mFixSuggestion;
    public boolean mIsLogBoxOnly;
    public boolean mIsNewErrorCode;
    public String mJsonStringCache;
    public String mLevel;
    public String mRootCause;
    public int mSubCode;
    public String mSummaryMessage;
    public String mTemplateUrl;
    public JSONObject mUserDefineInfo;
    public String msg;

    public JSONObject getErrorObj() {
        return this.errorObj;
    }

    public String getLevel() {
        return this.mLevel;
    }

    public int getSubCode() {
        return this.mSubCode;
    }

    public int getType() {
        return this.mErrorType;
    }

    public boolean isLogBoxOnly() {
        return this.mIsLogBoxOnly;
    }

    public String getFixSuggestion() {
        String str = this.mFixSuggestion;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getRootCause() {
        String str = this.mRootCause;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getSummaryMessage() {
        String str = this.mSummaryMessage;
        if (str == null) {
            return "";
        }
        return str;
    }

    public int getErrorCode() {
        if (this.mIsNewErrorCode) {
            return this.mSubCode / 100;
        }
        return this.mSubCode;
    }

    public boolean isFatal() {
        if (this.mLevel == LynxSubErrorCode.Level.FATAL.value) {
            return true;
        }
        return false;
    }

    public boolean isJSError() {
        int errorCode = getErrorCode();
        if (errorCode >= 200 && errorCode < 300) {
            return true;
        }
        return false;
    }

    public boolean isLepusError() {
        int errorCode = getErrorCode();
        if (errorCode >= 1100 && errorCode < 1200) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.msg) && this.errorObj == null && TextUtils.isEmpty(this.mSummaryMessage)) {
            return false;
        }
        return true;
    }

    public String getMsg() {
        if (!TextUtils.isEmpty(this.mJsonStringCache)) {
            return this.mJsonStringCache;
        }
        if (!TextUtils.isEmpty(this.mSummaryMessage)) {
            this.mJsonStringCache = generateJsonString();
        } else {
            JSONObject jSONObject = this.errorObj;
            if (jSONObject != null) {
                this.mJsonStringCache = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                String str = this.msg;
                if (str != null) {
                    this.mJsonStringCache = str;
                }
            }
        }
        String str2 = this.mJsonStringCache;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"code\": ");
        sb.append(getErrorCode());
        sb.append(",\"msg\":");
        sb.append(getMsg());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public Map<String, String> getContextInfo() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.mCustomInfo;
        if (map2 == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("lynx_context_")) {
                map.put(key.substring(13), entry.getValue().toString());
            } else if (key.equals("src")) {
                map.put(key, entry.getValue().toString());
            }
        }
        return map;
    }

    private String generateJsonString() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", getErrorCode());
            jSONObject.put("sub_code", this.mSubCode);
            putStringToJsonObject(jSONObject, "url", this.mTemplateUrl);
            putStringToJsonObject(jSONObject, "error", this.mSummaryMessage);
            putStringToJsonObject(jSONObject, "card_version", this.mCardVersion);
            putStringToJsonObject(jSONObject, "sdk", LynxEnv.inst().getLynxVersion());
            putStringToJsonObject(jSONObject, "level", this.mLevel);
            jSONObject.put("consumers", new JSONArray((Collection) this.mConsumers));
            putStringToJsonObject(jSONObject, "fix_suggestion", this.mFixSuggestion);
            putStringToJsonObject(jSONObject, "error_stack", this.mCallStack);
            putStringToJsonObject(jSONObject, "root_cause", this.mRootCause);
            putMapValueToJsonObject(jSONObject, this.mCustomInfo);
            JSONObject jSONObject2 = this.mUserDefineInfo;
            if (jSONObject2 != null && jSONObject2.length() > 0) {
                jSONObject.put("user_define_info", this.mUserDefineInfo);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            LLog.e("LynxError", e.getMessage());
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            return "";
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public void setLogBoxOnly(boolean z) {
        this.mIsLogBoxOnly = z;
    }

    public void setCallStack(String str) {
        this.mJsonStringCache = null;
        this.mCallStack = str;
    }

    public void setCardVersion(String str) {
        this.mJsonStringCache = null;
        this.mCardVersion = str;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.mJsonStringCache = null;
        this.mCustomInfo = map;
    }

    public void setRootCause(String str) {
        this.mJsonStringCache = null;
        this.mRootCause = str;
    }

    public void setTemplateUrl(String str) {
        this.mJsonStringCache = null;
        this.mTemplateUrl = str;
    }

    public void setUserDefineInfo(JSONObject jSONObject) {
        this.mJsonStringCache = null;
        this.mUserDefineInfo = jSONObject;
    }

    public boolean containsCustomField(String str) {
        if (this.mCustomInfo != null && !TextUtils.isEmpty(str)) {
            return this.mCustomInfo.containsKey(str);
        }
        return false;
    }

    public LynxError(String str, int i) {
        this.mSubCode = i;
        this.msg = str;
    }

    public LynxError(int i, String str) {
        this(i, str, "", LynxSubErrorCode.Level.ERROR.value);
    }

    public void addCustomInfo(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.mJsonStringCache = null;
            if (this.mCustomInfo == null) {
                this.mCustomInfo = new HashMap();
            }
            this.mCustomInfo.put(str, str2);
        }
    }

    public static void putMapValueToJsonObject(JSONObject jSONObject, Map<String, Object> map) throws JSONException {
        if (map != null && !map.isEmpty() && jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getKey().startsWith("lynx_context_")) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                } else {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("context", jSONObject2);
            }
        }
    }

    public static void putStringToJsonObject(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            jSONObject.put(str, str2);
        }
    }

    public LynxError(int i, String str, String str2, String str3) {
        this(i, str, str2, str3, -3);
    }

    public LynxError(int i, String str, String str2, String str3, int i2) {
        this(i, str, str2, str3, i2, null);
    }

    public static LynxError createLynxError(int i, String str, String str2, String str3, JavaOnlyMap javaOnlyMap, boolean z) {
        return new LynxError(i, str, str2, str3, -1, javaOnlyMap, z);
    }

    public LynxError(int i, String str, String str2, String str3, int i2, Map<String, Object> map) {
        this(i, str, str2, str3, i2, map, false);
    }

    public LynxError(int i, String str, String str2, String str3, int i2, Map<String, Object> map, boolean z) {
        this.msg = "";
        this.mSubCode = i;
        this.mSummaryMessage = str;
        this.mErrorType = i2;
        this.mCustomInfo = map;
        this.mIsLogBoxOnly = z;
        LynxSubErrorCode.MetaData metaData = LynxSubErrorCode.getMetaData(i);
        if (metaData != null) {
            LynxSubErrorCode.Level level = metaData.mLevel;
            this.mLevel = level != LynxSubErrorCode.Level.UNDECIDED ? level.value : str3;
            this.mFixSuggestion = metaData.mFixSuggestion.isEmpty() ? str2 : metaData.mFixSuggestion;
            this.mConsumers = metaData.mConsumer;
            this.mIsNewErrorCode = true;
            return;
        }
        this.mLevel = str3;
        this.mFixSuggestion = str2;
        this.mConsumers = Collections.emptyList();
    }
}
