package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.InterfaceC1897890zNY;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailProgressUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC1897890zNY, Unit> {
    public ChapterDetailProgressUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ChapterDetailProgressUIComponent.class, "initChapterListener", "initChapterListener(Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager$IOnChapterUpdateListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1897890zNY interfaceC1897890zNY) {
        invoke2(interfaceC1897890zNY);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1897890zNY p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ChapterDetailProgressUIComponent) this.receiver).s0().LIZIZ(p0);
    }
}
