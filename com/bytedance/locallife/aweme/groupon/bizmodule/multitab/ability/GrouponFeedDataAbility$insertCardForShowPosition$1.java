package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.C0LQH;
import X.C0LRS;
import X.C547450LSi;
import X.C985670beE;
import X.C985910bec;
import X.C994190bry;
import X.InterfaceC983730bb6;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForShowPosition$1", f = "GrouponFeedDataAbility.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GrouponFeedDataAbility$insertCardForShowPosition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2CardData $cardData;
    public final /* synthetic */ int $column;
    public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
    public final /* synthetic */ int $row;
    public int label;
    public final /* synthetic */ GrouponFeedDataAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedDataAbility$insertCardForShowPosition$1(GrouponFeedDataAbility grouponFeedDataAbility, ArrayList<NearbyC2CardData> arrayList, int i, int i2, NearbyC2CardData nearbyC2CardData, Continuation<? super GrouponFeedDataAbility$insertCardForShowPosition$1> continuation) {
        super(2, continuation);
        this.this$0 = grouponFeedDataAbility;
        this.$dataCopy = arrayList;
        this.$column = i;
        this.$row = i2;
        this.$cardData = nearbyC2CardData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponFeedDataAbility$insertCardForShowPosition$1(this.this$0, this.$dataCopy, this.$column, this.$row, this.$cardData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForShowPosition$1$2", f = "GrouponFeedDataAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility$insertCardForShowPosition$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ NearbyC2CardData $cardData;
        public final /* synthetic */ int $column;
        public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
        public final /* synthetic */ int $row;
        public int label;
        public final /* synthetic */ GrouponFeedDataAbility this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(GrouponFeedDataAbility grouponFeedDataAbility, ArrayList<NearbyC2CardData> arrayList, NearbyC2CardData nearbyC2CardData, int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = grouponFeedDataAbility;
            this.$dataCopy = arrayList;
            this.$cardData = nearbyC2CardData;
            this.$column = i;
            this.$row = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$dataCopy, this.$cardData, this.$column, this.$row, continuation);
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
                GrouponFeedDataAbility grouponFeedDataAbility = this.this$0;
                grouponFeedDataAbility.l = null;
                grouponFeedDataAbility.f7935m = new C0LRS(this.$cardData, this.$column, this.$row);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C985670beE c985670beE;
        Pair<Integer, Integer> pairRi;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            GrouponFeedDataAbility grouponFeedDataAbility = this.this$0;
            C985910bec c985910bec = grouponFeedDataAbility.a.LJIJ;
            if (c985910bec != null && (c985670beE = c985910bec.LJ) != null) {
                List listLIZ = C994190bry.LIZ(this.$dataCopy, this.$column, this.$row, grouponFeedDataAbility.f.getFragment(), c985670beE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertCardForPosition:");
                sb.append(listLIZ);
                sb.append(", ");
                sb.append(this.$cardData.getNearbyC2DynamicCard());
                CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb));
                if (((Number) listLIZ.get(0)).intValue() < 0) {
                    return Unit.INSTANCE;
                }
                InterfaceC983730bb6 interfaceC983730bb6O4 = this.this$0.b.o4();
                if (interfaceC983730bb6O4 != null && (pairRi = interfaceC983730bb6O4.Ri()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("will insert to ");
                    sb2.append(listLIZ);
                    sb2.append(", visibleRange:");
                    sb2.append(pairRi);
                    sb2.append(", isScrolling:");
                    sb2.append(this.this$0.a.LJIIZILJ);
                    CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb2));
                    if (!this.this$0.a.LJIIZILJ && pairRi.getSecond().intValue() - 1 < ((Number) listLIZ.get(1)).intValue()) {
                        if (this.$dataCopy.size() <= ((Number) listLIZ.get(0)).intValue()) {
                            Boxing.boxBoolean(this.$dataCopy.add(this.$cardData));
                        } else {
                            this.$dataCopy.add(((Number) listLIZ.get(0)).intValue(), this.$cardData);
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
                        int i2 = 0;
                        while (it2.hasNext()) {
                            NearbyC2CardData next2 = it2.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            NearbyC2CardData nearbyC2CardData2 = next2;
                            Intrinsics.checkNotNull(nearbyC2CardData2);
                            C547450LSi.LIZJ(i2, nearbyC2CardData2);
                            i2 = i3;
                        }
                        C0LQH.LIZ(((Number) listLIZ.get(0)).intValue(), this.$dataCopy);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$dataCopy, this.$cardData, this.$column, this.$row, null);
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (this.this$0.f7935m == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("记录，下次插入，isSrolling(");
                        sb3.append(this.this$0.a.LJIIZILJ);
                        sb3.append("), isInVisible(");
                        if (pairRi.getSecond().intValue() - 1 >= ((Number) listLIZ.get(1)).intValue()) {
                            z = false;
                        }
                        sb3.append(z);
                        sb3.append(')');
                        CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb3));
                        this.this$0.l = new C0LRS(this.$cardData, this.$column, this.$row);
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
