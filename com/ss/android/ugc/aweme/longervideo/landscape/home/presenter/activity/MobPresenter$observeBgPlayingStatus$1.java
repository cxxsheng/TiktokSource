package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter$observeBgPlayingStatus$1", f = "MobPresenter.kt", i = {}, l = {594}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MobPresenter$observeBgPlayingStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MobPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobPresenter$observeBgPlayingStatus$1(MobPresenter mobPresenter, Continuation<? super MobPresenter$observeBgPlayingStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = mobPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobPresenter$observeBgPlayingStatus$1(this.this$0, continuation);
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
            MutableSharedFlow<Boolean> mutableSharedFlow = this.this$0.V().s4;
            final MobPresenter mobPresenter = this.this$0;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.09C1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ((Boolean) obj2).booleanValue();
                    MobPresenter mobPresenter2 = mobPresenter;
                    String str = mobPresenter2.j;
                    if (str == null) {
                        return Unit.INSTANCE;
                    }
                    LandscapeFeedItem landscapeFeedItemKl1 = mobPresenter2.V().kl1(str);
                    mobPresenter.c0(str, landscapeFeedItemKl1);
                    mobPresenter.b0(str, landscapeFeedItemKl1);
                    mobPresenter.m0(null, str);
                    mobPresenter.k0(null, str);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
