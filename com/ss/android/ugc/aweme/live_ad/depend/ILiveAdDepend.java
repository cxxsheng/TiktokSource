package com.ss.android.ugc.aweme.live_ad.depend;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ILiveAdDepend {
    void LIZ(JSONObject jSONObject, JSONObject jSONObject2);

    Map<String, BaseStatefulMethod<?, ?>> LIZIZ();

    void LIZJ();

    <T> T fromJson(String str, Class<T> cls);

    List<IBridgeMethod> getInjectBridgeForRifle(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> getNeedInjectJsBridge(ContextProviderFactory contextProviderFactory);
}
