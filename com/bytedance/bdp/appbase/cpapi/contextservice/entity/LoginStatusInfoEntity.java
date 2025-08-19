package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

/* loaded from: classes4.dex */
public final class LoginStatusInfoEntity {
    public static final Companion Companion = new Companion();
    public static final LoginStatusInfoEntity DEFAULT = new LoginStatusInfoEntity(false, false);
    public final boolean LIZ;
    public final boolean LIZIZ;

    public static final class Companion {
    }

    public final boolean getDependHostLogin() {
        return this.LIZ;
    }

    public final boolean getDependPlatformLogin() {
        return this.LIZIZ;
    }

    public LoginStatusInfoEntity(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
