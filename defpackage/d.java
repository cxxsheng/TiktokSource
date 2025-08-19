package defpackage;

import X.C0K5P;
import X.InterfaceC516270K6k;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes5.dex */
public abstract class d extends XCoreIDLBridgeMethod<InterfaceC516270K6k, C0K5P> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "30003"));

    @XBridgeMethodName(name = "createPOIMedia", params = {"maxVideoDuration", "minVideoDuration", "cameraPosition", "supportVideo", "enableBeauty", "enableFilter", "enableEffect", "editConfig", "albumConfig", "videoToken"}, results = {"materials", "contentSource"})
    public final String a = "createPOIMedia";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.SECURE;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }
}
