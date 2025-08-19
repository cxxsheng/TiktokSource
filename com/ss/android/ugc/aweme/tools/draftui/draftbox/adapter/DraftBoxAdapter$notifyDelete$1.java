package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter;

import X.C425840Gg7;
import X.InterfaceC415830GCc;
import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.DraftBoxAdapter$notifyDelete$1", f = "DraftBoxAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxAdapter$notifyDelete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC679930Qey $dialog;
    public final /* synthetic */ List<AwemeDraft> $drafts;
    public int label;
    public final /* synthetic */ C425840Gg7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxAdapter$notifyDelete$1(InterfaceC679930Qey interfaceC679930Qey, C425840Gg7 c425840Gg7, List<? extends AwemeDraft> list, Continuation<? super DraftBoxAdapter$notifyDelete$1> continuation) {
        super(2, continuation);
        this.$dialog = interfaceC679930Qey;
        this.this$0 = c425840Gg7;
        this.$drafts = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxAdapter$notifyDelete$1(this.$dialog, this.this$0, this.$drafts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC415830GCc interfaceC415830GCc;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC679930Qey interfaceC679930Qey = this.$dialog;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            this.this$0.q.Lw();
            DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(this.$drafts, false);
            C425840Gg7 c425840Gg7 = this.this$0;
            if (c425840Gg7.w.isEmpty() && (interfaceC415830GCc = c425840Gg7.v) != null) {
                interfaceC415830GCc.LIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
