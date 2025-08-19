package com.ss.android.ugc.aweme.shortvideo.callback;

import X.C0GGK;
import X.C0MDO;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback$queryDraftAsync$1", f = "XiguaShortVideoPublishCallback.kt", i = {0}, l = {86}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class XiguaShortVideoPublishCallback$queryDraftAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $awemeDraft;
    public final /* synthetic */ String $queryKey;
    public final /* synthetic */ Function1<AwemeDraft, Unit> $run;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XiguaShortVideoPublishCallback$queryDraftAsync$1(String str, Ref.ObjectRef<AwemeDraft> objectRef, Function1<? super AwemeDraft, Unit> function1, Continuation<? super XiguaShortVideoPublishCallback$queryDraftAsync$1> continuation) {
        super(2, continuation);
        this.$queryKey = str;
        this.$awemeDraft = objectRef;
        this.$run = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XiguaShortVideoPublishCallback$queryDraftAsync$1 xiguaShortVideoPublishCallback$queryDraftAsync$1 = new XiguaShortVideoPublishCallback$queryDraftAsync$1(this.$queryKey, this.$awemeDraft, this.$run, continuation);
        xiguaShortVideoPublishCallback$queryDraftAsync$1.L$0 = obj;
        return xiguaShortVideoPublishCallback$queryDraftAsync$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback$queryDraftAsync$1$2", f = "XiguaShortVideoPublishCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback$queryDraftAsync$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $awemeDraft;
        public final /* synthetic */ Function1<AwemeDraft, Unit> $run;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super AwemeDraft, Unit> function1, Ref.ObjectRef<AwemeDraft> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$run = function1;
            this.$awemeDraft = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$run, this.$awemeDraft, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$run.invoke(this.$awemeDraft.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (StringExtKt.isNotNullOrEmpty(this.$queryKey)) {
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                String str = this.$queryKey;
                InvisibleSaveRequest invisibleSaveRequestInvisibleSave = SaveRequestKt.invisibleSave(DraftSaveFrom.PUBLISH, new ALambdaS893S0100000_9(this.$awemeDraft, (Ref.ObjectRef<Creation>) 477));
                this.L$0 = coroutineScope;
                this.label = 1;
                if (draftSaveService.mo962updateDraft0E7RQCE(str, invisibleSaveRequestInvisibleSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass2(this.$run, this.$awemeDraft, null), 2, null);
        return Unit.INSTANCE;
    }
}
