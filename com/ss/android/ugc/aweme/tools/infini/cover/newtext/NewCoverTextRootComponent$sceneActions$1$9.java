package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function4<String, String, Integer, Integer, Unit> {
    public NewCoverTextRootComponent$sceneActions$1$9(Object obj) {
        super(4, obj, NewCoverTextRootComponent.class, "refreshTextTemplate", "refreshTextTemplate(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Integer num, Integer num2) {
        invoke2(str, str2, num, num2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((NewCoverTextRootComponent) this.receiver).Q0(num, num2, p0, p1);
    }
}
