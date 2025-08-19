package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class OfgToken {
    public final ClientKey clientKey;

    public final ClientKey getClientKey() {
        return this.clientKey;
    }

    public boolean isValid() {
        ClientKey clientKey = this.clientKey;
        if (clientKey != ClientKey.MicroGame && clientKey != ClientKey.MicroApp) {
            return true;
        }
        return false;
    }

    public OfgToken(ClientKey clientKey) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        this.clientKey = clientKey;
    }
}
