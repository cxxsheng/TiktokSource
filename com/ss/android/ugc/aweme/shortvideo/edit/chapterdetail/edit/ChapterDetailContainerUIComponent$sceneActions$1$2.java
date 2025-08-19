package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C548050LUq;
import X.InterfaceC1897660zNB;
import X.InterfaceC763980TrF;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailContainerUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ChapterDetailContainerUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, ChapterDetailContainerUIComponent.class, "onConfirmClick", "onConfirmClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ChapterDetailContainerUIComponent chapterDetailContainerUIComponent = (ChapterDetailContainerUIComponent) this.receiver;
        if (chapterDetailContainerUIComponent.t0().LIZJ) {
            ((InterfaceC1897660zNB) chapterDetailContainerUIComponent.h.getValue(chapterDetailContainerUIComponent, ChapterDetailContainerUIComponent.r[4])).Qa();
            return;
        }
        ((InterfaceC763980TrF) chapterDetailContainerUIComponent.g.getValue(chapterDetailContainerUIComponent, ChapterDetailContainerUIComponent.r[3])).LLLIIIL();
        if (!SyncSmartChapterNonBlockExperiment.LIZJ()) {
            return;
        }
        C548050LUq c548050LUq = GenerateSmartChapterWithFlowHelper.LJJIIJ;
        C548050LUq.LIZ();
    }
}
