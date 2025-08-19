package com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi;

import X.C0I00;
import X.C0I0O;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter;
import com.bytedance.user.engagement.sys.suggestion.model.DonateType;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.DonateClient;
import com.huawei.hms.kit.awareness.donate.DonateResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1", f = "HwXiaoyiSuggestionAdapter.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0I00>, Object> {
    public final /* synthetic */ DonateClient $donateClient;
    public final /* synthetic */ C0I0O $insightIntent;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1(DonateClient donateClient, C0I0O c0i0o, Continuation<? super HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1> continuation) {
        super(2, continuation);
        this.$donateClient = donateClient;
        this.$insightIntent = c0i0o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1(this.$donateClient, this.$insightIntent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0I00> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            DonateClient donateClient = this.$donateClient;
            final C0I0O c0i0o = this.$insightIntent;
            this.L$0 = donateClient;
            this.L$1 = c0i0o;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            Task<DonateResponse> taskShareIntent = donateClient.shareIntent(CollectionsKt__CollectionsJVMKt.listOf(c0i0o.LIZIZ()));
            taskShareIntent.addOnSuccessListener(new OnSuccessListener() { // from class: X.0I10
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Object obj2) {
                    C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[shareIntentInternal]share intent success,response:", obj2));
                    CancellableContinuation<C0I00> cancellableContinuation = cancellableContinuationImpl;
                    C0I00 c0i00 = new C0I00(true, HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType(), c0i0o.LIZJ(), c0i0o.LJ(), c0i0o.LIZLLL(), 0, null, null, 224);
                    Result.m1866constructorimpl(c0i00);
                    cancellableContinuation.resumeWith(c0i00);
                }
            });
            taskShareIntent.addOnFailureListener(new OnFailureListener() { // from class: X.0I0y
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C463080Hz5.LIZIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[shareIntentInternal]share intent failed,error:", exc));
                    CancellableContinuation<C0I00> cancellableContinuation = cancellableContinuationImpl;
                    SysSuggestionService.SuggestionType suggestionType = HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType();
                    DonateType donateTypeLIZJ = c0i0o.LIZJ();
                    String strLJ = c0i0o.LJ();
                    String strLIZLLL = c0i0o.LIZLLL();
                    String localizedMessage = exc.getLocalizedMessage();
                    Intrinsics.checkNotNullExpressionValue(localizedMessage, "it.localizedMessage");
                    C0I00 c0i00 = new C0I00(false, suggestionType, donateTypeLIZJ, strLJ, strLIZLLL, 102, localizedMessage, null, 128);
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
