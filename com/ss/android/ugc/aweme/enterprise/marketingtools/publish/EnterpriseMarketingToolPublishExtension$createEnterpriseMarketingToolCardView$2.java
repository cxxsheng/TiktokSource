package com.ss.android.ugc.aweme.enterprise.marketingtools.publish;

import X.C16ZF;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public final /* synthetic */ class EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$2 extends FunctionReferenceImpl implements Function1<List<? extends C16ZF>, Unit> {
    public EnterpriseMarketingToolPublishExtension$createEnterpriseMarketingToolCardView$2(Object obj) {
        super(1, obj, EnterpriseMarketingToolPublishExtension.class, "onCardSelectionChanged", "onCardSelectionChanged(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C16ZF> list) {
        invoke2((List<C16ZF>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C16ZF> list) {
        ((EnterpriseMarketingToolPublishExtension) this.receiver).LJ(list);
    }
}
