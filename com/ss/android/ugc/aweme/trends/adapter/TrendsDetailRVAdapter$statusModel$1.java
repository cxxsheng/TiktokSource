package com.ss.android.ugc.aweme.trends.adapter;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class TrendsDetailRVAdapter$statusModel$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public TrendsDetailRVAdapter$statusModel$1(Object obj) {
        super(0, obj, List.class, "isEmpty", "isEmpty()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((List) this.receiver).isEmpty());
    }
}
