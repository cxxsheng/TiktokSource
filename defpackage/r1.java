package defpackage;

import X.InterfaceC534170KqS;
import X.InterfaceC534180KqT;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes5.dex */
public abstract class r1 extends XCoreIDLBridgeMethod<InterfaceC534170KqS, InterfaceC534180KqT> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "31262"));

    @XBridgeMethodName(name = "studio.preloadResource", params = {"url", "cache_key", "file_type", "shoot_way", "enter_from"}, results = {"local_path", "cache_key"})
    public final String a = "studio.preloadResource";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
