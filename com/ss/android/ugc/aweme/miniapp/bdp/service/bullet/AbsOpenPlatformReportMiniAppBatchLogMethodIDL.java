package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes19.dex */
public abstract class AbsOpenPlatformReportMiniAppBatchLogMethodIDL extends XCoreIDLBridgeMethod<OpenPlatformReportMiniAppBatchLogParamModel, OpenPlatformReportMiniAppBatchLogResultModel> {
    public static final Map<String, Object> c;

    @XBridgeMethodName(name = "openPlatform.reportMiniAppBatchLog", params = {"name", "eventName", "eventInfo", "appID"})
    public final String a = "openPlatform.reportMiniAppBatchLog";
    public final IDLXBridgeMethod.Access b = IDLXBridgeMethod.Access.PRIVATE;

    @XBridgeParamModel
    public interface OpenPlatformReportMiniAppBatchLogParamModel extends XBaseParamModel {
        @XBridgeParamField(isGetter = true, keyPath = "appID", required = true)
        String getAppID();

        @XBridgeParamField(isGetter = true, keyPath = "eventInfo", required = true)
        Map<String, Object> getEventInfo();

        @XBridgeParamField(isGetter = true, keyPath = "eventName", required = true)
        String getEventName();

        @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
        String getName();
    }

    @XBridgeResultModel
    public interface OpenPlatformReportMiniAppBatchLogResultModel extends XBaseResultModel {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.a;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        c = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "37433"));
    }
}
