package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailEditUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ChapterDetailEditUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ChapterDetailEditUIComponent.class, "onModifyAbstract", "onModifyAbstract(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChapterDetailEditUIComponent chapterDetailEditUIComponent = (ChapterDetailEditUIComponent) this.receiver;
        chapterDetailEditUIComponent.t0().LJIJJLI(p0);
        chapterDetailEditUIComponent.u0().LJIJJ(chapterDetailEditUIComponent.t0().LJIILLIIL(), p0);
    }
}
