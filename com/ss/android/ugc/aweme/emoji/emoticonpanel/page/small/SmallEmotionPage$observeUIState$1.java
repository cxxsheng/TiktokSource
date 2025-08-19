package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import X.C1739970vGq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmotionPage$observeUIState$1", f = "SmallEmotionPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class SmallEmotionPage$observeUIState$1 extends SuspendLambda implements Function2<C1739970vGq, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SmallEmotionPage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallEmotionPage$observeUIState$1(SmallEmotionPage smallEmotionPage, Continuation<? super SmallEmotionPage$observeUIState$1> continuation) {
        super(2, continuation);
        this.this$0 = smallEmotionPage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SmallEmotionPage$observeUIState$1 smallEmotionPage$observeUIState$1 = new SmallEmotionPage$observeUIState$1(this.this$0, continuation);
        smallEmotionPage$observeUIState$1.L$0 = obj;
        return smallEmotionPage$observeUIState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1739970vGq c1739970vGq, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1739970vGq, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1739970vGq c1739970vGq = (C1739970vGq) this.L$0;
            String strLJIILIIL = this.this$0.LJIILIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dataList-onEach ,data.size=");
            sb.append(c1739970vGq.LIZIZ.size());
            sb.append(",currentStatus=");
            sb.append(c1739970vGq.LIZ);
            IMLog.LIZIZ(strLJIILIIL, StringBuilderCache.release(sb));
            SmallEmotionPage smallEmotionPage = this.this$0;
            if (smallEmotionPage.LJ != null) {
                if (smallEmotionPage.LIZIZ.LJ && smallEmotionPage.LIZ.LJIILJJIL.getValue().booleanValue()) {
                    this.this$0.LJJ = true;
                } else {
                    this.this$0.LJJIIJ("observeUIState");
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
