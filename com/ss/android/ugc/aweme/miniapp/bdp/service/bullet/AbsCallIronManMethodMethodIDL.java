package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes26.dex */
public abstract class AbsCallIronManMethodMethodIDL extends XCoreIDLBridgeMethod<CallIronManMethodParamModel, CallIronManMethodResultModel> {
    public static final Map<String, Object> c;

    @XBridgeMethodName(name = "callIronManMethod", params = {"method", "params", "containerId"}, results = {"result"})
    public final String a = "callIronManMethod";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @XBridgeParamModel
    public interface CallIronManMethodParamModel extends XBaseParamModel {
        @XBridgeParamField(isGetter = true, keyPath = "containerId", required = true)
        String getContainerId();

        @XBridgeParamField(isGetter = true, keyPath = "method", required = true)
        String getMethod();

        @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
        Map<String, Object> getParams();
    }

    @XBridgeResultModel
    public interface CallIronManMethodResultModel extends XBaseResultModel {
        @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
        String getResult();

        @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
        void setResult(String str);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Companion(0);
        c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "29670"));
    }
}
