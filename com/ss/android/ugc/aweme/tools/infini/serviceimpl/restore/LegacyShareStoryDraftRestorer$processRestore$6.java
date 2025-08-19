package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class LegacyShareStoryDraftRestorer$processRestore$6 extends FunctionReferenceImpl implements Function1<InfiniAutoEnhanceInfo, Unit> {
    public LegacyShareStoryDraftRestorer$processRestore$6(Object obj) {
        super(1, obj, InfiniAutoEnhanceInfo.class, "update", "update(Lcom/ss/android/ugc/aweme/shortvideo/infini/enhancehdr/InfiniAutoEnhanceInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InfiniAutoEnhanceInfo infiniAutoEnhanceInfo) {
        invoke2(infiniAutoEnhanceInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InfiniAutoEnhanceInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniAutoEnhanceInfo) this.receiver).update(p0);
    }
}
