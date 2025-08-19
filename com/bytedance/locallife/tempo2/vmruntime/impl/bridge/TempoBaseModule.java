package com.bytedance.locallife.tempo2.vmruntime.impl.bridge;

import X.C1511690pKe;
import X.C1869250ydM;
import X.InterfaceC1511650pKa;
import X.InterfaceC1511670pKc;
import android.content.Context;
import com.bytedance.locallife.tempo2.debug.api.IModulesCollectorService;
import com.bytedance.locallife.tempo2.debug.module.method.Type;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class TempoBaseModule extends JSModule {
    public C1869250ydM devToolHelper;

    public final C1869250ydM getDevToolHelper() {
        return this.devToolHelper;
    }

    public final void setDevToolHelper(C1869250ydM c1869250ydM) {
        this.devToolHelper = c1869250ydM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0pKb] */
    public TempoBaseModule(InterfaceC1511650pKa interfaceC1511650pKa, Context context) {
        C1869250ydM currentDevTool;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC1511650pKa != 0) {
            currentDevTool = interfaceC1511650pKa.getCurrentDevTool();
        } else {
            currentDevTool = null;
        }
        this.devToolHelper = currentDevTool;
        if (interfaceC1511650pKa != 0) {
            interfaceC1511650pKa.LIZIZ(new InterfaceC1511670pKc() { // from class: X.0pKb
                @Override // X.InterfaceC1511670pKc
                public final void LIZ(C1869250ydM devTool) {
                    Intrinsics.checkNotNullParameter(devTool, "devTool");
                    this.LIZ.setDevToolHelper(devTool);
                }
            });
        }
    }

    public final void syncToDevTool(String jsbName, long j, Map<String, ? extends Object> map, int i, String str, Map<String, ? extends Object> map2) {
        IModulesCollectorService iModulesCollectorServiceLIZ;
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        C1869250ydM c1869250ydM = this.devToolHelper;
        if (c1869250ydM != null && (iModulesCollectorServiceLIZ = c1869250ydM.LIZ()) != null) {
            Type type = Type.Call;
            String strValueOf = String.valueOf(System.currentTimeMillis() - j);
            String strValueOf2 = String.valueOf(map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(MiPushCommandMessage.KEY_RESULT_CODE, String.valueOf(i));
            if (str != null && str.length() != 0) {
                linkedHashMap.put("resultMsg", str);
            }
            iModulesCollectorServiceLIZ.LIZ(new C1511690pKe(type, jsbName, j, strValueOf, strValueOf2, linkedHashMap.toString()));
        }
    }

    public static /* synthetic */ void syncToDevTool$default(TempoBaseModule tempoBaseModule, String str, long j, Map map, int i, String str2, Map map2, int i2, Object obj) {
        String str3 = str2;
        if (obj == null) {
            Map map3 = null;
            if ((i2 & 16) != 0) {
                str3 = null;
            }
            if ((i2 & 32) == 0) {
                map3 = map2;
            }
            tempoBaseModule.syncToDevTool(str, j, map, i, str3, map3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncToDevTool");
    }
}
