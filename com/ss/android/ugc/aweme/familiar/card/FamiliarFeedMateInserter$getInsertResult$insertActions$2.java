package com.ss.android.ugc.aweme.familiar.card;

import X.AbstractC1023740cdd;
import X.C1019810cXI;
import X.C1023730cdc;
import X.C1023750cde;
import X.C19362310iI;
import X.C783910UiI;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS1S1011000_23;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$getInsertResult$insertActions$2", f = "FamiliarFeedMateInserter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FamiliarFeedMateInserter$getInsertResult$insertActions$2 extends SuspendLambda implements Function1<Continuation<? super AbstractC1023740cdd>, Object> {
    public final /* synthetic */ List<FamiliarFeed> $allList;
    public final /* synthetic */ boolean $hasMore;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FamiliarFeedMateInserter$getInsertResult$insertActions$2(List<? extends FamiliarFeed> list, boolean z, Continuation<? super FamiliarFeedMateInserter$getInsertResult$insertActions$2> continuation) {
        super(1, continuation);
        this.$allList = list;
        this.$hasMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FamiliarFeedMateInserter$getInsertResult$insertActions$2(this.$allList, this.$hasMore, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AbstractC1023740cdd> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FamiliarFeedMateInserter familiarFeedMateInserter = FamiliarFeedMateInserter.LIZ;
            List<FamiliarFeed> list = this.$allList;
            boolean z2 = this.$hasMore;
            familiarFeedMateInserter.getClass();
            RelationLog.i("MateInserter", "【2. 固定位置】开始");
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (BaseFlowFeed baseFlowFeed : list) {
                    FamiliarFeedMateInserter familiarFeedMateInserter2 = FamiliarFeedMateInserter.LIZ;
                    Aweme aweme = baseFlowFeed.getAweme();
                    familiarFeedMateInserter2.getClass();
                    if (C19362310iI.LIZIZ.LJIL(aweme)) {
                        RelationLog.i("MateInserter", "【2. 固定位置】已插卡片，不插入，跳出");
                        return C1023750cde.LIZ;
                    }
                }
            }
            if (list.size() + 1 < C783910UiI.LIZ().LIZJ()) {
                RelationLog.i("MateInserter", "【2. 固定位置】列表个数 " + list.size() + "，预期插入位置 " + C783910UiI.LIZ().LIZJ() + "，不插入，退出");
                return C1023750cde.LIZ;
            }
            int iLIZJ = C783910UiI.LIZ().LIZJ() - 1;
            if (!z2 && list.size() <= iLIZJ) {
                z = false;
            } else {
                z = true;
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("rec_mate_card", new ALambdaS1S1011000_23(z, iLIZJ, "【2. 固定位置】", 0)), TuplesKt.to("rec_mate_list", new ALambdaS1S1011000_23(z, iLIZJ, "【2. 固定位置】", 1)), TuplesKt.to("obd", AFLambdaS321S0000000_23.get$arr$(476)));
            String[] strArrLIZIZ = C783910UiI.LIZ().LIZIZ();
            if (strArrLIZIZ == null) {
                strArrLIZIZ = C1019810cXI.LJ;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : strArrLIZIZ) {
                Object obj2 = mapMapOf.get(str);
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object objInvoke = ((Function0) it.next()).invoke();
                if (objInvoke instanceof C1023730cdc) {
                    RelationLog.i("MateInserter", "【2. 固定位置】已插入成功");
                    return objInvoke;
                }
            }
            return C1023750cde.LIZ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
