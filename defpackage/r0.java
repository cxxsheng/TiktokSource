package defpackage;

import X.InterfaceC1061670dco;
import X.InterfaceC1061780dcz;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes18.dex */
public abstract class r0 extends XCoreIDLBridgeMethod<InterfaceC1061670dco, InterfaceC1061780dcz> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "38158"));

    @XBridgeMethodName(name = "openHunterCommentInputPanel", params = {"commentGroupData", "serviceID", "trackParams", "generalCommentScene", "businessParams", "defaultCommentModel", "inputConfig", "bizPublish", "replyComment"}, results = {"commentModel", MiPushMessage.KEY_EXTRA})
    public final String a = "openHunterCommentInputPanel";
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
