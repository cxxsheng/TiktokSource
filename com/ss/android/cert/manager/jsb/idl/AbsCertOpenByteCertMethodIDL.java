package com.ss.android.cert.manager.jsb.idl;

import com.bytedance.scene.Scene;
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

/* loaded from: classes40.dex */
public abstract class AbsCertOpenByteCertMethodIDL extends XCoreIDLBridgeMethod<CertOpenByteCertParamModel, CertOpenByteCertResultModel> {
    public static final Companion Companion = new Companion();
    public static final Map<String, Object> extensionMetaInfo = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("TicketID", "28874"));

    @XBridgeMethodName(name = "cert.openByteCert", params = {Scene.SCENE_SERVICE, "flow", "ticket", "certAppId", "faceOnly", "extraParams", "h5QueryParams", "identityName", "identityCode"}, results = {"errorCode", "errorMsg", "ticket", "certStatus", "manualStatus", "ageRange", "extData"})
    public final String name = "cert.openByteCert";
    public final IDLXBridgeMethod.Access access = IDLXBridgeMethod.Access.PRIVATE;

    @XBridgeParamModel
    public interface CertOpenByteCertParamModel extends XBaseParamModel {
        @XBridgeParamField(isGetter = true, keyPath = "certAppId", required = false)
        String getCertAppId();

        @XBridgeParamField(isGetter = true, keyPath = "extraParams", required = false)
        Map<String, Object> getExtraParams();

        @XBridgeParamField(isGetter = true, keyPath = "faceOnly", required = false)
        Boolean getFaceOnly();

        @XBridgeParamField(isGetter = true, keyPath = "flow", required = false)
        String getFlow();

        @XBridgeParamField(isGetter = true, keyPath = "h5QueryParams", required = false)
        Map<String, Object> getH5QueryParams();

        @XBridgeParamField(isGetter = true, keyPath = "identityCode", required = false)
        String getIdentityCode();

        @XBridgeParamField(isGetter = true, keyPath = "identityName", required = false)
        String getIdentityName();

        @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
        String getScene();

        @XBridgeParamField(isGetter = true, keyPath = "ticket", required = false)
        String getTicket();
    }

    @XBridgeResultModel
    public interface CertOpenByteCertResultModel extends XBaseResultModel {
        @XBridgeParamField(isGetter = true, keyPath = "ageRange", required = false)
        Number getAgeRange();

        @XBridgeParamField(isGetter = true, keyPath = "certStatus", required = false)
        Number getCertStatus();

        @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = true)
        Number getErrorCode();

        @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
        String getErrorMsg();

        @XBridgeParamField(isGetter = true, keyPath = "extData", required = false)
        Map<String, Object> getExtData();

        @XBridgeParamField(isGetter = true, keyPath = "manualStatus", required = false)
        Number getManualStatus();

        @XBridgeParamField(isGetter = true, keyPath = "ticket", required = false)
        String getTicket();

        @XBridgeParamField(isGetter = false, keyPath = "ageRange", required = false)
        void setAgeRange(Number number);

        @XBridgeParamField(isGetter = false, keyPath = "certStatus", required = false)
        void setCertStatus(Number number);

        @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = true)
        void setErrorCode(Number number);

        @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
        void setErrorMsg(String str);

        @XBridgeParamField(isGetter = false, keyPath = "extData", required = false)
        void setExtData(Map<String, ? extends Object> map);

        @XBridgeParamField(isGetter = false, keyPath = "manualStatus", required = false)
        void setManualStatus(Number number);

        @XBridgeParamField(isGetter = false, keyPath = "ticket", required = false)
        void setTicket(String str);
    }

    /* loaded from: classes35.dex */
    public static final class Companion {
        public final Map<String, Object> getExtensionMetaInfo() {
            return AbsCertOpenByteCertMethodIDL.extensionMetaInfo;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public IDLXBridgeMethod.Access getAccess() {
        return this.access;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public String getName() {
        return this.name;
    }
}
