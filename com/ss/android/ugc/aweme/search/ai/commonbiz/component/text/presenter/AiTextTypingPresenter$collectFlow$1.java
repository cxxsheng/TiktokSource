package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter;

import X.C0LPV;
import X.C0LPW;
import X.C0LPY;
import X.C0LPZ;
import X.C0LRB;
import X.C0LRQ;
import X.C1200500hEj;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextTypingPresenter$collectFlow$1", f = "AiTextTypingPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiTextTypingPresenter$collectFlow$1 extends SuspendLambda implements Function2<C0LPV, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AiTextTypingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextTypingPresenter$collectFlow$1(AiTextTypingPresenter aiTextTypingPresenter, Continuation<? super AiTextTypingPresenter$collectFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = aiTextTypingPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AiTextTypingPresenter$collectFlow$1 aiTextTypingPresenter$collectFlow$1 = new AiTextTypingPresenter$collectFlow$1(this.this$0, continuation);
        aiTextTypingPresenter$collectFlow$1.L$0 = obj;
        return aiTextTypingPresenter$collectFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0LPV c0lpv, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0lpv, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0LPV c0lpv = (C0LPV) this.L$0;
            if (c0lpv instanceof C0LPY) {
                C0LRQ c0lrq = this.this$0.LIZ;
                if (c0lrq != null) {
                    c0lrq.LLJJIJIIJIL();
                }
                C1200500hEj.LJII("AiTextTypingPresenter", "TypeWriterEvent.Start");
            } else if (c0lpv instanceof C0LRB) {
                C0LRB c0lrb = (C0LRB) c0lpv;
                this.this$0.LJ = c0lrb.LIZ.length();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TypeWriterEvent.Update sentContent:");
                sb.append(this.this$0.LIZLLL.length());
                sb.append(" content:");
                sb.append(c0lrb.LIZ.length());
                sb.append(" isEnd: ");
                sb.append(c0lrb.LIZIZ);
                sb.append(" delay:");
                sb.append(c0lrb.LIZJ);
                C1200500hEj.LJII("AiTextTypingPresenter", StringBuilderCache.release(sb));
                C0LRQ c0lrq2 = this.this$0.LIZ;
                if (c0lrq2 != null) {
                    c0lrq2.LLLLLLZ(c0lrb.LIZ, c0lrb.LIZIZ);
                }
                AiTextTypingPresenter aiTextTypingPresenter = this.this$0;
                if (!aiTextTypingPresenter.LJI) {
                    aiTextTypingPresenter.LIZIZ.invoke();
                }
            } else if (c0lpv instanceof C0LPW) {
                C0LRQ c0lrq3 = this.this$0.LIZ;
                if (c0lrq3 != null) {
                    c0lrq3.LJZI();
                }
                C1200500hEj.LJII("AiTextTypingPresenter", "TypeWriterEvent.End");
            } else if (c0lpv instanceof C0LPZ) {
                C0LRQ c0lrq4 = this.this$0.LIZ;
                if (c0lrq4 != null) {
                    c0lrq4.LJZI();
                }
                C1200500hEj.LJII("AiTextTypingPresenter", "TypeWriterEvent.Stop");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
