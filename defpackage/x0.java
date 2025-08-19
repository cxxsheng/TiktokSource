package defpackage;

import X.InterfaceC2282111EEc;
import X.InterfaceC2282131EEe;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes46.dex */
public abstract class x0 extends XCoreIDLBridgeMethod<InterfaceC2282131EEe, InterfaceC2282111EEc> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "36109"));

    @XBridgeMethodName(name = "openPlatform.getRelativeAwemeList", params = {"seriesId", "awemeId", "count", "tagId"}, results = {"brifeAwemeList", "hasMore", "tagId", "seriesId"})
    public final String a = "openPlatform.getRelativeAwemeList";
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
