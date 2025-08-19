package com.bytedance.timon.network.body.decrypt.consumer;

import X.C1243270iLi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager;
import com.bytedance.timon.network.body.decrypt.exception.TimonDecryptFailedError;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class BodyDecryptResponseConsume implements INetworkComplianceApi {
    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final String name() {
        return "body_decrypt_response_consume";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Type LIZ() {
        return INetworkComplianceApi.Type.RESPONSE_FUSE;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Priority priority() {
        return INetworkComplianceApi.Priority.HIGH;
    }

    public static void LIZLLL(C1243270iLi c1243270iLi) {
        if (!DownLinkEncryptionConfigManager.LIZJ()) {
            return;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(c1243270iLi, 99));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e0  */
    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1243010iLI LIZIZ(X.C1242280iK7 r37) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.body.decrypt.consumer.BodyDecryptResponseConsume.LIZIZ(X.0iK7):X.0iLI");
    }

    public static void LIZJ(String str, C1243270iLi c1243270iLi) {
        if (str.length() > 0) {
            c1243270iLi.LJII(0L);
            c1243270iLi.LJIIIZ(str);
            c1243270iLi.LIZLLL(String.valueOf(-11004));
            LIZLLL(c1243270iLi);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg:timon decrypt failed because of ");
            sb.append(str);
            sb.append(", error_code:-11004");
            throw new TimonDecryptFailedError(StringBuilderCache.release(sb));
        }
    }
}
