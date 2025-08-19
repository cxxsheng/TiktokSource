package com.bytedance.xbridge.cn.gen;

import X.AbstractC1318430kIw;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge2_Creator_getGuardianStatus {
    public static IDLXBridgeMethod create() {
        return new AbstractC1318430kIw() { // from class: X.0kFM
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1318410kIu interfaceC1318410kIu = (InterfaceC1318410kIu) XBridgeKTXKt.createXModel(InterfaceC1318410kIu.class);
                interfaceC1318410kIu.setParentalGuardian(Boolean.valueOf(C1316200kFL.LIZLLL()));
                interfaceC1318410kIu.setTimeManager(Boolean.valueOf(C1316200kFL.LJ()));
                interfaceC1318410kIu.setTeenMode(Boolean.valueOf(TimeLockRuler.isContentFilterOn()));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1318410kIu, null, 2, null);
            }
        };
    }
}
