package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfigExp$getValueWithRedirect$2", f = "PlayletSegmentTabConfigExp.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletSegmentTabConfigExp$getValueWithRedirect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PlayletSegmentTabConfig[]>, Object> {
    public final /* synthetic */ IAnnieXRedirectProcessor $processor;
    public final /* synthetic */ PlayletSegmentTabConfig[] $value;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletSegmentTabConfigExp$getValueWithRedirect$2(PlayletSegmentTabConfig[] playletSegmentTabConfigArr, IAnnieXRedirectProcessor iAnnieXRedirectProcessor, Continuation<? super PlayletSegmentTabConfigExp$getValueWithRedirect$2> continuation) {
        super(2, continuation);
        this.$value = playletSegmentTabConfigArr;
        this.$processor = iAnnieXRedirectProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletSegmentTabConfigExp$getValueWithRedirect$2 playletSegmentTabConfigExp$getValueWithRedirect$2 = new PlayletSegmentTabConfigExp$getValueWithRedirect$2(this.$value, this.$processor, continuation);
        playletSegmentTabConfigExp$getValueWithRedirect$2.L$0 = obj;
        return playletSegmentTabConfigExp$getValueWithRedirect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PlayletSegmentTabConfig[]> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            PlayletSegmentTabConfig[] playletSegmentTabConfigArr = this.$value;
            IAnnieXRedirectProcessor iAnnieXRedirectProcessor = this.$processor;
            ArrayList arrayList = new ArrayList(playletSegmentTabConfigArr.length);
            for (PlayletSegmentTabConfig playletSegmentTabConfig : playletSegmentTabConfigArr) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1(playletSegmentTabConfig, iAnnieXRedirectProcessor, null), 3, null));
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return ((Collection) objAwaitAll).toArray(new PlayletSegmentTabConfig[0]);
    }
}
