package com.ss.android.ugc.aweme.setting;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UserSettingsDowngradeException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSettingsDowngradeException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
