package com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod;

import X.C13KR;
import com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.ability.prelaod.C2FeedPreloader$performPreload$1", f = "C2FeedPreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class C2FeedPreloader$performPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $firstVisible;
    public final /* synthetic */ int $lastVisible;
    public final /* synthetic */ List<C2Model> $list;
    public int label;
    public final /* synthetic */ C2FeedPreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2FeedPreloader$performPreload$1(C2FeedPreloader c2FeedPreloader, int i, List<? extends C2Model> list, int i2, Continuation<? super C2FeedPreloader$performPreload$1> continuation) {
        super(2, continuation);
        this.this$0 = c2FeedPreloader;
        this.$lastVisible = i;
        this.$list = list;
        this.$firstVisible = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2FeedPreloader$performPreload$1(this.this$0, this.$lastVisible, this.$list, this.$firstVisible, continuation);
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
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_c2_click_predict");
            if (this.this$0.LIZIZ.LJIIIZ().LIZ() && service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                final C2FeedPreloader c2FeedPreloader = this.this$0;
                final int i = this.$firstVisible;
                final int i2 = this.$lastVisible;
                final List<C2Model> list = this.$list;
                service.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.13KO
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        SmartOutputData smartOutputDataLJFF;
                        Float value;
                        C2FeedPreloader c2FeedPreloader2 = c2FeedPreloader;
                        int i3 = i;
                        int i4 = i2;
                        List<C2Model> list2 = list;
                        if (list2 == null) {
                            c2FeedPreloader2.getClass();
                            return;
                        }
                        List listLJIJ = C2FeedPreloader.LJIJ(Math.max(0, c2FeedPreloader2.LIZIZ.LJIIIZ().LJ() + i3), Math.min(list2.size(), Math.max(c2FeedPreloader2.LIZIZ.LJIIIZ().LIZLLL() + i3, i4 + 1)), list2);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listLJIJ) {
                            if (obj2 instanceof C13KP) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C13KP c13kp = (C13KP) it.next();
                            arrayList2.add(TuplesKt.to(c13kp.LJ(), c13kp));
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Pair pair = (Pair) next;
                            if (smartOutputData != null && (smartOutputDataLJFF = smartOutputData.LJFF(c2FeedPreloader2.LIZIZ.LJIIIZ().LIZIZ(), (String) pair.getFirst())) != null && smartOutputDataLJFF.success() && (value = smartOutputDataLJFF.getValue()) != null && Float.compare(value.floatValue(), c2FeedPreloader2.LIZIZ.LJIIIZ().LJFF()) >= 0) {
                                arrayList3.add(next);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            c2FeedPreloader2.LJIIIIZZ(i3, i4, list2);
                            return;
                        }
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Pair pair2 = (Pair) it4.next();
                            if (pair2.getSecond() instanceof C13KR) {
                                Object second = pair2.getSecond();
                                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.o.c2feed.core.ability.ICoverProvider");
                                c2FeedPreloader2.LJIILIIL((C13KR) second);
                            }
                            if (pair2.getSecond() instanceof C13KQ) {
                                Object second2 = pair2.getSecond();
                                Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.o.c2feed.core.ability.IVideoProvider");
                                c2FeedPreloader2.LJIILL((C13KQ) second2);
                            }
                        }
                    }
                });
                int iMax = Math.max(this.$lastVisible + this.this$0.LIZIZ.LIZJ() + 1, this.$list.size());
                C2FeedPreloader c2FeedPreloader2 = this.this$0;
                List<C2Model> list2 = this.$list;
                int i3 = this.$firstVisible;
                c2FeedPreloader2.getClass();
                List listLJIJ = C2FeedPreloader.LJIJ(i3, iMax, list2);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLJIJ) {
                    if (obj2 instanceof C13KR) {
                        arrayList.add(obj2);
                    }
                }
                c2FeedPreloader2.LJFF(arrayList);
                C2FeedPreloader c2FeedPreloader3 = this.this$0;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c2FeedPreloader3.LJIILJJIL((C13KR) it.next());
                }
            } else {
                this.this$0.LJIIIIZZ(this.$firstVisible, this.$lastVisible, this.$list);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
