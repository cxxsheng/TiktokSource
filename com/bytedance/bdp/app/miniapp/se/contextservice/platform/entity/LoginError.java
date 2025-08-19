package com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class LoginError {
    public static final /* synthetic */ LoginError[] $VALUES;
    public static final LoginError USER_NETWORK_ERROR;

    public static LoginError valueOf(String str) {
        return (LoginError) Enum.valueOf(LoginError.class, str);
    }

    public static LoginError[] values() {
        return (LoginError[]) $VALUES.clone();
    }

    static {
        LoginError loginError = new LoginError();
        USER_NETWORK_ERROR = loginError;
        $VALUES = new LoginError[]{loginError};
    }
}
