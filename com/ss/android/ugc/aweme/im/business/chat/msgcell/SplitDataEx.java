package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.C0MLS;
import X.C0MXR;
import X.C1702080uHj;
import X.C1702170uHs;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class SplitDataEx<T extends BaseContent> extends C0MXR<T> {
    public C1702080uHj LIZLLL;
    public final Lazy LJ;
    public CellInteract LJFF;

    public /* synthetic */ SplitDataEx() {
        throw null;
    }

    public int LJIIIIZZ() {
        return 0;
    }

    public final C1702170uHs LJII() {
        return (C1702170uHs) this.LJ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0MLS] */
    public final C0MLS LJFF(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new CellInteract(this) { // from class: X.0MLS
            public final /* synthetic */ SplitDataEx<BaseContent> P;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
            public final AbstractC1705740uNd LJIIJ() {
                return new C0MLT();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
            public final AbstractC1705730uNc LJIIJJI() {
                return new C1704110uL0();
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
            public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
                return new C1704980uMP<>(this.f1703O, this.P, this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f1703O, this);
                this.P = this;
            }
        };
    }

    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return LJFF(injectionAware);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDataEx(Message msg, T t2) {
        super(msg, t2);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(205));
    }
}
