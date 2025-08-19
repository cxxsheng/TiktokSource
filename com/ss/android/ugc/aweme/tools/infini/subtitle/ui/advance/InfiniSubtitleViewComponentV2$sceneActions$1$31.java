package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.C719490S4a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$31 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$31(Object obj) {
        super(1, obj, C719490S4a.class, "cleanVEBufferById", "cleanVEBufferById(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        C719490S4a c719490S4a = (C719490S4a) this.receiver;
        if (str == null) {
            c719490S4a.getClass();
        } else {
            c719490S4a.LJFF().LIZ(str);
            c719490S4a.LJFF().LJII();
        }
    }
}
