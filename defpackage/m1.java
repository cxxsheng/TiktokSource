package defpackage;

import X.InterfaceC1836200xm3;
import X.InterfaceC2264351DdG;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes44.dex */
public abstract class m1 extends XCoreIDLBridgeMethod<InterfaceC2264351DdG, InterfaceC1836200xm3> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "31511"));

    @XBridgeMethodName(name = "sendImEmoji", params = {"c_short_id", "id", "display_name", "width", "height", "static_type", "animate_type", "static_url", "animate_url", "sticker_type", "mob_ext", "to_user_id", "conversation_type"}, results = {"status"})
    public final String a = "sendImEmoji";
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
