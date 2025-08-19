package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0FYT;
import X.C384960EwN;
import X.C932530aGW;
import X.C932930aHA;
import X.C933440aHz;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveTabOperationAreaComponent$observerData$2", f = "LiveTabOperationAreaComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabOperationAreaComponent$observerData$2 extends SuspendLambda implements Function2<C932930aHA, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveTabOperationAreaComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabOperationAreaComponent$observerData$2(LiveTabOperationAreaComponent liveTabOperationAreaComponent, Continuation<? super LiveTabOperationAreaComponent$observerData$2> continuation) {
        super(2, continuation);
        this.this$0 = liveTabOperationAreaComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabOperationAreaComponent$observerData$2 liveTabOperationAreaComponent$observerData$2 = new LiveTabOperationAreaComponent$observerData$2(this.this$0, continuation);
        liveTabOperationAreaComponent$observerData$2.L$0 = obj;
        return liveTabOperationAreaComponent$observerData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932930aHA c932930aHA, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932930aHA, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        List<C0FYT> list;
        List<C0FYT> list2;
        List<C0FYT> list3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C932930aHA c932930aHA = (C932930aHA) this.L$0;
            String str = this.this$0.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OperationDataSize: ");
            if (c932930aHA != null && (list3 = c932930aHA.LIZ) != null) {
                numBoxInt = Boxing.boxInt(list3.size());
            } else {
                numBoxInt = null;
            }
            sb.append(numBoxInt);
            C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
            if (c932930aHA != null && c932930aHA.LIZIZ) {
                return Unit.INSTANCE;
            }
            if (!((ArrayList) this.this$0.g).isEmpty() || (c932930aHA != null && (list2 = c932930aHA.LIZ) != null && (!list2.isEmpty()))) {
                ((ArrayList) this.this$0.g).clear();
                if (c932930aHA != null && (list = c932930aHA.LIZ) != null) {
                    Boxing.boxBoolean(((ArrayList) this.this$0.g).addAll(list));
                }
                List<C0FYT> list4 = this.this$0.g;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator it = ((ArrayList) list4).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0FYT) it.next()).LIZ());
                }
                final ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((C384960EwN) next).LIZ.length() > 0) {
                        arrayList2.add(next);
                    }
                }
                final LiveTabOperationAreaComponent liveTabOperationAreaComponent = this.this$0;
                liveTabOperationAreaComponent.b.post(new Runnable() { // from class: X.0FAb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C384550Evi c384550Evi = liveTabOperationAreaComponent.LJIJ().LIZ;
                        List<C384960EwN> list5 = arrayList2;
                        c384550Evi.getClass();
                        ICommonOperationViewModel.DefaultImpls.LIZLLL(list5, c384550Evi);
                    }
                });
                C933440aHz c933440aHzLIZJ = this.this$0.LIZJ();
                if (c933440aHzLIZJ != null) {
                    c933440aHzLIZJ.bl1(6);
                }
                return Unit.INSTANCE;
            }
            C932530aGW.LJ(this.this$0.d, "data is always empty, return");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
