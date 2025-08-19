package com.tt.miniapp.msg;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppApiInvokeParam implements IApiInvokeParam {
    public final Callable<JSONObject> mFrom;
    public JSONObject mJsonData;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public SandboxJsonObject toJson() {
        initJsonData();
        return new SandboxJsonObject(this.mJsonData);
    }

    private JSONObject initJsonData() {
        JSONObject jSONObjectCall;
        if (this.mJsonData == null) {
            synchronized (this) {
                if (this.mJsonData == null) {
                    try {
                        Callable<JSONObject> callable = this.mFrom;
                        if (callable == null) {
                            jSONObjectCall = new JSONObject();
                        } else {
                            jSONObjectCall = callable.call();
                        }
                        this.mJsonData = jSONObjectCall;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ms.min50", "injd", "java/lang/Exception", ProfileManager.VERSION);
                        this.mJsonData = new JSONObject();
                        BdpLogger.e("ApiInvokeParam", "ApiInvokeParam", e);
                    }
                }
            }
        }
        return this.mJsonData;
    }

    public MiniAppApiInvokeParam(Callable<JSONObject> callable) {
        this.mFrom = callable;
    }

    public MiniAppApiInvokeParam(JSONObject jSONObject) {
        this.mJsonData = jSONObject;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public Object getParam(String str, Class<?> cls) {
        Object objOpt = initJsonData().opt(str);
        if (objOpt == JSONObject.NULL) {
            return null;
        }
        return objOpt;
    }

    public void putParam(String str, Object obj) throws JSONException {
        try {
            initJsonData().put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ms.min50", "pupar", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ApiInvokeParam", "Can't put param", str, obj);
        }
    }
}
