package com.bytedance.ies.security.lancet;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BridgeLancet {
    public void handleCall(Js2JavaCall js2JavaCall) {
        DouyinProvider.LIZIZ().LIZ().LJ((AbstractBridge) This.get(), js2JavaCall);
        Origin.callVoid();
        UITrackerServiceImpl.LIZ().removeJSBInfo();
    }

    public void handle(List<String> list, JSONObject jSONObject, IBridgeMethod.ICallback iCallback, Function1 function1) {
        DouyinProvider.LIZIZ().LIZ().LIZLLL((BridgeRegistry) This.get(), list, jSONObject);
        Origin.callVoid();
    }
}
