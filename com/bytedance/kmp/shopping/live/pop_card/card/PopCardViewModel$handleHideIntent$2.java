package com.bytedance.kmp.shopping.live.pop_card.card;

import X.C0FG4;
import X.C0FGB;
import X.C389030F7a;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControl;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControlStrategy;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControlStrategyAction;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$handleHideIntent$2", f = "PopCardViewModel.kt", i = {0}, l = {140}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class PopCardViewModel$handleHideIntent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ C0FGB $currentCard;
    public final /* synthetic */ boolean $isAutoHide;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PopCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardViewModel$handleHideIntent$2(String str, PopCardViewModel popCardViewModel, C0FGB c0fgb, boolean z, Continuation<? super PopCardViewModel$handleHideIntent$2> continuation) {
        super(2, continuation);
        this.$cardId = str;
        this.this$0 = popCardViewModel;
        this.$currentCard = c0fgb;
        this.$isAutoHide = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopCardViewModel$handleHideIntent$2 popCardViewModel$handleHideIntent$2 = new PopCardViewModel$handleHideIntent$2(this.$cardId, this.this$0, this.$currentCard, this.$isAutoHide, continuation);
        popCardViewModel$handleHideIntent$2.L$0 = obj;
        return popCardViewModel$handleHideIntent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CardControlStrategyAction cardControlStrategyAction;
        boolean z;
        CardControlStrategyAction cardControlStrategyAction2;
        String str;
        CardControlStrategy cardControlStrategy;
        CardControlStrategy cardControlStrategy2;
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
            Object obj2 = this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleHideIntent: hide current card ");
            sb.append(this.$cardId);
            C389030F7a.LIZ(StringBuilderCache.release(sb), null);
            PopCardRepository popCardRepository = this.this$0.LJI;
            String str2 = this.$cardId;
            this.L$0 = obj2;
            this.label = 1;
            Object objLIZJ = popCardRepository.LIZIZ.LIZJ(str2, this);
            if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objLIZJ = Unit.INSTANCE;
            }
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PopCardViewModel popCardViewModel = this.this$0;
        CardControl cardControl = this.$currentCard.LIZLLL;
        if (cardControl != null && (cardControlStrategy2 = cardControl.LIZIZ) != null) {
            cardControlStrategyAction = cardControlStrategy2.LIZJ;
        } else {
            cardControlStrategyAction = null;
        }
        popCardViewModel.getClass();
        if (cardControlStrategyAction != null && cardControlStrategyAction.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && Intrinsics.areEqual(cardControlStrategyAction.LIZJ, "pop_card_get")) {
            this.this$0.LIZJ.setValue(new C0FG4((C0FGB) null, this.$isAutoHide));
            C389030F7a.LIZ("handleHideIntent: trigger card action", null);
            PopCardViewModel popCardViewModel2 = this.this$0;
            CardControl cardControl2 = this.$currentCard.LIZLLL;
            if (cardControl2 != null && (cardControlStrategy = cardControl2.LIZIZ) != null) {
                cardControlStrategyAction2 = cardControlStrategy.LIZJ;
            } else {
                cardControlStrategyAction2 = null;
            }
            popCardViewModel2.getClass();
            if (cardControlStrategyAction2 != null) {
                str = cardControlStrategyAction2.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "pop_card_get")) {
                popCardViewModel2.LIZJ("create_card", null);
            }
        } else {
            C0FGB c0fgb = (C0FGB) CollectionsKt___CollectionsKt.firstOrNull((List) this.this$0.LJII);
            if (c0fgb != null) {
                String str3 = this.$cardId;
                PopCardViewModel popCardViewModel3 = this.this$0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleHideIntent: hide current card ");
                sb2.append(str3);
                sb2.append(", show next card ");
                sb2.append(c0fgb.LIZ);
                C389030F7a.LIZ(StringBuilderCache.release(sb2), null);
                popCardViewModel3.LIZJ.setValue(new C0FG4(c0fgb, 2));
                popCardViewModel3.LJII = CollectionsKt___CollectionsKt.drop(popCardViewModel3.LJII, 1);
            } else {
                String str4 = this.$cardId;
                PopCardViewModel popCardViewModel4 = this.this$0;
                boolean z2 = this.$isAutoHide;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleHideIntent: hide current card ");
                sb3.append(str4);
                C389030F7a.LIZ(StringBuilderCache.release(sb3), null);
                popCardViewModel4.LIZJ.setValue(new C0FG4((C0FGB) null, z2));
            }
        }
        return Unit.INSTANCE;
    }
}
