package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.XPayCodePayBaseMethod;

/* loaded from: classes26.dex */
public final class XPaySkmVoiceBroadcastSwitchMethod extends XPayCodePayBaseMethod {
    public final String h = "ttcjpay.skmVoiceBroadcastSwitch";

    static {
        new Companion(0);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.XPayCodePayBaseMethod
    public final boolean LIZLLL() {
        return true;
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
