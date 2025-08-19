package com.bytedance.timon.network.impl.v2.provider;

import X.AbstractC1242450iKO;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;

/* loaded from: classes21.dex */
public final class PrivacyExemptionProvider extends AbstractC1242450iKO {
    public static volatile PrivacyExemptionProvider LIZ;

    public static PrivacyExemptionProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (PrivacyExemptionProvider.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyExemptionProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "privacy_exemption";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014 A[PHI: r1
      0x0014: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:16:0x0029, B:8:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C1242550iKY<X.InterfaceC1242780iKv<?>> r5) {
        /*
            r4 = this;
            T r3 = r5.LIZ
            boolean r1 = r3 instanceof X.InterfaceC1242780iKv
            r0 = 0
            if (r1 != 0) goto L8
            r3 = r0
        L8:
            X.0iKA r3 = (X.InterfaceC1242310iKA) r3
            java.lang.String r2 = ""
            if (r3 == 0) goto L28
            java.lang.String r1 = r3.getHost()
            if (r1 == 0) goto L28
        L14:
            java.lang.String r0 = r3.getPath()
            if (r0 == 0) goto L1b
            r2 = r0
        L1b:
            java.util.Map r0 = r3.getRequestHeaders()
        L1f:
            boolean r0 = X.C21068087b.LIZ(r1, r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L28:
            r1 = r2
            if (r3 == 0) goto L1f
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.impl.v2.provider.PrivacyExemptionProvider.LIZIZ(X.0iKY):java.lang.Object");
    }
}
