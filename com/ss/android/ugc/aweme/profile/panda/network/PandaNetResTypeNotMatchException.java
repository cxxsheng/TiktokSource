package com.ss.android.ugc.aweme.profile.panda.network;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PandaNetResTypeNotMatchException extends IPandaNetResult {
    public PandaNetResTypeNotMatchException() {
        this("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaNetResTypeNotMatchException(String msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
