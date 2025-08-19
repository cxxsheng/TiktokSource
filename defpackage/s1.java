package defpackage;

import X.C0K9S;
import X.C0K9T;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes5.dex */
public abstract class s1 extends XCoreIDLBridgeMethod<C0K9T, C0K9S> {
    public static final Map<String, Object> b = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "34173"));
    public final IDLXBridgeMethod.Access a = IDLXBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.a;
    }
}
