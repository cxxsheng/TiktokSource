package com.ss.android.ugc.aweme.homepage.touch;

import X.C0LXD;
import X.C1021510ca2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$request$job$1$blockList$1", f = "MsgReachFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgReachFetcher$request$job$1$blockList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C1021510ca2>>, Object> {
    public final /* synthetic */ List<C1021510ca2> $updateDataList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachFetcher$request$job$1$blockList$1(List<C1021510ca2> list, Continuation<? super MsgReachFetcher$request$job$1$blockList$1> continuation) {
        super(2, continuation);
        this.$updateDataList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachFetcher$request$job$1$blockList$1(this.$updateDataList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C1021510ca2>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C1021510ca2>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C1021510ca2>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MsgReachFetcher.b.getClass();
            C0LXD c0lxd = (C0LXD) MsgReachFetcher.e.getValue();
            List<C1021510ca2> updateList = this.$updateDataList;
            c0lxd.getClass();
            Intrinsics.checkNotNullParameter(updateList, "updateList");
            ArrayList arrayList = new ArrayList();
            for (C1021510ca2 c1021510ca2 : updateList) {
                C1021510ca2 c1021510ca2Put = c0lxd.LIZIZ.put(c1021510ca2.LIZIZ, c1021510ca2);
                if (c1021510ca2Put != null) {
                    arrayList.add(c1021510ca2Put);
                }
            }
            String str = c0lxd.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setUpdateData, newData=");
            sb.append(C0LXD.LIZ(CollectionsKt___CollectionsKt.toList(((LinkedHashMap) c0lxd.LIZIZ).values())));
            sb.append(", updateData=");
            sb.append(C0LXD.LIZ(updateList));
            sb.append(", removeData=");
            sb.append(C0LXD.LIZ(arrayList));
            ALog.i(str, StringBuilderCache.release(sb));
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
