package com.ss.android.ugc.aweme.bizmodule.c2feed.feed;

import X.C0LQH;
import X.C0LRS;
import X.C547450LSi;
import X.C994190bry;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed$insertCardForShowPosition$1", f = "NearbyC2Feed.kt", i = {}, l = {1121}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NearbyC2Feed$insertCardForShowPosition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2CardData $cardData;
    public final /* synthetic */ int $column;
    public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
    public final /* synthetic */ int $row;
    public int label;
    public final /* synthetic */ NearbyC2Feed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2Feed$insertCardForShowPosition$1(ArrayList<NearbyC2CardData> arrayList, int i, int i2, NearbyC2Feed nearbyC2Feed, NearbyC2CardData nearbyC2CardData, Continuation<? super NearbyC2Feed$insertCardForShowPosition$1> continuation) {
        super(2, continuation);
        this.$dataCopy = arrayList;
        this.$column = i;
        this.$row = i2;
        this.this$0 = nearbyC2Feed;
        this.$cardData = nearbyC2CardData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2Feed$insertCardForShowPosition$1(this.$dataCopy, this.$column, this.$row, this.this$0, this.$cardData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed$insertCardForShowPosition$1$2", f = "NearbyC2Feed.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed$insertCardForShowPosition$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ NearbyC2CardData $cardData;
        public final /* synthetic */ int $column;
        public final /* synthetic */ ArrayList<NearbyC2CardData> $dataCopy;
        public final /* synthetic */ int $row;
        public int label;
        public final /* synthetic */ NearbyC2Feed this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NearbyC2Feed nearbyC2Feed, ArrayList<NearbyC2CardData> arrayList, NearbyC2CardData nearbyC2CardData, int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = nearbyC2Feed;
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
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJIILL = this.this$0.LJIILL(this.$dataCopy);
                if (nearbyC2FeedDataLJIILL != null) {
                    this.this$0.LJLJL(nearbyC2FeedDataLJIILL);
                }
                CrashlyticsWrapper.log("TabPinTopTAG", "已经插入");
                NearbyC2Feed nearbyC2Feed = this.this$0;
                nearbyC2Feed.T1 = null;
                nearbyC2Feed.V1 = new C0LRS(this.$cardData, this.$column, this.$row);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ArrayList<NearbyC2CardData> arrayList = this.$dataCopy;
            int i2 = this.$column;
            int i3 = this.$row;
            NearbyC2Feed nearbyC2Feed = this.this$0;
            List listLIZ = C994190bry.LIZ(arrayList, i2, i3, nearbyC2Feed.i, nearbyC2Feed.x);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertCardForPosition:");
            sb.append(listLIZ);
            sb.append(", ");
            sb.append(this.$cardData.getNearbyC2DynamicCard());
            CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb));
            if (((Number) listLIZ.get(0)).intValue() < 0) {
                return Unit.INSTANCE;
            }
            Pair<Integer, Integer> pairRi = this.this$0.Ri();
            if (pairRi == null) {
                return Unit.INSTANCE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("will insert to ");
            sb2.append(listLIZ);
            sb2.append(", visibleRange:");
            sb2.append(pairRi);
            sb2.append(", isScrolling:");
            sb2.append(this.this$0.F);
            CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb2));
            if (!this.this$0.F && pairRi.getSecond().intValue() - 1 < ((Number) listLIZ.get(1)).intValue()) {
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
                int i4 = 0;
                while (it2.hasNext()) {
                    NearbyC2CardData next2 = it2.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NearbyC2CardData nearbyC2CardData2 = next2;
                    Intrinsics.checkNotNull(nearbyC2CardData2);
                    C547450LSi.LIZJ(i4, nearbyC2CardData2);
                    i4 = i5;
                }
                C0LQH.LIZ(((Number) listLIZ.get(0)).intValue(), this.$dataCopy);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$dataCopy, this.$cardData, this.$column, this.$row, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (this.this$0.V1 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("记录，下次插入，isSrolling(");
                sb3.append(this.this$0.F);
                sb3.append("), isInVisible(");
                if (pairRi.getSecond().intValue() - 1 >= ((Number) listLIZ.get(1)).intValue()) {
                    z = false;
                }
                sb3.append(z);
                sb3.append(')');
                CrashlyticsWrapper.log("TabPinTopTAG", StringBuilderCache.release(sb3));
                this.this$0.T1 = new C0LRS(this.$cardData, this.$column, this.$row);
            }
        }
        return Unit.INSTANCE;
    }
}
