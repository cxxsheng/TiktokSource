package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.fkm;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.XPayCodePayBaseMethod;

/* loaded from: classes26.dex */
public final class XPaySecurityLockSwitchMethod extends XPayCodePayBaseMethod {
    public final String h = "ttcjpay.securityLockSwitch";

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
