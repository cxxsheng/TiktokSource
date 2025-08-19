package com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi;

import X.C0I00;
import X.C0I0O;
import X.C463080Hz5;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter;
import com.bytedance.user.engagement.sys.suggestion.model.DonateType;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.DonateClient;
import com.huawei.hms.kit.awareness.donate.DonateResponse;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2", f = "HwXiaoyiSuggestionAdapter.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0I00>, Object> {
    public final /* synthetic */ DonateClient $donateClient;
    public final /* synthetic */ Ref.ObjectRef<List<String>> $idListToDelete;
    public final /* synthetic */ C0I0O $insightIntent;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2(Ref.ObjectRef<List<String>> objectRef, DonateClient donateClient, C0I0O c0i0o, Continuation<? super HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2> continuation) {
        super(2, continuation);
        this.$idListToDelete = objectRef;
        this.$donateClient = donateClient;
        this.$insightIntent = c0i0o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2(this.$idListToDelete, this.$donateClient, this.$insightIntent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0I00> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Task<DonateResponse> taskDeleteIntent;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<List<String>> objectRef = this.$idListToDelete;
            DonateClient donateClient = this.$donateClient;
            final C0I0O c0i0o = this.$insightIntent;
            this.L$0 = objectRef;
            this.L$1 = donateClient;
            this.L$2 = c0i0o;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            if (objectRef.element.isEmpty()) {
                C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", "[shareIntentInternal]delete with intent name");
                taskDeleteIntent = donateClient.deleteIntent(c0i0o.LJ());
            } else {
                C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", "[shareIntentInternal]delete with intent name and id list");
                String strLJ = c0i0o.LJ();
                Object[] array = objectRef.element.toArray(new String[0]);
                if (array != null) {
                    taskDeleteIntent = donateClient.deleteIntent(strLJ, (String[]) array);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            taskDeleteIntent.addOnSuccessListener(new OnSuccessListener() { // from class: X.0I11
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Object obj2) {
                    C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[shareIntentInternal]delete intent success,response:", obj2));
                    CancellableContinuation<C0I00> cancellableContinuation = cancellableContinuationImpl;
                    C0I00 c0i00 = new C0I00(true, HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType(), c0i0o.LIZJ(), c0i0o.LJ(), c0i0o.LIZLLL(), 0, null, null, 224);
                    Result.m1866constructorimpl(c0i00);
                    cancellableContinuation.resumeWith(c0i00);
                }
            });
            taskDeleteIntent.addOnFailureListener(new OnFailureListener() { // from class: X.0I0z
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C463080Hz5.LIZIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[shareIntentInternal]delete intent failed,error:", exc));
                    CancellableContinuation<C0I00> cancellableContinuation = cancellableContinuationImpl;
                    SysSuggestionService.SuggestionType suggestionType = HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType();
                    DonateType donateTypeLIZJ = c0i0o.LIZJ();
                    String strLJ2 = c0i0o.LJ();
                    String strLIZLLL = c0i0o.LIZLLL();
                    String localizedMessage = exc.getLocalizedMessage();
                    Intrinsics.checkNotNullExpressionValue(localizedMessage, "it.localizedMessage");
                    C0I00 c0i00 = new C0I00(false, suggestionType, donateTypeLIZJ, strLJ2, strLIZLLL, 102, localizedMessage, null, 128);
                    Result.m1866constructorimpl(c0i00);
                    cancellableContinuation.resumeWith(c0i00);
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
