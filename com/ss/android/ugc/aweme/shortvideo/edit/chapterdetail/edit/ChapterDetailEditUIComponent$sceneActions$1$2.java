package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1897580zN3;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailEditUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<ChapterDetail, Unit> {
    public ChapterDetailEditUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, ChapterDetailEditUIComponent.class, "onModifyDetail", "onModifyDetail(Lcom/ss/ugc/aweme/creative/ChapterDetail;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ChapterDetail chapterDetail) {
        invoke2(chapterDetail);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ChapterDetail p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChapterDetailEditUIComponent chapterDetailEditUIComponent = (ChapterDetailEditUIComponent) this.receiver;
        if (chapterDetailEditUIComponent.i) {
            chapterDetailEditUIComponent.t0().LJIIL(p0, true);
        } else {
            ((C1897580zN3) chapterDetailEditUIComponent.d.getValue(chapterDetailEditUIComponent, ChapterDetailEditUIComponent.l[2])).LIZLLL.LIZIZ(R.string.__res_0x7f1111db);
            chapterDetailEditUIComponent.t0().LJIJ(p0);
        }
    }
}
