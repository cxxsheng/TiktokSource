package com.bytedance.xbridge.cn.gen;

import X.AbstractC514101se;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_setSession {
    public static IDLXBridgeMethod create() {
        return new AbstractC514101se() { // from class: X.01tQ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                InterfaceC517801tF params = (InterfaceC517801tF) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC514101se() { // from class: X.01tG
                        /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x012d A[Catch: JSONException -> 0x0160, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0160, blocks: (B:28:0x00c8, B:30:0x00e3, B:32:0x00ef, B:33:0x00f6, B:34:0x00f9, B:36:0x0105, B:37:0x010d, B:39:0x0119, B:40:0x0121, B:42:0x012d), top: B:52:0x00c8 }] */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r17, X.InterfaceC517801tF r18, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.InterfaceC506101rM> r19) {
                            /*
                                Method dump skipped, instructions count: 387
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C517901tG.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, X.01tF, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" handle");
                sb.append(bridgeContext.getOwnerActivity());
                Log.d("setSession", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(params.getRootId()) && !TextUtils.isEmpty(params.getSessionId())) {
                    String key = params.getRootId();
                    Intrinsics.checkNotNullParameter(key, "key");
                    C988560bit c988560bit = C519301tU.LIZ.get(key);
                    if (c988560bit != null) {
                        if (!c988560bit.Yk1(new C988570biu(params.getSessionId()), params.getParentSessionId())) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "addSession failed", null, 4, null);
                        }
                        String key2 = params.getKey();
                        if (key2 != null) {
                            String type = params.getType();
                            if (type != null) {
                                SessionParamsType sessionParamsType = SessionParamsType.TRACK_PARAMS;
                                if (Intrinsics.areEqual(type, sessionParamsType.toString())) {
                                    c988560bit.fl1(params.getSessionId(), key2, params.getValue(), sessionParamsType);
                                } else {
                                    SessionParamsType sessionParamsType2 = SessionParamsType.SCHEMA_PARAMS;
                                    if (Intrinsics.areEqual(type, sessionParamsType2.toString())) {
                                        c988560bit.fl1(params.getSessionId(), key2, params.getValue(), sessionParamsType2);
                                    } else {
                                        SessionParamsType sessionParamsType3 = SessionParamsType.EXTRA_PARAMS;
                                        if (Intrinsics.areEqual(type, sessionParamsType3.toString())) {
                                            c988560bit.fl1(params.getSessionId(), key2, params.getValue(), sessionParamsType3);
                                        } else {
                                            c988560bit.fl1(params.getSessionId(), key2, params.getValue(), SessionParamsType.COMMON_PARAMS);
                                        }
                                    }
                                }
                            } else {
                                c988560bit.fl1(params.getSessionId(), key2, params.getValue(), SessionParamsType.COMMON_PARAMS);
                            }
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(params.getValue());
                                HashMap<String, Object> map = new HashMap<>();
                                map.putAll(C021S.LJIIJ(jSONObject));
                                String type2 = params.getType();
                                if (type2 != null) {
                                    SessionParamsType sessionParamsType4 = SessionParamsType.TRACK_PARAMS;
                                    if (Intrinsics.areEqual(type2, sessionParamsType4.toString())) {
                                        c988560bit.gl1(params.getSessionId(), map, sessionParamsType4);
                                    } else {
                                        SessionParamsType sessionParamsType5 = SessionParamsType.SCHEMA_PARAMS;
                                        if (Intrinsics.areEqual(type2, sessionParamsType5.toString())) {
                                            c988560bit.gl1(params.getSessionId(), map, sessionParamsType5);
                                        } else {
                                            SessionParamsType sessionParamsType6 = SessionParamsType.EXTRA_PARAMS;
                                            if (Intrinsics.areEqual(type2, sessionParamsType6.toString())) {
                                                c988560bit.gl1(params.getSessionId(), map, sessionParamsType6);
                                            } else {
                                                c988560bit.gl1(params.getSessionId(), map, SessionParamsType.COMMON_PARAMS);
                                            }
                                        }
                                    }
                                } else {
                                    c988560bit.gl1(params.getSessionId(), map, SessionParamsType.COMMON_PARAMS);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ses.br.set44", "h", "org/json/JSONException", ProfileManager.VERSION);
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "obj is invalid", null, 4, null);
                            }
                        }
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (TextUtils.isEmpty(params.getRootId())) {
                        str = "rootId";
                    } else {
                        str = "sessionId";
                    }
                    sb2.append(str);
                    sb2.append(" is null");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
                }
                callback.onSuccess(new InterfaceC506101rM() { // from class: X.01cb
                    public Number LIZ = 1;

                    @Override // X.InterfaceC506101rM
                    public final Number getCode() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return new HashMap();
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }

                    @Override // X.InterfaceC506101rM
                    public final void setCode(Number number) {
                        this.LIZ = number;
                    }
                }, "success");
            }
        };
    }
}
