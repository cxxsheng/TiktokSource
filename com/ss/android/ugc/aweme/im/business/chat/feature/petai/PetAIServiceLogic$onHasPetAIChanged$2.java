package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2", f = "PetAIServiceLogic.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PetAIServiceLogic$onHasPetAIChanged$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PetAIServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetAIServiceLogic$onHasPetAIChanged$2(PetAIServiceLogic petAIServiceLogic, Continuation<? super PetAIServiceLogic$onHasPetAIChanged$2> continuation) {
        super(2, continuation);
        this.this$0 = petAIServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PetAIServiceLogic$onHasPetAIChanged$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.u.getValue().getClass();
            SharedFlow sharedFlow = (SharedFlow) PetAIServiceImpl.LJII().LJII.getValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
            this.label = 1;
            if (sharedFlow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ PetAIServiceLogic a;

        public AnonymousClass1(PetAIServiceLogic petAIServiceLogic) {
            this.a = petAIServiceLogic;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(X.C0KQI r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws org.json.JSONException {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1
                if (r0 == 0) goto L52
                r3 = r9
                com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1 r3 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1) r3
                int r2 = r3.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L52
                int r2 = r2 - r1
                r3.label = r2
            L12:
                java.lang.Object r6 = r3.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                r1 = 1
                if (r0 == 0) goto L2d
                if (r0 != r1) goto Lc1
                java.lang.Object r8 = r3.L$0
                X.0KQI r8 = (X.C0KQI) r8
                kotlin.ResultKt.throwOnFailure(r6)
            L26:
                com.bytedance.im.core.model.Conversation r6 = (com.bytedance.im.core.model.Conversation) r6
                if (r6 != 0) goto L58
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L2d:
                kotlin.ResultKt.throwOnFailure(r6)
                X.0ukc r0 = X.C1719990ukc.LIZIZ
                X.0uJo r0 = r0.LIZIZ()
                boolean r0 = r0.LIZJ()
                if (r0 != 0) goto L3f
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L3f:
                com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic r0 = r7.a
                com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.e
                java.lang.String r0 = r0.getConversationId()
                r3.L$0 = r8
                r3.label = r1
                java.lang.Object r6 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r0, r3)
                if (r6 != r2) goto L26
                return r2
            L52:
                com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1 r3 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1
                r3.<init>(r7, r9)
                goto L12
            L58:
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "observeMemoryChangeJob,convShortId="
                r2.append(r0)
                long r0 = r6.getConversationShortId()
                r2.append(r0)
                java.lang.String r0 = ",event: "
                r2.append(r0)
                r2.append(r8)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                r0 = 0
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r1, r0)
                long r3 = r8.LIZ
                long r1 = r6.getConversationShortId()
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 != 0) goto Lb0
                boolean r0 = r8 instanceof X.C0KQJ
                if (r0 == 0) goto Lb3
                java.lang.String r2 = "gen_memory"
            L8a:
                long r3 = java.lang.System.currentTimeMillis()
                org.json.JSONObject r5 = new org.json.JSONObject
                r5.<init>()
                java.lang.String r1 = "conversation_id"
                java.lang.String r0 = r6.getConversationId()
                r5.put(r1, r0)
                java.lang.String r0 = "scene"
                r5.put(r0, r2)
                com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl r2 = new com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl
                r2.<init>(r5)
                com.bytedance.ies.xbridge.event.Event r1 = new com.bytedance.ies.xbridge.event.Event
                java.lang.String r0 = "im_pet_ai_memory_change"
                r1.<init>(r0, r3, r2)
                com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r1)
            Lb0:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lb3:
                boolean r0 = r8 instanceof X.C0KQK
                if (r0 == 0) goto Lba
                java.lang.String r2 = "pull_delete_record"
                goto L8a
            Lba:
                boolean r0 = r8 instanceof X.C0KQL
                if (r0 == 0) goto Lb0
                java.lang.String r2 = "sync"
                goto L8a
            Lc1:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2.AnonymousClass1.emit(X.0KQI, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
