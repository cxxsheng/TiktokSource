package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.XPayCodePayBaseMethod;

/* loaded from: classes26.dex */
public final class XPaySkmGetPayeeCodeInfoMethod extends XPayCodePayBaseMethod {
    public final String h = "ttcjpay.skmGetPayeeCodeInfo";

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }
}
