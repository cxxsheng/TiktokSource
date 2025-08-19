package defpackage;

import X.InterfaceC20701915ss;
import X.InterfaceC514601sj;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes38.dex */
public abstract class o1 extends XCoreIDLBridgeMethod<InterfaceC20701915ss, InterfaceC514601sj> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "32881"));

    @XBridgeMethodName(name = "shareHotspotTimeline", params = {"shareUrl", "shareTitle", "shareLinkDesc", "containerName", "listName", "listCellCount", "headerImageLocalPath", "roundedOffset", "image"}, results = {"code", "msg"})
    public final String a = "shareHotspotTimeline";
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
