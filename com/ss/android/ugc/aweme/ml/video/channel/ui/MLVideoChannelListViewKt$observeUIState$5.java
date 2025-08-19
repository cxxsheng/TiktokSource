package com.ss.android.ugc.aweme.ml.video.channel.ui;

import X.C1686450tsW;
import X.C1B52;
import X.C1B5B;
import X.C1B5U;
import X.C21331418Td;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS917S0100000_33;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$5", f = "MLVideoChannelListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class MLVideoChannelListViewKt$observeUIState$5 extends SuspendLambda implements Function3<List<? extends C2Model>, C1B5U, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2Feed $this_observeUIState;
    public final /* synthetic */ C1B52 $viewModel;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelListViewKt$observeUIState$5(C2Feed c2Feed, C1B52 c1b52, Continuation<? super MLVideoChannelListViewKt$observeUIState$5> continuation) {
        super(3, continuation);
        this.$this_observeUIState = c2Feed;
        this.$viewModel = c1b52;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(List<? extends C2Model> list, C1B5U c1b5u, Continuation<? super Unit> continuation) {
        MLVideoChannelListViewKt$observeUIState$5 mLVideoChannelListViewKt$observeUIState$5 = new MLVideoChannelListViewKt$observeUIState$5(this.$this_observeUIState, this.$viewModel, continuation);
        mLVideoChannelListViewKt$observeUIState$5.L$0 = list;
        mLVideoChannelListViewKt$observeUIState$5.L$1 = c1b5u;
        return mLVideoChannelListViewKt$observeUIState$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1<? super RecyclerView, Unit> function1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<? extends C2Model> list = (List) this.L$0;
            C1B5U c1b5u = (C1B5U) this.L$1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state change  feed changed  size = ");
            sb.append(list.size());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (C1686450tsW.LIZ((C2Model) obj2) != null) {
                    arrayList.add(obj2);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state change  playable card size ");
            sb2.append(arrayList.size());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                C2Model c2Model = (C2Model) obj3;
                if ((c2Model instanceof MLChannelStaticCardModel) && c2Model != null) {
                    arrayList2.add(obj3);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("state change  static card size ");
            sb3.append(arrayList2.size());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
            if (!list.isEmpty()) {
                if (c1b5u != null && c1b5u.LJ != null) {
                    RecyclerView recyclerView = this.$this_observeUIState.getRecyclerView();
                    if (recyclerView != null && (function1 = c1b5u.LJ) != null) {
                        function1.invoke(recyclerView);
                    }
                    c1b5u.LJ = null;
                    PageMonitor.LIZ(null);
                    this.$this_observeUIState.LJFF(list, true);
                } else {
                    RecyclerView recyclerView2 = this.$this_observeUIState.getRecyclerView();
                    if (recyclerView2 != null) {
                        recyclerView2.setItemAnimator(null);
                    }
                    PageMonitor.LIZ(null);
                    this.$this_observeUIState.LJFF(list, true);
                }
            } else {
                C1B5B.LIZIZ(this.$viewModel, new ALambdaS917S0100000_33(this.$this_observeUIState, 485));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
