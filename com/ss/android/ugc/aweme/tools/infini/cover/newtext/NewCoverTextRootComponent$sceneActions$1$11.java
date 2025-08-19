package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public NewCoverTextRootComponent$sceneActions$1$11(Object obj) {
        super(1, obj, NewCoverTextRootComponent.class, "refreshCurrentInputString", "refreshCurrentInputString(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((NewCoverTextRootComponent) this.receiver).G = str;
    }
}
