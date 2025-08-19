package defpackage;

import X.InterfaceC1012360cLH;
import X.InterfaceC1012380cLJ;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes17.dex */
public abstract class j0 extends XCoreIDLBridgeMethod<InterfaceC1012380cLJ, InterfaceC1012360cLH> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "33653"));

    @XBridgeMethodName(name = "localLife.controlDcardLocalLifeInflowPageShow", params = {Scene.SCENE_SERVICE}, results = {"code"})
    public final String a = "localLife.controlDcardLocalLifeInflowPageShow";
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
