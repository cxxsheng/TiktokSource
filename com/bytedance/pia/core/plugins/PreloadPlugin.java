package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C1528550plq;
import X.C1FSC;
import X.C1GBK;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import X.InterfaceC1528540plp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.plugins.PreloadPlugin;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class PreloadPlugin extends AbstractC2332661GCn {
    public final InterfaceC1528540plp LIZJ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "preload";
    }

    @Override // X.AbstractC2332661GCn, X.C1FSC
    public final void release() {
        InterfaceC1528540plp interfaceC1528540plp = this.LIZJ;
        if (interfaceC1528540plp instanceof C1FSC) {
            ((C1FSC) interfaceC1528540plp).release();
        }
    }

    public PreloadPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = C1528550plq.LIZ(c2332391GBm.LJIILIIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1GCL] */
    @Override // X.AbstractC2332661GCn
    public void onEvent(String str, Object... objArr) {
        if ("event-on-manifest-ready".equals(str)) {
            Object obj = objArr[0];
            if (obj instanceof JsonObject) {
                JsonElement jsonElement = ((JsonObject) obj).get("resources");
                if (!(jsonElement instanceof JsonObject)) {
                    return;
                }
                try {
                    Map<String, ?> map = (Map) GsonUtils.LIZIZ().fromJson(jsonElement, Map.class);
                    if (map != null) {
                        this.LIZJ.LIZIZ(new InterfaceC1508420pFN() { // from class: X.1GCL
                            @Override // X.InterfaceC1508420pFN
                            public final void accept(Object obj2) {
                                PreloadPlugin preloadPlugin = this.LIZ;
                                C1528500pll c1528500pll = (C1528500pll) obj2;
                                C1GCJ c1gcj = preloadPlugin.LIZIZ.LJIIZILJ;
                                EventName eventName = EventName.PreloadResourceStart;
                                long j = c1528500pll.LIZIZ;
                                c1gcj.getClass();
                                C1GC4 c1gc4 = new C1GC4(c1gcj, eventName, j);
                                c1gc4.LIZLLL.put("url", c1528500pll.LIZ);
                                c1gc4.LIZ();
                                C1GCJ c1gcj2 = preloadPlugin.LIZIZ.LJIIZILJ;
                                EventName eventName2 = EventName.PreloadResourceEnd;
                                long j2 = c1528500pll.LIZJ;
                                c1gcj2.getClass();
                                C1GC4 c1gc42 = new C1GC4(c1gcj2, eventName2, j2);
                                c1gc42.LIZLLL.put("url", c1528500pll.LIZ);
                                c1gc42.LIZ();
                            }
                        });
                        int iLIZ = this.LIZJ.LIZ(this.LIZIZ.LJI.toString(), map);
                        OnlineTracing onlineTracing = this.LIZIZ.LJIJ;
                        String value = String.valueOf(iLIZ);
                        onlineTracing.getClass();
                        Intrinsics.checkNotNullParameter(value, "value");
                        if (!onlineTracing.LJIILL.contains("st_preload_res")) {
                            onlineTracing.LJIILL.put("st_preload_res", value);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.pre164", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZJ("[Preload] parse preload config error", th);
                }
            }
        }
    }
}
