package com.bytedance.xbridge.cn.gen;

import X.AbstractC520770KNs;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_pda_updateAwemeCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC520770KNs() { // from class: X.0KNv
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC520790KNu params = (InterfaceC520790KNu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ArrayList arrayList = new ArrayList();
                for (Object obj : params.getAweme()) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.HashMap<*, *>");
                    arrayList.add(FormatExtensionKtKt.toJSONObject(obj));
                }
                String containerID = params.getContainerID();
                String domain = params.getDomain();
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                Map mapLIZ = C0KO1.LIZ(containerID, domain);
                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject = (JSONObject) it.next();
                        mapLIZ.put(jSONObject.optString("aweme_id"), GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Aweme.class));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC520760KNr(1) { // from class: X.01a1
                        public Number LIZ;
                        public String LIZIZ = "";

                        @Override // X.InterfaceC520760KNr
                        public final Number getCode() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC520760KNr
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

                        @Override // X.InterfaceC520760KNr
                        public final void setCode(Number number) {
                            this.LIZ = number;
                        }

                        @Override // X.InterfaceC520760KNr
                        public final void setMsg(String str) {
                            this.LIZIZ = str;
                        }

                        {
                            this.LIZ = number;
                        }
                    }, null, 2, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not find cache with domain(");
                sb.append(params.getDomain());
                sb.append(") container( ");
                sb.append(params.getContainerID());
                sb.append(')');
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
