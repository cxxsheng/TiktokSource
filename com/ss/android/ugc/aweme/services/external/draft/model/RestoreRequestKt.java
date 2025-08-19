package com.ss.android.ugc.aweme.services.external.draft.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RestoreRequestKt {
    public static final RestoreRequest restore(Function1<? super RestoreRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        RestoreRequest restoreRequest = new RestoreRequest();
        block.invoke(restoreRequest);
        return restoreRequest;
    }
}
