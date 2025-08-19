package com.ss.android.ugc.aweme.wavepublish;

import X.C0GGK;
import X.C0MDO;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1", f = "RedPacketSendTask.kt", i = {0}, l = {108}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class RedPacketSendTask$updateDraftRpId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $draftKey;
    public final /* synthetic */ Function0<Unit> $onContinue;
    public final /* synthetic */ String $redPacketId;
    public final /* synthetic */ String $redPacketOrderId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSendTask$updateDraftRpId$1(String str, String str2, String str3, Function0<Unit> function0, Continuation<? super RedPacketSendTask$updateDraftRpId$1> continuation) {
        super(2, continuation);
        this.$draftKey = str;
        this.$redPacketId = str2;
        this.$redPacketOrderId = str3;
        this.$onContinue = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RedPacketSendTask$updateDraftRpId$1 redPacketSendTask$updateDraftRpId$1 = new RedPacketSendTask$updateDraftRpId$1(this.$draftKey, this.$redPacketId, this.$redPacketOrderId, this.$onContinue, continuation);
        redPacketSendTask$updateDraftRpId$1.L$0 = obj;
        return redPacketSendTask$updateDraftRpId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1$2", f = "RedPacketSendTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onContinue;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onContinue = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onContinue, continuation);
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
                this.$onContinue.invoke();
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
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String str = this.$draftKey;
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.REDPAKAGE, new ALambdaS21S2000000_9(this.$redPacketId, this.$redPacketOrderId, 17));
            this.L$0 = coroutineScope;
            this.label = 1;
            if (draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass2(this.$onContinue, null), 2, null);
        return Unit.INSTANCE;
    }
}
