package defpackage;

import X.C0KDY;
import X.InterfaceC517990KDa;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes5.dex */
public abstract class AbsActionForChallengeRedEnvelopeMethodIDL extends XCoreIDLBridgeMethod<InterfaceC517990KDa, C0KDY> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "31365"));

    @XBridgeMethodName(name = "actionForChallengeRedEnvelope", params = {"awemeID", "actionType", "hasShowPanel", Scene.SCENE_SERVICE}, results = {"code"})
    public final String a = "actionForChallengeRedEnvelope";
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
