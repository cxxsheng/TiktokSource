package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailProgressUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<ChapterDetail, Unit> {
    public ChapterDetailProgressUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, ChapterDetailProgressUIComponent.class, "onUpdateChapter", "onUpdateChapter(Lcom/ss/ugc/aweme/creative/ChapterDetail;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ChapterDetail chapterDetail) {
        invoke2(chapterDetail);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ChapterDetail p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ChapterDetailProgressUIComponent) this.receiver).s0().LJIJ(p0);
    }
}
