package defpackage;

import X.InterfaceC1496760owZ;
import X.InterfaceC1496780owb;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes26.dex */
public abstract class b0 extends XCoreIDLBridgeMethod<InterfaceC1496780owb, InterfaceC1496760owZ> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "33003"));

    @XBridgeMethodName(name = "imShowJoinGroupPanel", params = {"conversationId", "secUid", "source", "needTransferToGroup", "closeWhenJoinFail", "dontShowToast", "customizedButtonTitle", "extraMobs"}, results = {"status"})
    public final String a = "imShowJoinGroupPanel";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
