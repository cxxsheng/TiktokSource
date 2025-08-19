package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.C0LQH;
import X.C0LQI;
import X.C547450LSi;
import X.InterfaceC983730bb6;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForPinTop$1", f = "GrouponFeedDataAbility.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GrouponFeedDataAbility$insertCardForPinTop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $actionType;
    public final /* synthetic */ NearbyC2CardData $cardData;
    public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
    public final /* synthetic */ String $triggerIndex;
    public int label;
    public final /* synthetic */ GrouponFeedDataAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedDataAbility$insertCardForPinTop$1(GrouponFeedDataAbility grouponFeedDataAbility, String str, ArrayList<NearbyC2CardData> arrayList, NearbyC2CardData nearbyC2CardData, String str2, Continuation<? super GrouponFeedDataAbility$insertCardForPinTop$1> continuation) {
        super(2, continuation);
        this.this$0 = grouponFeedDataAbility;
        this.$triggerIndex = str;
        this.$dataCopy = arrayList;
        this.$cardData = nearbyC2CardData;
        this.$actionType = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponFeedDataAbility$insertCardForPinTop$1(this.this$0, this.$triggerIndex, this.$dataCopy, this.$cardData, this.$actionType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForPinTop$1$2", f = "GrouponFeedDataAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForPinTop$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $actionType;
        public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
        public final /* synthetic */ int $targetPosition;
        public final /* synthetic */ String $triggerIndex;
        public int label;
        public final /* synthetic */ GrouponFeedDataAbility this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(GrouponFeedDataAbility grouponFeedDataAbility, ArrayList<NearbyC2CardData> arrayList, String str, int i, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = grouponFeedDataAbility;
            this.$dataCopy = arrayList;
            this.$actionType = str;
            this.$targetPosition = i;
            this.$triggerIndex = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$dataCopy, this.$actionType, this.$targetPosition, this.$triggerIndex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map<String, Object> extraMap;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL = this.this$0.LJJLIIIJILLIZJL(this.$dataCopy);
                if (nearbyC2FeedDataLJJLIIIJILLIZJL != null) {
                    this.this$0.LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
                }
                NearbyContainerViewModel nearbyContainerViewModel = this.this$0.a.LJII;
                if (nearbyContainerViewModel != null && (extraMap = nearbyContainerViewModel.getExtraMap()) != null) {
                    String str = this.$actionType;
                    int i = this.$targetPosition;
                    Object objBoxInt = this.$triggerIndex;
                    extraMap.put("life_act_type", String.valueOf(str));
                    int i2 = i + 1;
                    extraMap.put("life_feed_card_order", Boxing.boxInt(i2));
                    if (objBoxInt == null) {
                        objBoxInt = Boxing.boxInt(i2);
                    }
                    extraMap.put("life_trigger_feed_card_order", objBoxInt);
                }
                this.this$0.l = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<Integer, Integer> pairRi;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC983730bb6 interfaceC983730bb6O4 = this.this$0.a.LJIILIIL.o4();
            if (interfaceC983730bb6O4 != null && (pairRi = interfaceC983730bb6O4.Ri()) != null) {
                int iIntValue = pairRi.getSecond().intValue();
                if (iIntValue == 2) {
                    i = 2;
                } else {
                    i = iIntValue - 1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("目标位置：");
                sb.append(i + 1);
                sb.append(", 触发位置：");
                sb.append(this.$triggerIndex);
                sb.append(", 可见位置最后：");
                sb.append(iIntValue);
                C0LQI.LIZ(StringBuilderCache.release(sb));
                if (!this.this$0.a.LJIIZILJ) {
                    this.$dataCopy.add(i, this.$cardData);
                    Iterator<NearbyC2CardData> it = this.$dataCopy.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    NearbyC2CardData nearbyC2CardData = null;
                    while (it.hasNext()) {
                        NearbyC2CardData next = it.next();
                        if (Intrinsics.areEqual(next, nearbyC2CardData)) {
                            it.remove();
                        }
                        nearbyC2CardData = next;
                    }
                    Iterator<NearbyC2CardData> it2 = this.$dataCopy.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        NearbyC2CardData next2 = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NearbyC2CardData nearbyC2CardData2 = next2;
                        Intrinsics.checkNotNull(nearbyC2CardData2);
                        C547450LSi.LIZJ(i3, nearbyC2CardData2);
                        i3 = i4;
                    }
                    C0LQH.LIZ(i, this.$dataCopy);
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$dataCopy, this.$actionType, i, this.$triggerIndex, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
