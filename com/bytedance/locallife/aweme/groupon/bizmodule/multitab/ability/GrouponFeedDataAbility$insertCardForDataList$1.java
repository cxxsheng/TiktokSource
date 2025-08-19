package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.C0LQH;
import X.C547450LSi;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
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

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForDataList$1", f = "GrouponFeedDataAbility.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GrouponFeedDataAbility$insertCardForDataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2CardData $cardData;
    public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
    public final /* synthetic */ int $targetPosition;
    public int label;
    public final /* synthetic */ GrouponFeedDataAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedDataAbility$insertCardForDataList$1(GrouponFeedDataAbility grouponFeedDataAbility, ArrayList<NearbyC2CardData> arrayList, int i, NearbyC2CardData nearbyC2CardData, Continuation<? super GrouponFeedDataAbility$insertCardForDataList$1> continuation) {
        super(2, continuation);
        this.this$0 = grouponFeedDataAbility;
        this.$dataCopy = arrayList;
        this.$targetPosition = i;
        this.$cardData = nearbyC2CardData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponFeedDataAbility$insertCardForDataList$1(this.this$0, this.$dataCopy, this.$targetPosition, this.$cardData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForDataList$1$2", f = "GrouponFeedDataAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForDataList$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
        public int label;
        public final /* synthetic */ GrouponFeedDataAbility this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(GrouponFeedDataAbility grouponFeedDataAbility, ArrayList<NearbyC2CardData> arrayList, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = grouponFeedDataAbility;
            this.$dataCopy = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$dataCopy, continuation);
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
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL = this.this$0.LJJLIIIJILLIZJL(this.$dataCopy);
                if (nearbyC2FeedDataLJJLIIIJILLIZJL != null) {
                    this.this$0.LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
                }
                CrashlyticsWrapper.log("TabPinTopTAG", "已经插入");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            if (!this.this$0.a.LJIIZILJ) {
                int size = this.$dataCopy.size();
                int i2 = this.$targetPosition;
                if (size <= i2) {
                    Boxing.boxBoolean(this.$dataCopy.add(this.$cardData));
                } else {
                    this.$dataCopy.add(i2, this.$cardData);
                }
                Iterator<NearbyC2CardData> it = this.$dataCopy.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                NearbyC2CardData nearbyC2CardData = null;
                while (it.hasNext()) {
                    NearbyC2CardData next = it.next();
                    if (Intrinsics.areEqual(next, nearbyC2CardData)) {
                        CrashlyticsWrapper.log("TabPinTopTAG", "find same card, before insert, delete it");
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
                C0LQH.LIZ(this.$targetPosition, this.$dataCopy);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$dataCopy, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
