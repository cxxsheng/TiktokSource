package com.ss.android.ugc.aweme.shortvideo.publish;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1$1$3$1", f = "PublishExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishExtKt$showOrHideDraftWhenError$1$1$3$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Integer, String> $checkResult;
    public final /* synthetic */ InvisibleSaveRequest $this_invisibleSave;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishExtKt$showOrHideDraftWhenError$1$1$3$1(InvisibleSaveRequest invisibleSaveRequest, Pair<Integer, String> pair, Continuation<? super PublishExtKt$showOrHideDraftWhenError$1$1$3$1> continuation) {
        super(2, continuation);
        this.$this_invisibleSave = invisibleSaveRequest;
        this.$checkResult = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishExtKt$showOrHideDraftWhenError$1$1$3$1 publishExtKt$showOrHideDraftWhenError$1$1$3$1 = new PublishExtKt$showOrHideDraftWhenError$1$1$3$1(this.$this_invisibleSave, this.$checkResult, continuation);
        publishExtKt$showOrHideDraftWhenError$1$1$3$1.L$0 = obj;
        return publishExtKt$showOrHideDraftWhenError$1$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            final Pair<Integer, String> pair = this.$checkResult;
            CreativeMonitorExperiment.LJII("update_invalid_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1$1$3$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = new Pair("code", String.valueOf(pair.getFirst().intValue()));
                    String second = pair.getSecond();
                    if (second == null) {
                        second = "no message";
                    }
                    pairArr[1] = new Pair("error_msg", second);
                    creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
                    return Unit.INSTANCE;
                }
            });
            awemeDraft.LLLLLLZ(56);
            awemeDraft.LLLII(this.$this_invisibleSave.getSaveFrom().getUniqueCode());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
