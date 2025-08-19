package defpackage;

import X.InterfaceC1012350cLG;
import X.InterfaceC1012370cLI;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes17.dex */
public abstract class l0 extends XCoreIDLBridgeMethod<InterfaceC1012350cLG, InterfaceC1012370cLI> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "33652"));

    @XBridgeMethodName(name = "localLife.loadDcardLocalLifeInflowPage", params = {"schema", "initialData"}, results = {"code"})
    public final String a = "localLife.loadDcardLocalLifeInflowPage";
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
