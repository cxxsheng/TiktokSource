package com.ss.android.ugc.aweme.applet.publish;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1", f = "XiguaPublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom$inlined;
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ boolean $showToast$inlined;
    public int label;
    public final /* synthetic */ XiguaPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, XiguaPublishFragment xiguaPublishFragment, boolean z, DraftSaveFrom draftSaveFrom) {
        super(2, continuation);
        this.$it = th;
        this.this$0 = xiguaPublishFragment;
        this.$showToast$inlined = z;
        this.$draftSaveFrom$inlined = draftSaveFrom;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XiguaPublishFragment$saveDraft$1$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.this$0, this.$showToast$inlined, this.$draftSaveFrom$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = this.$it;
            XiguaPublishFragment xiguaPublishFragment = this.this$0;
            String message = th.getMessage();
            boolean z2 = this.$showToast$inlined;
            if (this.$draftSaveFrom$inlined == DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH) {
                z = true;
            } else {
                z = false;
            }
            xiguaPublishFragment.IV(message, z2, z);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
