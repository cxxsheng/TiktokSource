package com.bytedance.bdp.app.miniapp.se.account;

/* loaded from: classes4.dex */
public final class NameOrCodeEmptyError extends GetIdentityInfoError {
    public static final NameOrCodeEmptyError INSTANCE = new NameOrCodeEmptyError();

    public NameOrCodeEmptyError() {
        super("name or code is empty");
    }
}
