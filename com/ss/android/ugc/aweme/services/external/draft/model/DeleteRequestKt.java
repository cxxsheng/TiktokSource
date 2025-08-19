package com.ss.android.ugc.aweme.services.external.draft.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DeleteRequestKt {
    public static final DeleteRequest delete(Function1<? super DeleteRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DeleteRequest deleteRequest = new DeleteRequest();
        block.invoke(deleteRequest);
        return deleteRequest;
    }
}
