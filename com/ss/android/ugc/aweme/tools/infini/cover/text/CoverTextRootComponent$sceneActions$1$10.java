package com.ss.android.ugc.aweme.tools.infini.cover.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CoverTextRootComponent$sceneActions$1$10(Object obj) {
        super(1, obj, CoverTextRootComponent.class, "refreshCurrentInputString", "refreshCurrentInputString(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((CoverTextRootComponent) this.receiver).z = str;
    }
}
