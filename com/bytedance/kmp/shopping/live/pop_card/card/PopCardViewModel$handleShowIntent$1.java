package com.bytedance.kmp.shopping.live.pop_card.card;

import X.C0FG4;
import X.C0FGB;
import X.C389030F7a;
import Y.AComparatorS62S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel$handleShowIntent$1", f = "PopCardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardViewModel$handleShowIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0FGB $cardData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PopCardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardViewModel$handleShowIntent$1(PopCardViewModel popCardViewModel, C0FGB c0fgb, Continuation<? super PopCardViewModel$handleShowIntent$1> continuation) {
        super(2, continuation);
        this.this$0 = popCardViewModel;
        this.$cardData = c0fgb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopCardViewModel$handleShowIntent$1 popCardViewModel$handleShowIntent$1 = new PopCardViewModel$handleShowIntent$1(this.this$0, this.$cardData, continuation);
        popCardViewModel$handleShowIntent$1.L$0 = obj;
        return popCardViewModel$handleShowIntent$1;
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
            C0FGB c0fgb = this.this$0.LIZJ.getValue().LIZ;
            if (c0fgb != null) {
                C0FGB c0fgb2 = this.$cardData;
                PopCardViewModel popCardViewModel = this.this$0;
                if (c0fgb2.LIZ() >= c0fgb.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleShowIntent: show new card ");
                    sb.append(c0fgb2.LIZ);
                    C389030F7a.LIZ(StringBuilderCache.release(sb), null);
                    popCardViewModel.LIZJ.setValue(new C0FG4(c0fgb2, 2));
                } else {
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c0fgb2);
                    List<C0FGB> list = popCardViewModel.LJII;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((C0FGB) obj2).LIZ() != c0fgb2.LIZ()) {
                            arrayList.add(obj2);
                        }
                    }
                    List<C0FGB> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), new AComparatorS62S0000000_8(3));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleShowIntent: add new card ");
                    sb2.append(c0fgb2.LIZ);
                    sb2.append(" to pendingCards");
                    C389030F7a.LIZ(StringBuilderCache.release(sb2), null);
                    popCardViewModel.LJII = listSortedWith;
                }
            } else {
                C0FGB c0fgb3 = this.$cardData;
                PopCardViewModel popCardViewModel2 = this.this$0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleShowIntent: show new card ");
                sb3.append(c0fgb3.LIZ);
                C389030F7a.LIZ(StringBuilderCache.release(sb3), null);
                popCardViewModel2.LIZJ.setValue(new C0FG4(c0fgb3, 2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
