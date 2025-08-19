package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailEditUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<ChapterDetail, Unit> {
    public ChapterDetailEditUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, ChapterDetailEditUIComponent.class, "deleteKnowledge", "deleteKnowledge(Lcom/ss/ugc/aweme/creative/ChapterDetail;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ChapterDetail chapterDetail) {
        invoke2(chapterDetail);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ChapterDetail chapterDetail) {
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        ChapterDetailEditUIComponent chapterDetailEditUIComponent = (ChapterDetailEditUIComponent) this.receiver;
        if (chapterDetail == null) {
            chapterDetailEditUIComponent.getClass();
            return;
        }
        int iIndexOf = ((ArrayList) chapterDetailEditUIComponent.t0().g).indexOf(chapterDetail);
        IChapterEditData iChapterEditData = (IChapterEditData) chapterDetailEditUIComponent.h.getValue(chapterDetailEditUIComponent, ChapterDetailEditUIComponent.l[5]);
        String aid = null;
        if ((iChapterEditData instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditData) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
            aid = chapterReeditData.getAid();
        }
        chapterDetailEditUIComponent.u0().LJIJJLI(iIndexOf, ((ArrayList) chapterDetailEditUIComponent.t0().g).size(), aid);
    }
}
