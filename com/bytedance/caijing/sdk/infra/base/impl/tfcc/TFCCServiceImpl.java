package com.bytedance.caijing.sdk.infra.base.impl.tfcc;

import com.bdcaijing.tfccsmsdk.Tfcc;
import com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TFCCServiceImpl implements TFCCService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService
    public final Object createTFCC() {
        return new Tfcc();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService
    public final String encryptWithSM(String publicKey, String str, int[] iArr) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return new Tfcc().LIZIZ(publicKey, str, iArr);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService
    public final String decryptWithSM(Object tfcc, String publicKey, String str, int[] iArr) {
        Intrinsics.checkNotNullParameter(tfcc, "tfcc");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return ((Tfcc) tfcc).LIZ(publicKey, str, iArr);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.tfcc.TFCCService
    public final String encryptWithSM(Object tfcc, String publicKey, String str, int[] iArr) {
        Intrinsics.checkNotNullParameter(tfcc, "tfcc");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return ((Tfcc) tfcc).LIZIZ(publicKey, str, iArr);
    }
}
