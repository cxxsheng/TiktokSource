package com.bytedance.xbridge.cn.gen;

import X.AbstractC1507210pDQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_sendPoiLog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1507210pDQ() { // from class: X.0pDS
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            public final JSONObject LIZJ(Map<String, ? extends Object> map) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    try {
                        Object value = entry.getValue();
                        if (value instanceof Long) {
                            jSONObject.put(key, ((Number) value).longValue());
                        } else if (value instanceof Float) {
                            jSONObject.put(key, ((Number) value).floatValue());
                        } else if (value instanceof Integer) {
                            jSONObject.put(key, ((Number) value).intValue());
                        } else if (value instanceof Double) {
                            jSONObject.put(key, ((Number) value).doubleValue());
                        } else if (value instanceof String) {
                            jSONObject.put(key, value);
                        } else if (value instanceof Boolean) {
                            jSONObject.put(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof JSONObject) {
                            jSONObject.put(key, value);
                        } else if (value instanceof JSONArray) {
                            jSONObject.put(key, value);
                        } else if (value instanceof Map) {
                            jSONObject.put(key, LIZJ((Map) value));
                        } else if (value instanceof List) {
                            ConvertUtils.INSTANCE.getClass();
                            jSONObject.put(key, ConvertUtils.LIZIZ(0, (List) value));
                        } else if (value == null) {
                            jSONObject.put(key, JSONObject.NULL);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob.ev.br.xse1", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
                return jSONObject;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0224 A[LOOP:1: B:130:0x021e->B:132:0x0224, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0235  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e4 A[PHI: r7 r10
              0x00e4: PHI (r7v3 java.lang.String) = (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:49:0x00e2, B:47:0x00dc] A[DONT_GENERATE, DONT_INLINE]
              0x00e4: PHI (r10v3 com.bytedance.android.btm.api.model.BtmItem) = (r10v4 com.bytedance.android.btm.api.model.BtmItem), (r10v5 com.bytedance.android.btm.api.model.BtmItem) binds: [B:49:0x00e2, B:47:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:71:0x012b A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:26:0x008a, B:29:0x0098, B:31:0x009e, B:33:0x00a4, B:34:0x00a8, B:36:0x00ae, B:38:0x00c3, B:46:0x00d6, B:48:0x00de, B:69:0x0121, B:71:0x012b, B:73:0x0131, B:74:0x0135, B:76:0x0141, B:78:0x0147, B:84:0x0158, B:85:0x015b, B:86:0x0163, B:88:0x0169, B:51:0x00e6, B:53:0x00ec, B:55:0x00f0, B:57:0x00f6, B:59:0x00fc, B:60:0x0102, B:65:0x0113, B:67:0x0119, B:68:0x011b, B:106:0x01bf, B:107:0x01c1, B:39:0x00c8, B:89:0x017d, B:91:0x0183, B:92:0x0189, B:98:0x0195, B:100:0x019b, B:101:0x01a3, B:103:0x01a9, B:105:0x01b5), top: B:136:0x008a }] */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0141 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:26:0x008a, B:29:0x0098, B:31:0x009e, B:33:0x00a4, B:34:0x00a8, B:36:0x00ae, B:38:0x00c3, B:46:0x00d6, B:48:0x00de, B:69:0x0121, B:71:0x012b, B:73:0x0131, B:74:0x0135, B:76:0x0141, B:78:0x0147, B:84:0x0158, B:85:0x015b, B:86:0x0163, B:88:0x0169, B:51:0x00e6, B:53:0x00ec, B:55:0x00f0, B:57:0x00f6, B:59:0x00fc, B:60:0x0102, B:65:0x0113, B:67:0x0119, B:68:0x011b, B:106:0x01bf, B:107:0x01c1, B:39:0x00c8, B:89:0x017d, B:91:0x0183, B:92:0x0189, B:98:0x0195, B:100:0x019b, B:101:0x01a3, B:103:0x01a9, B:105:0x01b5), top: B:136:0x008a }] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0169 A[Catch: all -> 0x01c5, LOOP:0: B:86:0x0163->B:88:0x0169, LOOP_END, TryCatch #0 {all -> 0x01c5, blocks: (B:26:0x008a, B:29:0x0098, B:31:0x009e, B:33:0x00a4, B:34:0x00a8, B:36:0x00ae, B:38:0x00c3, B:46:0x00d6, B:48:0x00de, B:69:0x0121, B:71:0x012b, B:73:0x0131, B:74:0x0135, B:76:0x0141, B:78:0x0147, B:84:0x0158, B:85:0x015b, B:86:0x0163, B:88:0x0169, B:51:0x00e6, B:53:0x00ec, B:55:0x00f0, B:57:0x00f6, B:59:0x00fc, B:60:0x0102, B:65:0x0113, B:67:0x0119, B:68:0x011b, B:106:0x01bf, B:107:0x01c1, B:39:0x00c8, B:89:0x017d, B:91:0x0183, B:92:0x0189, B:98:0x0195, B:100:0x019b, B:101:0x01a3, B:103:0x01a9, B:105:0x01b5), top: B:136:0x008a }] */
            /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r3v16 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v6 */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r20, com.bytedance.ies.xbridge.model.idl.CompletionBlock r21, com.bytedance.ies.xbridge.XBridgePlatformType r22) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 582
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1507230pDS.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
