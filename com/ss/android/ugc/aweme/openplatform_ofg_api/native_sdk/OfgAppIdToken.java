package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OfgAppIdToken extends OfgToken {
    public final String appId;

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken
    public boolean isValid() {
        return true;
    }

    public final String getAppId() {
        return this.appId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfgAppIdToken(ClientKey clientKey, String str) {
        super(clientKey);
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        this.appId = str;
    }
}
