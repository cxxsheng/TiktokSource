package com.tt.miniapp.signature;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSignatureRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SignatureRequester extends AbsSignatureRequest {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
