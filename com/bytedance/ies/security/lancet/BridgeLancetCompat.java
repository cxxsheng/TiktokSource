package com.bytedance.ies.security.lancet;

import X.C1517610pUC;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.security.lancet.BridgeLancetCompat;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BridgeLancetCompat {
    public static void asyncReport(final Object obj, final BridgeRegistry bridgeRegistry, final List<String> list) {
        Task.callInBackground(new Callable() { // from class: X.0pBd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BridgeLancetCompat.lambda$asyncReport$0(obj, bridgeRegistry, list);
            }
        });
    }

    public static Boolean lambda$asyncReport$0(Object data, BridgeRegistry bridgeRegistry, List list) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((LinkedHashMap) BridgeDataConverterHolder.LIZJ).entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                jSONObject = (JSONObject) ((Function1) ((Map.Entry) it.next()).getValue()).invoke(data);
                if (jSONObject != null) {
                    break;
                }
            } else {
                jSONObject = null;
                break;
            }
        }
        DouyinProvider.LIZIZ().LIZ().LIZLLL(bridgeRegistry, list, jSONObject);
        return Boolean.TRUE;
    }

    public void handle(List<String> list, Object obj, IGenericBridgeMethod.ICallback iCallback, Function1 function1) {
        String str;
        IGenericBridgeMethod iGenericBridgeMethodOt;
        if (list != null && !list.isEmpty()) {
            str = list.get(0);
        } else {
            str = "";
        }
        BridgeRegistry bridgeRegistry = (BridgeRegistry) This.get();
        C1517610pUC c1517610pUCLIZ = DouyinProvider.LIZIZ().LIZ();
        if (str.isEmpty() || (iGenericBridgeMethodOt = bridgeRegistry.ot(str)) == null) {
            c1517610pUCLIZ.LIZLLL(bridgeRegistry, list, new JSONObject());
        } else if (iGenericBridgeMethodOt instanceof IBridgeMethod) {
            try {
                c1517610pUCLIZ.LIZLLL(bridgeRegistry, list, (JSONObject) obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sec.la.bri10", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c1517610pUCLIZ.LIZLLL(bridgeRegistry, list, new JSONObject());
            }
        } else if (iGenericBridgeMethodOt instanceof IIDLGenericBridgeMethod) {
            asyncReport(obj, bridgeRegistry, list);
        }
        Origin.callVoid();
    }
}
