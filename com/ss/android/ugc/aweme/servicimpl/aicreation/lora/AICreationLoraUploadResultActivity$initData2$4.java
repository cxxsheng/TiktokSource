package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final /* synthetic */ class AICreationLoraUploadResultActivity$initData2$4 extends FunctionReferenceImpl implements Function1<AICreationLoraImageCheckResult, Unit> {
    public AICreationLoraUploadResultActivity$initData2$4(Object obj) {
        super(1, obj, AICreationLoraUploadResultActivity.class, "onItemRemoved", "onItemRemoved(Lcom/ss/android/ugc/aweme/aicreation/lora/AICreationLoraImageCheckResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AICreationLoraImageCheckResult aICreationLoraImageCheckResult) throws Resources.NotFoundException {
        invoke2(aICreationLoraImageCheckResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AICreationLoraImageCheckResult p0) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AICreationLoraUploadResultActivity) this.receiver).Z3(p0);
    }
}
