package com.bytedance.bdp.app.miniapp.se.account;

/* loaded from: classes4.dex */
public final class PrivacyAuthDenyError extends GetIdentityInfoError {
    public static final PrivacyAuthDenyError INSTANCE = new PrivacyAuthDenyError();

    public PrivacyAuthDenyError() {
        super("privacy auth deny");
    }
}
