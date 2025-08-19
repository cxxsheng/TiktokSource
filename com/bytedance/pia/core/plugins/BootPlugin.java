package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C19869612hv;
import X.C1GCT;
import X.C2332391GBm;
import X.InterfaceC1508420pFN;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.bridge.protocol.ProtocolMessage;
import com.bytedance.pia.core.setting.Settings;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* loaded from: classes47.dex */
public class BootPlugin extends AbstractC2332661GCn {
    public static final Map<String, String> LJ;
    public final JsonArray LIZJ;
    public final List<String> LIZLLL;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "boot";
    }

    static {
        HashMap map = new HashMap();
        LJ = map;
        map.put("prefetch", "pia.internal.worker.create");
    }

    public BootPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = new JsonArray();
        this.LIZLLL = new ArrayList();
    }

    public final void LJI(JsonObject jsonObject, String str) {
        this.LIZJ.add(jsonObject);
        ((ArrayList) this.LIZLLL).remove(str);
        if (((ArrayList) this.LIZLLL).isEmpty()) {
            C1GCT c1gct = this.LIZIZ.LJJI;
            final JsonArray jsonArray = this.LIZJ;
            c1gct.LIZ(new Object(jsonArray) { // from class: X.1GBM

                @SerializedName("results")
                public JsonArray LIZ;

                {
                    this.LIZ = jsonArray;
                }
            }, "pia.internal.boot.onFinish");
        }
    }

    @Override // X.AbstractC2332661GCn
    public final void onEvent(String str, Object... objArr) {
        String str2;
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZ().LJI() && "event-on-manifest-ready".equals(str)) {
            Object obj = objArr[0];
            if (obj instanceof JsonObject) {
                for (Map.Entry<String, JsonElement> entry : ((JsonObject) obj).entrySet()) {
                    final String key = entry.getKey();
                    if ("prefetch".equals(key) && this.LIZIZ.LIZLLL.LIZ().contains("prefetch") && (str2 = (String) ((HashMap) LJ).get(key)) != null) {
                        this.LIZIZ.LJIJ.LJIIL = 3;
                        JsonObject asJsonObject = entry.getValue().getAsJsonObject();
                        final JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("configKey", key);
                        jsonObject.addProperty("type", str2);
                        ((ArrayList) this.LIZLLL).add(key);
                        this.LIZIZ.LJJI.LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.1GBQ
                            @Override // X.InterfaceC1508420pFN
                            public final void accept(JsonObject jsonObject2) {
                                jsonObject.add("result", ProtocolMessage.LIZJ(new C1GDC(1, 1, jsonObject2, null)));
                                this.LIZJ.LJI(jsonObject, key);
                            }
                        }, new InterfaceC1508420pFN<PiaMethod.Error>() { // from class: X.1GBR
                            @Override // X.InterfaceC1508420pFN
                            public final void accept(PiaMethod.Error error) {
                                PiaMethod.Error error2 = error;
                                jsonObject.add("result", ProtocolMessage.LIZJ(new C1GDC(1, error2.getCode(), null, error2.getMessage())));
                                this.LIZJ.LJI(jsonObject, key);
                            }
                        }, asJsonObject, str2);
                    }
                }
            }
        }
    }
}
