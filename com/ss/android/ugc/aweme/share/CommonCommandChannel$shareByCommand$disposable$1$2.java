package com.ss.android.ugc.aweme.share;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public /* synthetic */ class CommonCommandChannel$shareByCommand$disposable$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public CommonCommandChannel$shareByCommand$disposable$1$2(Object obj) {
        super(0, obj, CommonCommandChannel.class, "onUserCancel", "onUserCancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((CommonCommandChannel) this.receiver).LJIILL();
    }
}
