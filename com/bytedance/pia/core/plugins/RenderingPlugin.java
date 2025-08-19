package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C2332061GAf;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;

/* loaded from: classes47.dex */
public class RenderingPlugin extends AbstractC2332661GCn {
    public final Map<String, ?> LIZJ;
    public final InterfaceC1508420pFN<Map<String, ?>> LIZLLL;
    public final InterfaceC1508420pFN<PiaMethod.Error> LJ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "rendering";
    }

    public RenderingPlugin(C2332391GBm c2332391GBm, C2332061GAf c2332061GAf) {
        super(c2332391GBm);
        this.LIZJ = c2332061GAf.LIZ;
        this.LIZLLL = c2332061GAf.LIZIZ;
        this.LJ = c2332061GAf.LIZJ;
    }

    @Override // X.AbstractC2332661GCn
    public final void onEvent(String str, Object... objArr) {
        if (!"event-on-manifest-error".equals(str) && !"event-on-html-error".equals(str)) {
            if ("event-on-manifest-ready".equals(str)) {
                Object obj = objArr[0];
                if (obj instanceof JsonObject) {
                    try {
                        JsonObject jsonObject = (JsonObject) obj;
                        if (!jsonObject.has("rendering")) {
                            this.LJ.accept(new PiaMethod.Error("'rendering' is required!"));
                            return;
                        }
                        JsonObject asJsonObject = jsonObject.get("rendering").getAsJsonObject();
                        if (this.LIZJ != null) {
                            asJsonObject.add("params", GsonUtils.LIZIZ().toJsonTree(this.LIZJ));
                        }
                        this.LIZIZ.LJJI.LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.1GAi
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC1508420pFN
                            public final void accept(JsonObject jsonObject2) {
                                this.LIZ.LIZLLL.accept(GsonProtectorUtils.fromJson(GsonUtils.LIZIZ(), (JsonElement) jsonObject2, Map.class));
                            }
                        }, new InterfaceC1508420pFN<PiaMethod.Error>() { // from class: X.1GAg
                            @Override // X.InterfaceC1508420pFN
                            public final void accept(PiaMethod.Error error) {
                                this.LIZ.LJ.accept(error);
                            }
                        }, asJsonObject, "pia.internal.worker.runTask");
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.RenderingPlugin", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LJ.accept(new PiaMethod.Error(th.toString()));
                        return;
                    }
                }
                return;
            }
            return;
        }
        this.LJ.accept(new PiaMethod.Error("Request manifest error!"));
    }
}
