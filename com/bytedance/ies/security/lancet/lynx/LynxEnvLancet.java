package com.bytedance.ies.security.lancet.lynx;

import X.AbstractC1248690iUS;
import X.C1249210iVI;
import X.C1249220iVJ;
import android.app.Application;
import com.lynx.tasm.IDynamicHandler;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.provider.AbsTemplateProvider;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.Origin;

/* loaded from: classes46.dex */
public class LynxEnvLancet {
    public static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    /* loaded from: classes21.dex */
    public static class Client extends LynxViewClient {
        @Override // com.lynx.tasm.LynxViewClient
        public void onPiperInvoked(Map<String, Object> map) {
            AbstractC1248690iUS abstractC1248690iUS;
            AbstractC1248690iUS abstractC1248690iUS2 = C1249220iVJ.LIZ;
            if (map != null && (!map.isEmpty()) && (abstractC1248690iUS = C1249220iVJ.LIZ) != null) {
                C1249210iVI c1249210iVI = new C1249210iVI(0);
                Object obj = map.get("url");
                if (obj instanceof String) {
                    c1249210iVI.a = (String) obj;
                }
                Object obj2 = map.get("module-name");
                if (obj2 instanceof String) {
                    c1249210iVI.b = (String) obj2;
                }
                Object obj3 = map.get("method-name");
                if (obj3 instanceof String) {
                    c1249210iVI.c = (String) obj3;
                }
                c1249210iVI.d = System.currentTimeMillis();
                abstractC1248690iUS.addJsbEvent(c1249210iVI);
            }
        }
    }

    public void init(Application application, INativeLibraryLoader iNativeLibraryLoader, AbsTemplateProvider absTemplateProvider, BehaviorBundle behaviorBundle, IDynamicHandler iDynamicHandler) {
        if (!sInitialized.getAndSet(true)) {
            Origin.callVoid();
            LynxEnv.inst().addLynxViewClient(new Client());
            LynxEnv.inst().setPiperMonitorState(true);
        }
    }
}
