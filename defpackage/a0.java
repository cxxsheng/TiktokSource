package defpackage;

import X.C18I2;
import X.C18I4;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes40.dex */
public abstract class a0 extends XCoreIDLBridgeMethod<C18I4, C18I2> {
    public static final Map<String, Object> c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "37863"));

    @XBridgeMethodName(name = "im.saveBase64DataToClientAndUpload", params = {"base64data", Scene.SCENE_SERVICE, "needUpload", "conversationShortId", "petId", "version", "keys", "requestParams"}, results = {"uriList"})
    public final String a = "im.saveBase64DataToClientAndUpload";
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
