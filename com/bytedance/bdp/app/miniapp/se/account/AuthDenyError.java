package com.bytedance.bdp.app.miniapp.se.account;

/* loaded from: classes4.dex */
public final class AuthDenyError extends GetIdentityInfoError {
    public static final AuthDenyError INSTANCE = new AuthDenyError();

    public AuthDenyError() {
        super("auth deny");
    }
}
