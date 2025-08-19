package defpackage;

import X.InterfaceC20185513rm;
import X.InterfaceC20185613rn;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes36.dex */
public abstract class z0 extends XCoreIDLBridgeMethod<InterfaceC20185513rm, InterfaceC20185613rn> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "38065"));

    @XBridgeMethodName(name = "openPlatform.openEntertainmentVideoDetail", params = {"animation", "targetawemeId", "targetAlbumId", "targetCursor", "feedType", "detailType", "componentId", "logExtra", "loadmore", "awemeidlist", "openSelectionPanel", "enterMethod", "previousPage", "enterScene"})
    public final String a = "openPlatform.openEntertainmentVideoDetail";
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
