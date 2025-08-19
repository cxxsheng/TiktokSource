package com.bytedance.ies.ugc.aweme.classroom.homework.fragment;

import X.C1831660xej;
import com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel.PaperEditVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class PaperEditFragment$mediaAdapter$2$1 extends FunctionReferenceImpl implements Function1<C1831660xej, Unit> {
    public PaperEditFragment$mediaAdapter$2$1(Object obj) {
        super(1, obj, PaperEditVM.class, "handleMediaReUpload", "handleMediaReUpload(Lcom/bytedance/ies/ugc/aweme/classroom/homework/model/MediaInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1831660xej c1831660xej) {
        invoke2(c1831660xej);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1831660xej p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PaperEditVM paperEditVM = (PaperEditVM) this.receiver;
        paperEditVM.getClass();
        paperEditVM.cl1(p0, true);
    }
}
