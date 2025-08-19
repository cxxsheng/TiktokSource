package defpackage;

import X.InterfaceC807990Vg2;
import X.InterfaceC808000Vg3;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes13.dex */
public abstract class a1 extends XCoreIDLBridgeMethod<InterfaceC808000Vg3, InterfaceC807990Vg2> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "36256"));

    @XBridgeMethodName(name = "openPlatform.updateAwemeCacheList", params = {"enter_from", "container_id", "operation_type", "aweme_id_list", "awemeList", "dataType"}, results = {"code"})
    public final String a = "openPlatform.updateAwemeCacheList";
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
