package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import X.C1739830vGc;
import X.C1740530vHk;
import X.C2259671DPu;
import X.C2259681DPv;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSmallEmojiRecentUseOpt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallPageVM$observeRecentData$1", f = "SmallPageVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class SmallPageVM$observeRecentData$1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SmallPageVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallPageVM$observeRecentData$1(SmallPageVM smallPageVM, Continuation<? super SmallPageVM$observeRecentData$1> continuation) {
        super(2, continuation);
        this.this$0 = smallPageVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmallPageVM$observeRecentData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
        return invoke2((List<String>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2259671DPu c2259671DPu;
        C2259681DPv c2259681DPv;
        int iLJIILLIIL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.this$0.LJFF.getValue().LIZ, C1740530vHk.LIZ)) {
                this.this$0.LJIILJJIL("recent_changed", null);
                C1739830vGc c1739830vGc = (C1739830vGc) this.this$0.LJIILLIIL.getValue();
                if (c1739830vGc != null && (c2259671DPu = c1739830vGc.C) != null && (c2259681DPv = c2259671DPu.f) != null) {
                    if (ABIMSmallEmojiRecentUseOpt.LIZ()) {
                        iLJIILLIIL = c1739830vGc.z.LJIILLIIL() + 1;
                    } else {
                        iLJIILLIIL = 2;
                    }
                    c2259681DPv.LIZLLL = iLJIILLIIL;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
