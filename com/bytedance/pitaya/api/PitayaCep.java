package com.bytedance.pitaya.api;

import com.bytedance.pitaya.api.bean.PTYCepCallbackMode;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface PitayaCep {
    void clean(String str);

    void clean(String str, String str2);

    void disableRule(String str, String str2, CepDisableStrategy cepDisableStrategy);

    void disableRule(String str, String str2, boolean z);

    void enableRule(String str, String str2);

    String getAid();

    List<String> getEnabledRules(String str);

    void onEvent(String str, String str2);

    void onEvent(String str, JSONObject jSONObject);

    PTYCepResult processEvent(String str, String str2, String str3, JSONObject jSONObject);

    void registerAction(String str, PTYCepCallback pTYCepCallback, PTYCepCallbackConfig pTYCepCallbackConfig);

    void registerCallback(String str, PTYCepCallback pTYCepCallback, PTYCepCallbackMode pTYCepCallbackMode);

    void registerCallback(String str, String str2, PTYCepCallback pTYCepCallback, PTYCepCallbackMode pTYCepCallbackMode);

    void registerFunction(String str, PTYCepFunction pTYCepFunction);

    void registerFunction(String str, String str2, PTYCepFunction pTYCepFunction);

    void unregisterAction(String str);

    void unregisterCallback(String str);

    void unregisterCallback(String str, String str2);

    void unregisterFunction(String str);

    void unregisterFunction(String str, String str2);

    public static final class DefaultImpls {
        public static /* synthetic */ void registerCallback$default(PitayaCep pitayaCep, String str, PTYCepCallback pTYCepCallback, PTYCepCallbackMode pTYCepCallbackMode, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    pTYCepCallbackMode = PTYCepCallbackMode.SUCCESS_AND_ERROR;
                }
                pitayaCep.registerCallback(str, pTYCepCallback, pTYCepCallbackMode);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerCallback");
        }
    }
}
