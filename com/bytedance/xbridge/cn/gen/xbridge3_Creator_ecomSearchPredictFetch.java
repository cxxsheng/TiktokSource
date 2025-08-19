package com.bytedance.xbridge.cn.gen;

import X.C0K8I;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes20.dex */
public class xbridge3_Creator_ecomSearchPredictFetch {
    public static IDLXBridgeMethod create() {
        return new C0K8I() { // from class: X.0gff
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x00b6 A[PHI: r12
              0x00b6: PHI (r12v5 java.lang.String) = (r12v0 java.lang.String), (r12v6 java.lang.String) binds: [B:40:0x00b4, B:38:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00be A[PHI: r12
              0x00be: PHI (r12v4 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:40:0x00b4, B:42:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00db A[PHI: r1
              0x00db: PHI (r1v265 java.lang.String) = (r1v2 java.lang.String), (r1v266 java.lang.String) binds: [B:53:0x00d9, B:51:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00e3 A[PHI: r1
              0x00e3: PHI (r1v264 java.lang.String) = (r1v2 java.lang.String), (r1v265 java.lang.String) binds: [B:53:0x00d9, B:55:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00e7 A[PHI: r1 r6
              0x00e7: PHI (r1v3 java.lang.String) = (r1v264 java.lang.String), (r1v265 java.lang.String) binds: [B:57:0x00e5, B:55:0x00e1] A[DONT_GENERATE, DONT_INLINE]
              0x00e7: PHI (r6v0 java.lang.String) = (r6v9 java.lang.String), (r6v10 java.lang.String) binds: [B:57:0x00e5, B:55:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00ef A[PHI: r1 r6
              0x00ef: PHI (r1v263 java.lang.String) = (r1v3 java.lang.String), (r1v264 java.lang.String) binds: [B:59:0x00ed, B:57:0x00e5] A[DONT_GENERATE, DONT_INLINE]
              0x00ef: PHI (r6v8 java.lang.String) = (r6v0 java.lang.String), (r6v9 java.lang.String) binds: [B:59:0x00ed, B:57:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[PHI: r1 r5 r6
              0x00f2: PHI (r1v262 java.lang.String) = (r1v3 java.lang.String), (r1v263 java.lang.String) binds: [B:59:0x00ed, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]
              0x00f2: PHI (r5v9 java.lang.String) = (r5v0 java.lang.String), (r5v10 java.lang.String) binds: [B:59:0x00ed, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]
              0x00f2: PHI (r6v7 java.lang.String) = (r6v0 java.lang.String), (r6v8 java.lang.String) binds: [B:59:0x00ed, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[PHI: r1 r5 r6
              0x00fa: PHI (r1v4 java.lang.String) = (r1v262 java.lang.String), (r1v263 java.lang.String) binds: [B:63:0x00f8, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]
              0x00fa: PHI (r5v1 java.lang.String) = (r5v9 java.lang.String), (r5v10 java.lang.String) binds: [B:63:0x00f8, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]
              0x00fa: PHI (r6v1 java.lang.String) = (r6v7 java.lang.String), (r6v8 java.lang.String) binds: [B:63:0x00f8, B:61:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x00fd A[PHI: r1 r4 r5 r6
              0x00fd: PHI (r1v261 java.lang.String) = (r1v4 java.lang.String), (r1v262 java.lang.String) binds: [B:65:0x00fb, B:63:0x00f8] A[DONT_GENERATE, DONT_INLINE]
              0x00fd: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:65:0x00fb, B:63:0x00f8] A[DONT_GENERATE, DONT_INLINE]
              0x00fd: PHI (r5v8 java.lang.String) = (r5v1 java.lang.String), (r5v9 java.lang.String) binds: [B:65:0x00fb, B:63:0x00f8] A[DONT_GENERATE, DONT_INLINE]
              0x00fd: PHI (r6v6 java.lang.String) = (r6v1 java.lang.String), (r6v7 java.lang.String) binds: [B:65:0x00fb, B:63:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0105 A[PHI: r1 r4 r5 r6
              0x0105: PHI (r1v260 java.lang.String) = (r1v4 java.lang.String), (r1v261 java.lang.String) binds: [B:65:0x00fb, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0105: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:65:0x00fb, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0105: PHI (r5v7 java.lang.String) = (r5v1 java.lang.String), (r5v8 java.lang.String) binds: [B:65:0x00fb, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0105: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:65:0x00fb, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0108 A[PHI: r1 r3 r4 r5 r6
              0x0108: PHI (r1v5 java.lang.String) = (r1v260 java.lang.String), (r1v261 java.lang.String) binds: [B:69:0x0106, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0108: PHI (r3v1 java.lang.String) = (r3v6 java.lang.String), (r3v7 java.lang.String) binds: [B:69:0x0106, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0108: PHI (r4v1 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:69:0x0106, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0108: PHI (r5v2 java.lang.String) = (r5v7 java.lang.String), (r5v8 java.lang.String) binds: [B:69:0x0106, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]
              0x0108: PHI (r6v2 java.lang.String) = (r6v5 java.lang.String), (r6v6 java.lang.String) binds: [B:69:0x0106, B:67:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0110 A[PHI: r1 r3 r4 r5 r6
              0x0110: PHI (r1v259 java.lang.String) = (r1v5 java.lang.String), (r1v260 java.lang.String) binds: [B:71:0x010e, B:69:0x0106] A[DONT_GENERATE, DONT_INLINE]
              0x0110: PHI (r3v5 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:71:0x010e, B:69:0x0106] A[DONT_GENERATE, DONT_INLINE]
              0x0110: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:71:0x010e, B:69:0x0106] A[DONT_GENERATE, DONT_INLINE]
              0x0110: PHI (r5v6 java.lang.String) = (r5v2 java.lang.String), (r5v7 java.lang.String) binds: [B:71:0x010e, B:69:0x0106] A[DONT_GENERATE, DONT_INLINE]
              0x0110: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:71:0x010e, B:69:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r172, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r173, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r174) {
                /*
                    Method dump skipped, instructions count: 2517
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1178760gff.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
