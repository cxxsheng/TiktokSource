package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailProgressUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public ChapterDetailProgressUIComponent$sceneActions$1$4(Object obj) {
        super(0, obj, ChapterDetailProgressUIComponent.class, "onBeginDrag", "onBeginDrag()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ChapterDetailProgressUIComponent chapterDetailProgressUIComponent = (ChapterDetailProgressUIComponent) this.receiver;
        chapterDetailProgressUIComponent.s0().r = true;
        chapterDetailProgressUIComponent.s0().h.pause();
    }
}
