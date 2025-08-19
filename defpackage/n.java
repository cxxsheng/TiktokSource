package defpackage;

import X.InterfaceC1688850twO;
import X.InterfaceC1688860twP;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes28.dex */
public abstract class n extends XCoreIDLBridgeMethod<InterfaceC1688850twO, InterfaceC1688860twP> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "32327"));

    @XBridgeMethodName(name = "enterHunterVideoFullscreen", params = {"sessionId", "eventType", "canScroll", "cacheKey", "awemeIndex", "componentId", "pausePlay", "autoEnterFullscreen"}, results = {"startEnter"})
    public final String a = "enterHunterVideoFullscreen";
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
