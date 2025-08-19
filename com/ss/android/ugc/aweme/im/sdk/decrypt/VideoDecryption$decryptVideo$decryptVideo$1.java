package com.ss.android.ugc.aweme.im.sdk.decrypt;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class VideoDecryption$decryptVideo$decryptVideo$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Function1<Pair<Boolean, String>, Unit> $onComplete;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoDecryption$decryptVideo$decryptVideo$1(Function1<? super Pair<Boolean, String>, Unit> function1) {
        super(0);
        this.$onComplete = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        this.$onComplete.invoke(new Pair<>(Boolean.TRUE, ""));
        return Unit.INSTANCE;
    }
}
