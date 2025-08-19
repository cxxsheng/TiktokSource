package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1697090u9g;
import X.C1698720uCJ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.MobComponent$mobCeAdPageShowIfNeed$3", f = "MobComponent.kt", i = {}, l = {579}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MobComponent$mobCeAdPageShowIfNeed$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ Map<String, String> $prevMap;
    public int label;
    public final /* synthetic */ MobComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobComponent$mobCeAdPageShowIfNeed$3(MobComponent mobComponent, Aweme aweme, Map<String, String> map, Continuation<? super MobComponent$mobCeAdPageShowIfNeed$3> continuation) {
        super(2, continuation);
        this.this$0 = mobComponent;
        this.$currentAweme = aweme;
        this.$prevMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobComponent$mobCeAdPageShowIfNeed$3(this.this$0, this.$currentAweme, this.$prevMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String previousPage;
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String eventType = this.this$0.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.this$0.getEventType());
        FeedParam paramP = this.this$0.a.getParamP();
        if (paramP != null) {
            previousPage = paramP.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.this$0.LJLIL(this.$currentAweme));
        eventMapBuilderNewBuilder.appendParam(this.$prevMap);
        eventMapBuilderNewBuilder.appendParam(C1698720uCJ.LIZIZ(this.$currentAweme, this.this$0.getEventType()));
        C1697090u9g.LJIILJJIL(eventType, "ce_adpage_show", eventMapBuilderNewBuilder.builder(), this.$currentAweme, null);
        return Unit.INSTANCE;
    }
}
