package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftReceiver$parseReceiveData$2", f = "NLEDraftReceiver.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class NLEDraftReceiver$parseReceiveData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeDraft>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ boolean $isSamePlatform;
    public final /* synthetic */ boolean $isSameVersion;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEDraftReceiver$parseReceiveData$2(String str, boolean z, boolean z2, Continuation<? super NLEDraftReceiver$parseReceiveData$2> continuation) {
        super(2, continuation);
        this.$content = str;
        this.$isSamePlatform = z;
        this.$isSameVersion = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NLEDraftReceiver$parseReceiveData$2(this.$content, this.$isSamePlatform, this.$isSameVersion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeDraft> continuation) {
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
            NLEDraftReceiver nLEDraftReceiver = NLEDraftReceiver.LIZ;
            String str = this.$content;
            boolean z = this.$isSamePlatform;
            boolean z2 = this.$isSameVersion;
            this.label = 1;
            obj = nLEDraftReceiver.LIZ(str, z, z2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
