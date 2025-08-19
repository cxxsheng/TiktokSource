package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123990fFK;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_finishInviteCode {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123990fFK() { // from class: X.0fFL
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                EventBusWrapper.post(new Object() { // from class: X.0UT4
                    public final String LIZ = "finishInviteCode";

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("InviteCodeEvent:%s", this.LIZ);
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0UT4)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C0UT4) obj).LIZ}, new Object[]{this.LIZ});
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1124020fFN.class)), null, 2, null);
            }
        };
    }
}
