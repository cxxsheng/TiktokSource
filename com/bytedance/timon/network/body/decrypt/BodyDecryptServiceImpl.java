package com.bytedance.timon.network.body.decrypt;

import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.google.gson.JsonObject;

/* loaded from: classes21.dex */
public final class BodyDecryptServiceImpl implements INetworkComplianceApiService {
    public static final JsonObject LIZ;
    public static volatile BodyDecryptServiceImpl LIZIZ;

    public static BodyDecryptServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (BodyDecryptServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BodyDecryptServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_network_downlink_encryption";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
    }

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enable", Boolean.TRUE);
        jsonObject.addProperty("zdp_init_strategy", (Number) 0);
        jsonObject.addProperty("sample_rate", (Number) 1);
        LIZ = jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            r5 = this;
            com.bytedance.timon.network.api.NetworkComplianceBusinessService r4 = com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl.LIZ()
            java.lang.String r0 = "timon_network_downlink_encryption"
            com.google.gson.JsonObject r3 = r4.LJJIIJ(r0)
            r2 = 1
            if (r3 == 0) goto L64
            java.util.Set r1 = r3.keySet()
            java.lang.String r0 = "config.keySet()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L64
            com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ(r3)
        L21:
            com.bytedance.timon.network.body.decrypt.consumer.BodyDecryptResponseConsume r0 = new com.bytedance.timon.network.body.decrypt.consumer.BodyDecryptResponseConsume
            r0.<init>()
            r4.LJJIJIL(r0)
            X.0iLf r0 = new X.0iLf
            r0.<init>()
            r4.LJJIJIL(r0)
            X.0iLh r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZIZ
            if (r0 == 0) goto L6c
            int r1 = r0.LJII()
            if (r1 == r2) goto L6c
            r0 = 2
            if (r1 != r0) goto L60
            X.0iLh r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZIZ
            if (r0 == 0) goto L61
            long r3 = r0.LJI()
        L46:
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
            r0 = 299(0x12b, float:4.19E-43)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r2 = kotlin.jvm.internal.AFLambdaS325S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS325S0000000_27 r2 = (kotlin.jvm.internal.AFLambdaS325S0000000_27) r2
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZJ
            java.lang.Object r1 = r0.getValue()
            android.os.Handler r1 = (android.os.Handler) r1
            X.0Wei r0 = new X.0Wei
            r0.<init>(r2)
            r1.postDelayed(r0, r3)
        L60:
            return
        L61:
            r3 = 5000(0x1388, double:2.4703E-320)
            goto L46
        L64:
            kotlin.Lazy r0 = com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ
            com.google.gson.JsonObject r0 = com.bytedance.timon.network.body.decrypt.BodyDecryptServiceImpl.LIZ
            com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager.LIZ(r0)
            goto L21
        L6c:
            com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager.LIZLLL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.body.decrypt.BodyDecryptServiceImpl.init():void");
    }
}
