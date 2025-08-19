package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SuspendEvent extends NotThrowException {
    public final PuppetValue<?> puppetValue;

    public final PuppetValue<?> getPuppetValue() {
        return this.puppetValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendEvent(PuppetValue<?> puppetValue) {
        super("suspend");
        Intrinsics.checkNotNullParameter(puppetValue, "puppetValue");
        this.puppetValue = puppetValue;
    }
}
