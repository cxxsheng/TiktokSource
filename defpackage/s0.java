package defpackage;

import X.InterfaceC1495880ov9;
import X.InterfaceC1495900ovB;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes26.dex */
public abstract class s0 extends XCoreIDLBridgeMethod<InterfaceC1495900ovB, InterfaceC1495880ov9> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "32313"));

    @XBridgeMethodName(name = "openIMAchievePage", params = {Scene.SCENE_SERVICE, "conversationID", "bizExt"}, results = {"success"})
    public final String a = "openIMAchievePage";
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
