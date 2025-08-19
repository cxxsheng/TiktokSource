package com.bytedance.xbridge.cn.gen;

import X.AbstractC520820KNx;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_pda_clearAwemeCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC520820KNx() { // from class: X.0KNw
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC520840KNz params = (InterfaceC520840KNz) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String containerID = params.getContainerID();
                String domain = params.getDomain();
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                Map mapLIZ = C0KO1.LIZ(containerID, domain);
                if (mapLIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can not find cache with domain(");
                    sb.append(params.getDomain());
                    sb.append(") container( ");
                    sb.append(params.getContainerID());
                    sb.append(')');
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                mapLIZ.clear();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC520830KNy(1) { // from class: X.01a2
                    public Number LIZ;
                    public String LIZIZ = "";

                    @Override // X.InterfaceC520830KNy
                    public final Number getCode() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC520830KNy
                    public final String getMsg() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return FormatExtensionKtKt.toJSONObject(this);
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Number number = this.LIZ;
                        if (number != null) {
                            linkedHashMap.put("code", number);
                        }
                        String str = this.LIZIZ;
                        if (str != null) {
                            linkedHashMap.put("msg", str);
                        }
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC520830KNy
                    public final void setCode(Number number) {
                        this.LIZ = number;
                    }

                    @Override // X.InterfaceC520830KNy
                    public final void setMsg(String str) {
                        this.LIZIZ = str;
                    }

                    {
                        this.LIZ = number;
                    }
                }, null, 2, null);
            }
        };
    }
}
