package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes11.dex */
public /* synthetic */ class DanJXVerticalViewPresenter$onBind$1$inputFragment$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public DanJXVerticalViewPresenter$onBind$1$inputFragment$1$2(Object obj) {
        super(1, obj, KMutableProperty0.class, "set", "set(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((KMutableProperty0) this.receiver).set(p0);
    }
}
