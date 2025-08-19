package com.bytedance.ies.ugc.aweme.classroom.homework.fragment;

import X.AbstractC1831780xev;
import X.C1831660xej;
import X.C1831700xen;
import X.C1831720xep;
import com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel.PaperEditVM;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class PaperEditFragment$mediaAdapter$2$2 extends FunctionReferenceImpl implements Function1<C1831660xej, Unit> {
    public PaperEditFragment$mediaAdapter$2$2(Object obj) {
        super(1, obj, PaperEditVM.class, "handleMediaDelete", "handleMediaDelete(Lcom/bytedance/ies/ugc/aweme/classroom/homework/model/MediaInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1831660xej c1831660xej) {
        invoke2(c1831660xej);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1831660xej p0) {
        List<C1831660xej> list;
        Intrinsics.checkNotNullParameter(p0, "p0");
        PaperEditVM paperEditVM = (PaperEditVM) this.receiver;
        paperEditVM.getClass();
        C1831700xen value = paperEditVM.e.getValue();
        if (value != null) {
            list = value.LIZ;
        } else {
            list = null;
        }
        if (TypeIntrinsics.isMutableList(list) && list != null) {
            Integer numValueOf = Integer.valueOf(list.indexOf(p0));
            if (numValueOf.intValue() >= 0) {
                int iIntValue = numValueOf.intValue();
                list.remove(iIntValue);
                paperEditVM.e.setValue(new C1831700xen(list, new C1831720xep(iIntValue)));
                AbstractC1831780xev<?> abstractC1831780xev = p0.LIZJ;
                if (abstractC1831780xev != null) {
                    abstractC1831780xev.LIZIZ();
                    abstractC1831780xev.LIZ();
                }
                p0.LIZJ = null;
            }
        }
    }
}
