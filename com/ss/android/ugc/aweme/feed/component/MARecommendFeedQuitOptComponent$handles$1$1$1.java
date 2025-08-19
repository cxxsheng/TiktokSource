package com.ss.android.ugc.aweme.feed.component;

import X.C374600Eff;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent$handles$1$1$1", f = "MARecommendFeedQuitOptComponent.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MARecommendFeedQuitOptComponent$handles$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MARecommendFeedQuitOptComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MARecommendFeedQuitOptComponent$handles$1$1$1(MARecommendFeedQuitOptComponent mARecommendFeedQuitOptComponent, Continuation<? super MARecommendFeedQuitOptComponent$handles$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mARecommendFeedQuitOptComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MARecommendFeedQuitOptComponent$handles$1$1$1(this.this$0, continuation);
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
            MutableSharedFlow<Unit> mutableSharedFlow = ((C374600Eff) this.this$0.c.getValue()).a;
            final MARecommendFeedQuitOptComponent mARecommendFeedQuitOptComponent = this.this$0;
            FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0FVd
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String strCurrentShowTab;
                    MARecommendFeedQuitOptComponent mARecommendFeedQuitOptComponent2 = mARecommendFeedQuitOptComponent;
                    mARecommendFeedQuitOptComponent2.b = true;
                    mARecommendFeedQuitOptComponent2.a = System.currentTimeMillis();
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    String strCurrentShowTab2 = null;
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                        }
                        mARecommendFeedQuitOptComponent.getClass();
                        MARecommendFeedQuitOptComponent.LLFZ(strCurrentShowTab2, strCurrentShowTab);
                    } else {
                        mARecommendFeedQuitOptComponent.getClass();
                        MARecommendFeedQuitOptComponent.LLFZ(strCurrentShowTab, strCurrentShowTab);
                    }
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
